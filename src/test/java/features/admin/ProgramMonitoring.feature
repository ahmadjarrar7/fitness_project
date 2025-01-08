Feature: Program Monitoring
  Scenario: View statistics on the most popular programs by enrollment
    Given an admin is logged in
    When the admin wants to see statistics on the most popular programs
    Then the statistics will appear
  Scenario: Generate progress report for multiple clients
    Given the gym has the following clients:
      | John | Doe   | Yoga | john.doe@email.com   | true  | GOOD | COMPLETED   |
      | Jane | Smith | Yoga | jane.smith@email.com | false | POOR | IN_PROGRESS |
    When I generate the progress report
    Then the progress report should be appeared
  Scenario: Track active and completed programs
    Given the gym has the following clients and programs:
      | firstName | lastName | id | email                  | state | programTitle | programStatus |
      | John      | Doe      | 1  | john.doe@email.com     | true  | Yoga         | ACTIVE        |
      | Jane      | Smith    | 2  | jane.smith@email.com   | true  | BodyBuilding | COMPLETED     |
      | Alex      | Johnson  | 3  | alex.johnson@email.com | true  | Yoga         | ACTIVE        |
    When the admin generate the program status report
    Then the program status report should contain:
      | programTitle | status    |
      | Yoga         | ACTIVE    |
      | BodyBuilding | COMPLETED |
      | Yoga         | ACTIVE    |

