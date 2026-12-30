@employee
Feature: Employee management (PIM)

  Background:
    Given I am logged in

  @TC12 @smoke
  Scenario: Add, search and delete an employee
    When I add a new employee with a unique id
    Then the employee is saved
    When I search for that employee by id
    Then only that employee is listed
    When I delete that employee
    And I search for that employee by id
    Then no records are found

  @TC13 @negative
  Scenario: First and last name are mandatory
    When I save the add employee form without names
    Then 2 required field messages are shown

  @TC14 @negative
  Scenario: Search with an employee id that does not exist
    When I search for the employee id "ZZ99999999"
    Then no records are found
