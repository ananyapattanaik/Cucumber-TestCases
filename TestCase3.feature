Feature: Login Negative Password Test

Scenario: Negative password test
  Given User should open chrome browser
  When User should Enter Url in Browser
  And User should navigate home page
  And Enter valid username and invalid password
  And Click on Login PushBotton
  Then Verify error message is displayed
  And Verify error message text is "Your password is invalid!"