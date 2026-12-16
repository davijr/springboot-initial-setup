@person
Feature: Save person - errors

  Scenario Outline: Reject a phone number that does not have 11 digits (<case>)
    Given the following person payload:
      """json
      {
        "name": "Ana Souza",
        "email": "ana.souza@example.com",
        "phones": [
          { "number": <number>, "primary": true }
        ]
      }
      """
    When I save the person
    Then the response status should be 400
    And the response body should match:
      """json
      {
        "status": 400,
        "errors": [
          { "field": "phones[0].number", "message": "must have exactly 11 digits" }
        ]
      }
      """

    Examples:
      | case              | number            |
      | 10 digits         | "1198765432"      |
      | 12 digits         | "119876543210"    |
      | letters           | "1198765432a"     |
      | formatted number  | "(11) 98765-4321" |
      | blank             | ""                |
      | null              | null              |

  Scenario: Point to the invalid phone when the list has several phones
    Given the following person payload:
      """json
      {
        "name": "Ana Souza",
        "email": "ana.souza@example.com",
        "phones": [
          { "number": "11987654321", "primary": true },
          { "number": "2191234567", "primary": false }
        ]
      }
      """
    When I save the person
    Then the response status should be 400
    And the response body should match:
      """json
      {
        "status": 400,
        "errors": [
          { "field": "phones[1].number", "message": "must have exactly 11 digits" }
        ]
      }
      """
