@UI
Feature: Authentication (Register + Login)
  User should be able to register an account
  and then be able to log into that account

  Scenario Outline: A new customer can register
    Given the customer is on the registration page
    When user registers with the valid customer details
      | firstName | <firstName> |
      | lastName  | <lastName>  |
      | address   | <address>   |
      | city      | <city>      |
      | state     | <state>     |
      | zip       | <zip>       |
      | phone     | <phone>     |
      | ssn       | <ssn>       |
      | password  | <password>  |
    Then the customer registration should be successful

    Examples:
      | firstName | lastName | address     | city     | state | zip   | phone      | ssn       | password  |
      | Test      | User     | 123 Main St | Leesburg | VA    | 20175 | 7035550123 | 123456789 | Test@1234 |

  Scenario: A registered user can log in successfully
    Given the login panel is visible
    When customer logs in with registered credentials
    Then account overview should be displayed
