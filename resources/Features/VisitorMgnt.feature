Feature: Visitor mgnt service request


   Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
   
   And user will click on visitorMgnt
   And user will enter mobileNumber
   And user will enter VisitorName
   And user will enter VisitorEmail
   #And user will click and select visitorType
   And user will upload VisitorID
   And user will click and select Community
   #And user will click and select Precincts 
   And user will click and select unitnumber
   And user will click and select CheckIndate
   And user will click and select CheckInTime
   And user will click and select CheckOutdate
   #And user will select frequest user 
   And user will add additional note
   And user will click on VisitorSubmit
    
    
      Examples:
| email 			  | password |
|d255d6@maila42.com   |EX@logi(123|