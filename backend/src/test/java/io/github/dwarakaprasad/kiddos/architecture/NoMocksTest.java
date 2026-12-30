package io.github.dwarakaprasad.kiddos.architecture;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

/**
 * Bans Spring's own mocking features, in tests as well as application code (coding standard 4.2).
 * Mocking libraries are banned by the Maven build.
 */
// PMD does not recognise ArchUnit's static @ArchTest fields as tests, so it sees a class with no
// tests and only static members.
@SuppressWarnings({"PMD.TestClassWithoutTestCases", "PMD.InstantiableUtilityClass"})
@AnalyzeClasses(packages = ArchitectureTest.ROOT)
class NoMocksTest {

  @ArchTest
  static final ArchRule NOTHING_USES_MOCKS =
      noClasses()
          .should()
          .dependOnClassesThat()
          .resideInAnyPackage(
              "org.springframework.mock..",
              "org.springframework.test.context.bean.override..",
              "org.springframework.test.web.client..",
              "org.springframework.test.web.servlet..")
          .because("tests use the real system");
}
