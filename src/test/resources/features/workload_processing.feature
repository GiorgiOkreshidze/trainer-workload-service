Feature: Workload Calculation

  Scenario: Update workload when training added (Positive)
    Given the database is empty
    When a "ADD" training message is received for trainer "John.Doe" with duration 60
    Then the trainer "John.Doe" should have 60 minutes of workload in MongoDB

  Scenario: Handle invalid message format (Negative)
    When an invalid message is received
    Then the system should log an error
    And the database should remain empty