@API @Users
Feature: Users API
  As a developer
  I want to test the Users API endpoints
  So that I can verify CRUD operations and error handling

  @Smoke
  Scenario Outline: GET list users - <Description>
    Given the test ID is "<ID>"
    When the user sends a GET request to the users endpoint with page "<Page>"
    Then the response status code is <StatusCode>
    And the response contains a list of users
    Examples:
      | ID       | Page | StatusCode | Description        |
      | TEST-010 | 1    | 200        | first page         |
      | TEST-010 | 2    | 200        | second page        |

  Scenario Outline: GET single user - <Description>
    Given the test ID is "<ID>"
    When the user sends a GET request to user with id "<UserId>"
    Then the response status code is <StatusCode>
    Examples:
      | ID       | UserId | StatusCode | Description        |
      | TEST-011 | 2      | 200        | existing user      |
      | TEST-011 | 9999   | 404        | non-existing user  |

  @Smoke
  Scenario Outline: POST create user - <Description>
    Given the test ID is "<ID>"
    When the user sends a POST request to create user with name "<Name>" and job "<Job>"
    Then the response status code is <StatusCode>
    And the response body contains "<ExpectedBody>"
    Examples:
      | ID       | Name  | Job         | StatusCode | ExpectedBody | Description       |
      | TEST-012 | John  | QA Engineer | 201        | John         | valid user        |
      | TEST-012 | Alice | Developer   | 201        | Alice        | another user      |

  Scenario Outline: PUT update user - <Description>
    Given the test ID is "<ID>"
    When the user sends a PUT request to update user "<UserId>" with name "<Name>" and job "<Job>"
    Then the response status code is <StatusCode>
    And the response body contains "<ExpectedBody>"
    Examples:
      | ID       | UserId | Name | Job       | StatusCode | ExpectedBody | Description       |
      | TEST-013 | 2      | Jane | Developer | 200        | Jane         | update name       |
      | TEST-013 | 2      | Bob  | Manager   | 200        | Bob          | update both       |

  Scenario Outline: DELETE user - <Description>
    Given the test ID is "<ID>"
    When the user sends a DELETE request to user with id "<UserId>"
    Then the response status code is <StatusCode>
    Examples:
      | ID       | UserId | StatusCode | Description    |
      | TEST-014 | 2      | 204        | existing user  |

  Scenario Outline: Validate response JSON schema - <Description>
    Given the test ID is "<ID>"
    When the user sends a GET request to the users endpoint with page "<Page>"
    Then the response status code is <StatusCode>
    And the response matches the "<Schema>" JSON schema
    Examples:
      | ID       | Page | StatusCode | Schema     | Description         |
      | TEST-015 | 1    | 200        | users-list | users list schema   |
