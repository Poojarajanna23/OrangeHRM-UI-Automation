Feature: OrangeHRM login

  @smoke @login
  Scenario: Login with valid administrator credentials
    Given I open the OrangeHRM login page
    When I log in with valid administrator credentials
    Then I should be redirected to the dashboard

  @regression @negative @login
  Scenario Outline: Validate invalid login combinations
    Given I open the OrangeHRM login page
    When I enter username "<username>" and password "<password>"
    And I submit the login form
    Then I should see the login validation message "<expectedMessage>"

    Examples:
      | username | password  | expectedMessage     |
      | Admin    | incorrect | Invalid credentials |
      | invalid  | admin123  | Invalid credentials |
      |          | admin123  | Required            |
      | Admin    |           | Required            |