Feature: Report an issue against another unit

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT

     And user click on Report an issue in dashboard
     And user click on Report an issue RIC
     
     And user click report an issue against another unit RIA
     And user uploads image RIA
     And user click and select category RIA
     And user click and select community RIA
     And user click and select precinct RIA
     And user click and select unit number RIA
     And user enters additional note RIA
     And user click on Done RIA
     

 

    
    
Examples:
| email 			  | password |
|d255d6@maila42.com   |EX@logi(123|
             