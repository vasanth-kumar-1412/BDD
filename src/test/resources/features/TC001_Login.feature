Feature: Verifying omrbranch login details
Scenario Outline: Verify with login data

Given User is on the omr page
When User login "<userName>" and "<password>"
Then User should verify after login success message "Welcome Mohammed Azeem"

Examples:
|userName|password|
| azeem.azeem207@gmail.com|DADmen@009|