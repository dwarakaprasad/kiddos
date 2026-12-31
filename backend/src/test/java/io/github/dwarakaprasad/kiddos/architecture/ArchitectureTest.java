package io.github.dwarakaprasad.kiddos.architecture;

import static com.tngtech.archunit.base.DescribedPredicate.describe;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.resideInAnyPackage;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noFields;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noMethods;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

import com.tngtech.archunit.base.DescribedPredicate;
import com.tngtech.archunit.core.domain.JavaAccess;
import com.tngtech.archunit.core.domain.JavaClass;
import com.tngtech.archunit.core.domain.JavaCodeUnit;
import com.tngtech.archunit.core.importer.ImportOption.DoNotIncludeTests;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchCondition;
import com.tngtech.archunit.lang.ArchRule;
import com.tngtech.archunit.lang.ConditionEvents;
import com.tngtech.archunit.lang.SimpleConditionEvent;
import java.time.Clock;
import java.util.regex.Pattern;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ControllerAdvice;

/**
 * The architecture rules in section 3.2 of the coding standards.
 *
 * <p>The rules on Goal Types and Role names are still to come, with the first Goal Type and Role.
 */
// PMD does not recognise ArchUnit's static @ArchTest fields as tests, so it sees a class with no
// tests and only static members.
@SuppressWarnings({"PMD.TestClassWithoutTestCases", "PMD.InstantiableUtilityClass"})
@AnalyzeClasses(packages = ArchitectureTest.ROOT, importOptions = DoNotIncludeTests.class)
class ArchitectureTest {

  static final String ROOT = "io.github.dwarakaprasad.kiddos";

  private static final String[] DATABASE = {
    "java.sql..",
    "javax.sql..",
    "jakarta.persistence..",
    "org.springframework.jdbc..",
    "org.springframework.data..",
    "org.sqlite.."
  };

  private static final String[] WEB = {
    "jakarta.servlet..", "org.springframework.web..", "org.springframework.http.."
  };

  private static final String RESOURCE = "jakarta.annotation.Resource";

  private static final Pattern SYSTEM_CLOCK =
      Pattern.compile(
          "java\\.time\\.\\w+\\.now\\((java\\.time\\.ZoneId)?\\)"
              + "|java\\.time\\.Clock\\.(system\\w*|tick(Millis|Seconds|Minutes))\\(.*\\)"
              + "|java\\.time\\.InstantSource\\.system\\(\\)"
              + "|java\\.lang\\.System\\.currentTimeMillis\\(\\)"
              + "|java\\.util\\.Date\\.<init>\\(\\)");

  @ArchTest
  static final ArchRule FEATURES_HAVE_NO_CYCLES =
      slices().matching(ROOT + ".(*)..").should().beFreeOfCycles();

  @ArchTest
  static final ArchRule INTERNAL_PACKAGES_STAY_INSIDE_THEIR_FEATURE =
      classes()
          .that()
          .resideInAPackage(ROOT + "..internal..")
          .should(onlyBeUsedByTheirOwnFeature())
          .allowEmptyShould(true);

  @ArchTest
  static final ArchRule WEB_CODE_DOES_NOT_REACH_THE_DATABASE =
      noClasses()
          .that()
          .areMetaAnnotatedWith(Controller.class)
          .or()
          .areMetaAnnotatedWith(ControllerAdvice.class)
          .or()
          .areAssignableTo("jakarta.servlet.Filter")
          .should()
          .dependOnClassesThat(resideInAnyPackage(DATABASE).or(useTheDatabase()));

  @ArchTest
  static final ArchRule RULES_ARE_PURE_JAVA =
      noClasses()
          .that()
          .resideInAPackage(ROOT + "..rules..")
          .should()
          .transitivelyDependOnClassesThat(
              resideInAnyPackage("org.springframework..")
                  .or(resideInAnyPackage(WEB))
                  .or(resideInAnyPackage(DATABASE)))
          .because("progress, Bounty, permission and visibility rules live in 'rules' packages")
          .allowEmptyShould(true);

  @ArchTest
  static final ArchRule TIME_COMES_FROM_THE_INJECTED_CLOCK =
      noClasses()
          .should()
          .accessTargetWhere(readsTheSystemClock())
          .because("tests control time through an injected Clock");

  @ArchTest
  static final ArchRule FIELDS_ARE_NOT_INJECTED =
      noFields()
          .should()
          .beMetaAnnotatedWith(Autowired.class)
          .orShould()
          .beMetaAnnotatedWith(Value.class)
          .orShould()
          .beMetaAnnotatedWith(RESOURCE)
          .because("dependencies are injected through constructors");

  @ArchTest
  static final ArchRule METHODS_ARE_NOT_INJECTED =
      noMethods()
          .should()
          .beMetaAnnotatedWith(Autowired.class)
          .orShould()
          .beMetaAnnotatedWith(Value.class)
          .orShould()
          .beMetaAnnotatedWith(RESOURCE)
          .because("dependencies are injected through constructors");

  private static ArchCondition<JavaClass> onlyBeUsedByTheirOwnFeature() {
    return new ArchCondition<>("only be used by their own feature") {
      @Override
      public void check(JavaClass internal, ConditionEvents events) {
        internal.getDirectDependenciesToSelf().stream()
            .filter(use -> !featureOf(use.getOriginClass()).equals(featureOf(internal)))
            .forEach(
                use -> events.add(SimpleConditionEvent.violated(internal, use.getDescription())));
      }
    };
  }

  private static String featureOf(JavaClass type) {
    String path = type.getPackageName().substring(ROOT.length());
    return path.isEmpty() ? path : path.split("\\.", -1)[1];
  }

  private static DescribedPredicate<JavaClass> useTheDatabase() {
    return describe(
        "use the database",
        type ->
            type.getDirectDependenciesFromSelf().stream()
                .anyMatch(use -> resideInAnyPackage(DATABASE).test(use.getTargetClass())));
  }

  private static DescribedPredicate<JavaAccess<?>> readsTheSystemClock() {
    return describe(
        "the system clock is read",
        access ->
            SYSTEM_CLOCK.matcher(access.getTarget().getFullName()).matches()
                && !definesTheClock(access.getOrigin()));
  }

  private static boolean definesTheClock(JavaCodeUnit origin) {
    return origin.isAnnotatedWith(Bean.class)
        && origin.getRawReturnType().isEquivalentTo(Clock.class);
  }
}
