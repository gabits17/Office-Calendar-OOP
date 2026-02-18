# Office Calendar: Event and Meetings Management
A console based Java application that simulates a **calendar system for managing company events and meetings**, giving its priority, time, topics and the user's account type. This project was developed as part of the **Object-Oriented Programming** course.

## Overview
Office-Calendar allows a company users to:
- Register different types of accounts (`register <email>`)
- List all accounts registered (`accounts`)
- Create and manage events (`create <email> <event> <priority> <date> <hour> <topics>`)
- List all events of an account (`events <email>`)
- Invite participants to events (`invite <email1> <email2> <event>`)
- Respond to invitations (`response <email1> <email2> <event>`)
- Handle scheduling conflicts, given the priority of the events
- Give event's details (`event <email> <event>`)
- Filter events by its topics (`topics <topic1> <topic2> <...>`

### Account Types
- **Guest**
  - Cannot create any event
  - Can only accept/reject invitations to events
- **Staff**
  - Can only create medium-priority events
  - Automatically accepts high-priprity invitations
- **Manager**
  - Can create both medium and high-priority events
  - Can accept/decline invitations freely
 
This project demonstrates **Interfaces**, **Inheritance**, **Exception handling**, **Encapsulation**, **Polymorphism** and **Separation of Concerns** OOP concepts.

### To Run
1. Clone the repo `git repo <url>`
2. Open it in Intellij IDEA (or a similar IDEA)
3. Run the `Main` Class
4. Interact using console commands (the assignment is given for details)
