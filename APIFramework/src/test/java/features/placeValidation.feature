Feature: Validate Place API's

Scenario: Verify if Place is adding successfully with AddPlaceAPI

#Given Add Place Payload
#|name |address   |language|
#|Arjun|Jublihills|Telugu  |
#When user calls "AddPlaceAPI" with "post" http request
#Then the API call got success with "200" status code
#And "status" in response body is "OK"
#And "scope" in response body is "APP"

@AddPlace	@Regression
Scenario Outline: Verify if Place is adding successfully with AddPlaceAPI

Given Add Place Payload "<name>" "<address>" "<language>"
When user calls "AddPlaceAPI" with "post" http request
Then the API call got success with "200" status code
And "status" in response body is "OK"
And "scope" in response body is "APP"
Then verify placeId created maps "<name>" with "GetPlaceAPI"

Examples:
	|name |address   |language   |
	|King |Marthali  |Karnataka  |
	#|Rohit|Delhi     |Hindi      |
	
@DeletePlace @Regression
Scenario: Verify delete with deletePlaceAPI

  Given Add Delete Payload
  When user calls "DeletePlaceAPI" with "post" http request
  Then the API call got success with "200" status code
  And "status" in response body is "OK"

