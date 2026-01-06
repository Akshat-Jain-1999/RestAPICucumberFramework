Feature: Validating Place API

  @addPlace @Regression
  Scenario Outline: Verify Place is successfully added using AddPlaceAPI
    Given Add Place Payload with "<name>", "<language>" and "<address>"
    When user calls "addPlaceAPI" with "POST" http Request
    Then The API call is success with status code 200
    And "status" in response body is "OK"
    And "scope" in response body is "APP"
    And Verify place_id created maps to "<name>" using "getPlaceAPI"
# multiple data given: number of rows = number of test runs
    Examples:
      | name    | language   | address        |
      | AAhouse | English-EN | Mohammand Ganj |
     # | BBhouse | HINDI-HI   | Bawli Chowki   |

  @deletePlace @Regression
  Scenario: Delete the added place and Verify
    Given Delete the place Payload
    When user calls "deletePlaceAPI" with "DELETE" http Request
    Then The API call is success with status code 200
    And "status" in response body is "OK"
