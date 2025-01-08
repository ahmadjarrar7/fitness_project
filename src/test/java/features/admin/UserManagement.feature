Feature: User Management
  Scenario: Add a new client account
    Given an admin is logged in
    When the admin adds a new client with "mohammad" as first name, "nooh" as last name, "s12216940@stu.najah.edu" as email, and ID 2
    Then a client account should be created with the provided details
  Scenario: Add a new Instructor account
    Given an admin is logged in
    When the admin adds a new instructor with "Ahmad" as first name, "Jarrar" as last name, "s12216846@stu.najah.edu" as email, and ID 3
    Then an Instructor account should be created with the provided details
    And the instructor should be inactive
  Scenario: Delete a client or an instructor account
    Given an admin is logged in
    When the Admin wants to delete instructors or clients account
    Then the account should be deleted
  Scenario: User Activity Login
    Given a user with ID 3
    When the user participate in the system
    Then the system should should record it
  Scenario:Update client's First Name
    When the admin wants to update client's First Name with ID 100
    Then the client's First Name should be updated
  Scenario:Update client's Last Name
    When the admin wants to update client's Last Name with ID 100
    Then the client's Last Name should be updated
  Scenario: Update client's email
    When the admin wants to update client's email with ID 100
    Then the client's email should be updated
  Scenario:Update client's ID
    When the admin wants to update client's ID with ID 100
    Then the client's ID should be updated





