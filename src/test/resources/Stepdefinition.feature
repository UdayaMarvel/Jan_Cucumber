@Nykaaman
Feature: com.NykaaMan.Gadgets.stepdefinition


Background: common function
Given launch the browser
When pass the url "https://www.nykaaman.com/"

@sanity @smoke
Scenario: Categories.cases_and_covers
 Given launch the nykaaman
 When user clicks on gadgets
 And user search for a case one dim map
 |case|mobile|
 |case1|iphone|
 |case2|Nokia|
 |case3|samsung|
 And select the cases and covers in categories
 #Then validate the list of products 
 #And executing dryRun
 #
#Scenario Outline: Multiple execution with different data
 #Given launch the nykaaman 
 #When user clicks on gadgets
 #And user search for a case "<cases>" 
 #And select the cases and covers in categories
 #Then validate the list of products "<username>"
 #And executing dryRun
 #
 #Examples:
 #|cases|username|password|
 #|iphone case|udaya|1234|
 #|Nokia case|marvel|12312412|
 #|samsung case|value|12412|
 
#@smoke @sanity
#Scenario: Categories.cases_and_covers
 #Given launch the nykaaman
 #When user clicks on gadgets
 #And select the cases and covers in categories
 #Then validate the list of products 
 
 #Scenario: Categories.cases_and_covers
 #Given launch the nykaaman
 #When user clicks on gadgets
 #And select the cases and covers in categories
 #Then validate the list of products 
 #
 #Scenario: Categories.cases_and_covers
 #Given launch the nykaaman
 #When user clicks on gadgets
 #And select the cases and covers in categories
 #Then validate the list of products 