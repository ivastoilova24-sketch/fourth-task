Feature: Amazon book search


  Scenario: Open Amazon and open a book page
    Given I open the Amazon homepage
    When I search for a book "Harry Potter and the Cursed Child - Parts One and Two"
    And I verify first book details
    And I open the first book result
    Then I should see the book details are correct
    And I verify book details
    When I select type as "Paperback"
    And I add book to the basket
    Then I verify product is added correctly in basket
    And I should see the "Paperback" book details correct in basket