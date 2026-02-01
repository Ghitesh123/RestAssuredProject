Feature: Validating Place APIs

  @AddPlace @Regression
  Scenario Outline:
: Verify place is added successfully using AddPlaceAPI

    Given Add Place API payload with "<name>" "<language>" "<address>"
    When user calls "AddPlaceAPI" with "POST" http request
    Then the API call is successful with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And verify place_id created from maps to "<name>" using "GetPlaceAPI"

    Examples:
      | name   | language | address    |
      | ashok  | eng      | shivaji na |
      | kalyan | french   | ser crosss |

@DeleteAPI @Regression
  Scenario:
    Verify place is successfully deleted
    Given delete place Payload
    When user calls "DeletePlaceAPI" with "POST" http request
