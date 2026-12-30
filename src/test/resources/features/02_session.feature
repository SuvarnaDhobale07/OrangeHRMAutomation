@session
Feature: Session security

  @TC08 @smoke @public
  Scenario: Dashboard cannot be opened without logging in
    When I open the dashboard link directly
    Then I am on the login page again

  @TC09 @smoke
  Scenario: Logout ends the session
    Given I am logged in
    When I log out
    Then I am on the login page again
    When I open the dashboard link directly
    Then I am on the login page again
