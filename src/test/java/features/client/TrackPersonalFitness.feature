Feature: Tracking Personal Fitness
  Scenario: tracking program without being enrolled in one
    When the current client wants to track his program
    And he has not sign in one
    Then he should not be able of tracking
  Scenario: tracking program without being enrolled in one
    When the current client wants to track his program
    And he has signed in one
    Then he wil reached the view of tracking