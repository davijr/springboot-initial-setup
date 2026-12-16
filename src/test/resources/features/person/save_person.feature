@person
Feature: Save person

  Scenario: Save a person successfully
    Given the data of a new person:
      | name  | Ana Souza             |
      | email | ana.souza@example.com |
    When I save the person
    Then the response status should be 201
    And the saved person should be found at the returned location
