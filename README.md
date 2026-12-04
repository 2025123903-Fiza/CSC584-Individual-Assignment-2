# CSC584-Individual-Assignment-2
# Student Profile Management System

## Student Details
* **Student Name:** Noor Hafizah Binti Mohd Yusoff
* **Student ID:** 2025123903
* **Programme / Course:** Bachelor of Information Technology (Hons.) / CSC584

## Brief Project Description
The Student Profile Management System is a web application designed to store and manage user information using the Model-View-Controller (MVC) architectural pattern. It integrates HTML forms, Java Servlets, JavaBeans, JDBC, Apache Derby (`StudentProfilesDB`), and JSP pages to perform seamless data persistence and retrieval

## List of Implemented Features
* **Profile Registration:** Allows users to input personal details including Name, Student ID, Programme, Email, Hobbies, and Self-Introduction.
* **Database Integration:** Securely connects to Apache Derby database using JDBC (`PreparedStatement`) to prevent SQL injection and ensure data persistence.
* **View All Profiles:** Displays all registered student records inside a structured, styled data table.
* **Search Functionality:** Enables real-time searching of student records by Student ID or Name using `LIKE` SQL queries.
* **Edit & Update Profile:** Allows users to modify existing profile details while protecting primary keys (`studentID`) from unauthorized alteration.
* **Delete Record:** Provides a secure deletion mechanism with a JavaScript confirmation prompt before removing records from the database.
* **Responsive UI/UX:** Styled completely with custom CSS (`style.css`), featuring structured forms, intuitive button groups, and clean table layouts.

## Screenshots of the System

### 1. Registration Form (`index.html`)
![1](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/1.jpeg)

### 2. Submitted Profile Page (`profile.jsp`)
![2](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/2.jpeg)

### 3. View All Profiles (`viewProfiles.jsp`)
![3](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/3.jpeg)

### 4. Edit Student Profile (`editProfile.jsp`)
![4](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/4.jpeg)

### 5. Search Functionality Results
![5](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/5.jpeg)

### 6 & 7. Additional Record Creation & Table View
![6](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/6.jpeg)
![7](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/7.jpeg)

### 8, 9 & 10. Profile Management & Deletion Prompt
![8](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/8.jpeg)
![9](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/9.jpeg)
![10](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/10.jpeg)

### 11. Final Updated Profile List
![11](https://raw.githubusercontent.com/2025123903-Fiza/CSC584-Individual-Assignment-2/master/CSC584-Individual-Assignment-2/OUTPUT_INDIVIDUAL_ASSIGNMENT_2_CSC584/11.jpeg)
