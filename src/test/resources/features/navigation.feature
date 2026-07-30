Feature: OrangeHRM navigation

  @smoke @navigation
  Scenario Outline: Navigate to application modules
    Given I am logged in to OrangeHRM
    When I select the "<module>" module
    Then the "<heading>" page heading should be displayed

    Examples:
      | module      | heading     |
      | Admin       | Admin       |
      | PIM         | PIM         |
      | Leave       | Leave       |
      | Recruitment | Recruitment |