Feature: User Management
  Scenario: Add a new client account
    Given an admin is logged in
    When the admin adds a new client with "mohammad" as first name, "nooh" as last name, "s12216940@stu.najah.edu" as email, and ID 2
    Then a client account should be created with the provided details
    And the client should be inactive
  Scenario: Add a new client account
    Given an admin is logged in
    When the admin adds a new instructor with "Ahmad" as first name, "Jarrar" as last name, "s12216846@stu.najah.edu" as email, and ID 3
    Then an Instructor account should be created with the provided details
    And the instructor should be inactive
  Scenario: approve or deactivate a client or an instructor
    Given an admin is logged in
    When the Admin wants to approve or deactivate instructors and clients
    Then Instructor and Client should be active or inactive
  Scenario: Delete a client or an instructor account
    Given an admin is logged in
    When the Admin wants to delete instructors or clients account
    Then the account should be deleted
  Scenario: User Activity Login
    Given a user with ID 3
    When the user participate in the system
    Then the system should should record it


