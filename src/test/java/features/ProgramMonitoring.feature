Feature: Program Monitoring
  Scenario: View statistics on the most popular programs by enrollment
    Given an admin is logged in
    When the admin wants to see statistics on the most popular programs
    Then the statistics will appear