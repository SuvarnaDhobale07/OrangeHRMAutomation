@admin
Feature: System users

  @TC15
  Scenario: Search a system user by username
    Given I am logged in
    When I search system users for the logged in username
    Then only that system user is listed
