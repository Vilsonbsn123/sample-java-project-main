# General info
This ticket is very similar to a normal ticket in our project.
This task is intended to evaluate how well you can implement a feature based on a real-world ticket.
So please approach this task as if you were working on a real project.
If you have any questions, feel free to reach out to us.
Also if you have any suggestions for improvements outside of this ticket, then that is something
we can talk about in the interview.

# Description
As admin user I want to be able to add new articles

# Acceptance Criteria
## Scenario: Create new article button

**Given** I am logged in as admin user  
**And** I am on the article list page  
**Then** i see a button "Create article"  

## Scenario: New article modal

**Given** I am logged in as admin user  
**And** I am on the article list page  
**And** I click on the "Create article" button  
**Then** I see a modal with a form where i can enter all article data (except id)  
**And** the modal has a cancel and a submit button  
**When** clicking on the cancel button, the modal closes without saving the article  
**When** clicking on the submit button, the modal closes and the article is saved   

## Scenario: Non-Admin user

**Given** I am logged in as non-admin user  
**And** I am on the article list page  
**Then** I do not see the "Create article" button

# Technical information
Add a request and a service test for the new article creation.
