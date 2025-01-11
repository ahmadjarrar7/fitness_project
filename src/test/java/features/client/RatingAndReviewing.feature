Feature: Rating And Reviewing
  Scenario: Rating a complete program without being completed
    When the current client wants to rate a complete program
    And he has not completed it yet
    Then it shouldn't be rated
  Scenario: Rating a complete program
    When the current client wants to rate a complete program
    And he has completed it
    Then it should be rated