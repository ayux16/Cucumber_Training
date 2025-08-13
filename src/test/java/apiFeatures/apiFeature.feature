#Feature: user sign in
#  Scenario: user enters credentials
#    Given : user enters Email id
#    And : user enter Password
#    When : user click on sign in button
#    Then : user loggs in his account
Feature: Validating Place API's
  Scenario Outline: Verify if Place is being Successfully added using AddPlaceAPI
    Given Add place Payload "<name>" "<language>" "<address>"
    When user cals "AddPlaceAPI" with post http request
    Then The API call got success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And "status" in response body is "OK"
    Examples:| name  | language | address |
              | Kajol | french   |09182309 |
              | Hinata| German   | 98765   |
              | KJ    | SUTUTU   | 478764  |
              | Hinata| German   | 98765   |
              | KJ    | SUTUTU   | 478764  |