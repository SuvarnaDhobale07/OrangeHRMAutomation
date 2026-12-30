@navigation
Feature: Side menu navigation

  Background:
    Given I am logged in

  @TC10
  Scenario Outline: Open the <module> module
    When I open "<module>" from the side menu
    Then the page header is "<module>"

    Examples:
      | module      |
      | Admin       |
      | PIM         |
      | Leave       |
      | Time        |
      | Recruitment |

  @TC11
  Scenario: Search in the side menu
    When I search the side menu for "Recruit"
    Then only "Recruitment" is listed in the side menu
