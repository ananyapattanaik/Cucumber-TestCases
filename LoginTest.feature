Feature: Checking Login & Logiut Functionality 
 
Scenario:Successful Login with Valid Credentials 

Given User should open chrome browser
When User should Enter Url in Browser
When User should navigate home page
And Enter UserName and Password in Edit Box
And Click on Login PushBotton
Then Message displayed "Login Successfully"
