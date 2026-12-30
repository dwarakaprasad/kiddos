package io.github.dwarakaprasad.kiddos.repositoryaccess;

import org.springframework.web.bind.annotation.RestController;

@RestController
class RepositoryController {

  String describe(SampleRepository repository) {
    return repository.toString();
  }
}
