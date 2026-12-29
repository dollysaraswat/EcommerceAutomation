 Feature: Login functionality for E-commerce website

  @Signin
  Scenario: User signin to application
    Given User is on login page
    When User enters name "dolly" and Emailaddress "dollytest22@gmail.com"
    Then User should be navigated to create account page
    And  User select gender and enter password "Dolly812@"
    And User select date
    And User enter firstname "dolly" , lastname "saraswat" and company "sopra"
    And User enter address "Alpha" , address1 "Beta1" , state "MadhyaPradesh" and city "Bhopal" and country "India"
    And User enter zipcode "201089" and mobile "8909099900"
    
    
    