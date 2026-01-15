Feature: User exploring Urbuddi

  @C38
  Scenario: User logged in
    Given User is on login page
    When User enters valid credentials
    Then User should be logged in to the application

#  Scenario: Add Holiday
#    Given User is on dashboard page
#    When User enters holiday details
#    Then Holiday should be added
#
#  Scenario: Apply Leave
#    Given User is on leave Management page
#    When User enter Leave details
#    Then User should be apply leave

