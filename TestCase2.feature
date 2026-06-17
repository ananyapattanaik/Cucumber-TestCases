Feature: Login Negative Test

Scenario: Negative username test
  Given User should open chrome browser
  When User should Enter Url in Browser
  And User should navigate home page
  And Enter invalid username and valid password
  And Click on Login PushBotton
  Then Verify error message is displayed
  And Verify error message text is "Your username is invalid!"