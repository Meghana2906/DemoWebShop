Feature: Google Maps

  @place
  Scenario: Google Maps API Testing
    Given User POST the Location in Maps API and gets 200
    When User GET the Location from Google Maps API
    And User updates Locations Using PUT API
    Then User Deletes Locations using DELETE APIGoogleMaps