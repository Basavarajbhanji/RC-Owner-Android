Feature: My pet registration service request

  

 
  Scenario Outline: Successfull login
    Given User will enters Email as "<email>" and Password as "<password>"
    And User will click on Login
    And Click on the GOT IT
    And Again Click on the GOT IT
    
    And user will click on services
    And user will click on newServiceRequest
    
   
    
    And user will click MyPetRegistration
#    And user will click and select unitNumber MPR
    And user will select PetType
    And user will select PetGender
    And user will enter breed name
    And user will enter Microchip number
    And user will enter petName
    And user will enter petAge
    And user will enter petColour
    And user will enter petWeight
    And user will upload petPhoto
    And user will upload medicalReport
    And user will upload petID
    And user will click on submit MPR
    
    
    
    
    Examples:
| email 			  | password |
|d255d6@maila42.com   |EX@logi(123|
             