Feature: Programs And Enrollment

 Scenario:List All Programs
  When the current client wants to see all programs
  Then it should be Listed
 Scenario: Enroll in a program
   When the current wants to enroll in a program
   And he has not already enrolled in one before
   Then he should be enrolled
 Scenario: Enroll in a program with one enrolled in
   When the current client wants to enroll in a program
   And he has already enrolled in one
   Then he shouldn't be enrolled
 Scenario: Finding program by its ID
   When the current client wants to find a program by its ID and it is exist
   Then it should be found
 Scenario:Finding program by a wrong ID
   When the current client wants to find a program by its ID and it is not exist
   Then it shouldn't be found

