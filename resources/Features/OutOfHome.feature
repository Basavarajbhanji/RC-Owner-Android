Feature: Out of home

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user click on out home
    And user click on new
    And user click go date
    And user click on go next button
    And user click and select hour
    And user click and select minutes
    And user click go time next button
    And user clcik back date
    And user click on back next button
    And user clcik and select back hours
    And user clcik and select back minutes
    And user clcik back time next button
    And user clcik and select unit number dropdown
    
    And user enter Emergency contact name OOH
    And user enter emergency cotact email OOH
    And user enter emergency contact number OOH
    And user enter emergency contact emirates ID OOH
    And user enter note OOH
    
    And user click on submit button OOH
    
    
    
Examples:
| email 			  | password |
|d255d6@maila42.com   |EX@logi(123|
             