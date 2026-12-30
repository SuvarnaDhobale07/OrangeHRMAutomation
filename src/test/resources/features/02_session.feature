@session
Feature: Session security

  @TC08 @smoke @public
  Scenario: Dashboard cannot be opened without logging in
    When I open the dashboard link directly
    Then I am on the login page again

  @TC09 @smoke
  Scenario: Logout ends the session
    # Uses its own login: logging out of the shared one would break the other scenarios
    Given I am on the login page
    And I log in with valid credentials
    And the dashboard opens
    When I log out
    Then I am on the login page again
    When I open the dashboard link directly
    Then I am on the login page again
