Feature: CRM Lead Management Functionality

  @lead
  Scenario:  CRM Page Validation
    Given User is on CRM panel 
    Then User should see  Telemarketing Leads heading
    And User should see  dashboard summary cards
    And User should see  Daily Call Target section
    And User should see  Call Volume Trends section


  @positive
  Scenario Outline: Verify dashboard summary cards
    Given User is on the CRM Leads page
    Then User should see "<card>" with value "<value>"
    Examples:

      | card          | value |
      | Total Leads   | 0     |
      | Fresh Leads   | 0     |
      | Follow-Up     | 0     |
      | Interested    | 0     |
      | No Interested | 0     |
      | Conversion    | 0%    |


  @positive2
  Scenario Outline: Verify lead category navigation
    Given User is on CRM Leads page
    When User clicks the "<tab>" tab
    Then User should see the respective lead section

    Examples:

      | tab         |
      | Fresh Leads |
      | Follow-Up   |
      | Interested  |
      | Closed      |

  @positive3
  Scenario: Verify refresh button functionality
    Given User is on CRM Lead page
    When User clicks the refresh button
    Then User should see the lead queue refreshed


  @positive4
  Scenario: Verify lead table headings

    Given Users is on CRM Leads page

    Then User should see a Lead ID
    And User should see a Customer Name
    And User should see Phone
    And User should see Interest
    And User should see Time
    And User should see Status
    And User should see Actions


  @positive5
  Scenario: Verify daily call target information

    Given User is in CRM Leads page
    Then User should see the daily call target as "25/50"
    And User should see the quota reached as "50%"



  @negative
  Scenario Outline: Verify lead search with invalid details
    Given User on CRM Lead page
    When Users enters the "<search>" in the lead search field
    Then User should see the "No Data Found" message

    Examples:

      | search          |
      | INVALID001      |
      | UnknownCustomer |
      | 0000000000      |
      | @#$%^           |
      | abc123xyz       |


  @negative1
  Scenario: Verify lead search with empty input
    Given User at CRM Leads page
    When User leaves the lead search field empty
    Then User should not see any invalid search error


  

 