@API
Feature: Employee Bulk Upload API

  Scenario Outline: Validate employee bulk upload API
    Given User prepares upload request with "<department>" and "<uploadedBy>"
    When User sends bulk upload request
    Then Response status should be <statusCode>

    Examples:
      | department | uploadedBy | statusCode |
      | IT         | Pooja      | 200        |
      | ""         | Pooja      | 400        |
      | IT         | Duplicate  | 409        |