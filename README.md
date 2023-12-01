

**PROJECT OUTLINE: LIBRARY MANAGEMENT SYSTEM**

To support the effective and efficient management of various library resources, I intend to develop a library management system for a university.

This system will be helpful for librarians as well as college students due to the following reasons: 
- Students can quickly browse all the books available in the library and librarians can continuously monitor the volumes issued and returned.
- Compared to a manual approach, which can be time-consuming and prone to mistakes, this is more reliable. 
- This management system is particularly effective because it records the borrower's identity, the titles of the books they have borrowed, the date they were issued, the date they were returned, and any fines. 

I am particularly excited about this project as I am an avid reader and often borrowed books from my local library back in Singapore. They had a very efficient managing system which made borrowing books an easy and efficient process. I am looking forward to making my own library management system.


**USER STORIES**

- As a user, I want to be able to add a book recently issued to the list of BorrowedBooks
- As a user, I want to be able to view the books currently available in the library in each genre
- As a user, I want to be able to see how many times a certain book is borrowed
To find out about the most popular books
- As a user, I want to be able to see the issue and return date of the books borrowed to calculate any fines if applicable

phase 2:
- As a user, when I start the application, I want to be
able to load my library state 
- As a user, when I quit the application, I want to be reminded to save my
current library state(addition or removal of new books and members)

# Instructions for Grader

- You can generate the first required action related to the user story "adding multiple Xs to a Y" by clicking 
  "Add Book" to add book to list of books and "Add Member" to add member to list of members.
- You can generate the second required action related to the user story "adding multiple Xs to a Y" by clicking 
 "Display Available Books" and "Display Members" to view the added books and members respectively. You can also
 remove a book and member by clicking on "Remove Book" and "Remove Member" respectively.
- You can locate my visual component by seeing the splash image in the background when the application starts.
- You can save the state of my application by clicking "Save Data"
- You can reload the state of my application by clicking "Load Data"

"Phase 4: Task 2"

Thu Nov 30 20:09:32 PST 2023: Book added: hhh

Thu Nov 30 20:09:32 PST 2023: Member added: Dish

Thu Nov 30 20:09:49 PST 2023: Member added: asasa

Thu Nov 30 20:10:19 PST 2023: Book added: Book1


"Phase 4: Task 3"

While looking at my UML diagram, I see that library class has a list of books and a list of members which violates the single responsibility principle. This is due to the fact that it is responsible for managing the internal state of the library and interacting with external members as well. 

A possible way of refactoring would include making a 'BookManager' and 'MemberManager' class which will handle the operations related to books and members respectively.

This would improve the overall structure of the design and make it easier for debugging and scaling.



