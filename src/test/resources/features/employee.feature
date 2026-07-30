Feature: Employee management

  @regression @employee
  Scenario: Add an employee with dynamically generated data
    Given I am logged in to OrangeHRM
    And I navigate to Add Employee
    When I create an employee with unique test data
    Then the employee personal details page should be displayed