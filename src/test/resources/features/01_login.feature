@login
Feature: Login
  As an HR user I want to sign in securely so that only authorised people see employee data.

  Background:
    Given I am on the login page

  @TC01 @smoke @public
  Scenario: Login page shows all its elements
    Then the company logo is shown
    And the username and password fields are shown

  @TC02 @public
  Scenario: Password is masked
    Then the password field hides what is typed

  @TC03 @negative @public
  Scenario: Both fields empty
    When I click Login
    Then I see "Required" under "Username"
    And I see "Required" under "Password"

  @TC04 @negative @public
  Scenario: Password left empty
    When I enter the username "Admin"
    And I click Login
    Then I see "Required" under "Password"

  @TC05 @public
  Scenario: Forgot password link opens the reset page
    When I click the forgot password link
    Then the "Reset Password" page opens

  @TC06 @smoke
  Scenario: Login with valid credentials
    When I log in with valid credentials
    Then the dashboard opens

  @TC07 @negative
  Scenario Outline: Login is refused for <case>
    When I log in with username "<username>" and password "<password>"
    Then I see the login error "Invalid credentials"
    And I am still on the login page

    Examples:
      | case                | username    | password     |
      | a wrong password    | Admin       | wrongPass1   |
      | an unknown username | noSuchUser9 | somePass1    |
      | both values wrong   | noSuchUser9 | wrongPass1   |
