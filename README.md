# Code-alpha_hotel_management_system
Hotel Management System

Author: Muhammad Hussain
Language: Java (Swing GUI & oop)
Database: MySQL
Date: 2026
Project Overview:

The Hotel Management System is a desktop application developed in Java using Swing for the GUI and MySQL for the database. The system provides functionalities to manage hotel operations such as:
     Room booking
     Guest management
     Payment processing
     Dashboard for managing bookings and payments
It is designed to be user-friendly, professional, and fully functional for small to medium-sized hotels.
Key Features
1. Booking Module
Add new bookings with guest details (Name, CNIC, Contact)
Select room type, meal plan, and check-in/check-out dates
Automatic room price based on room type
Payment status selection (Pending/Paid)

Validations:

CNIC must be exactly 13 digits
Phone number must start with 03 and be 11 digits
Check-out date cannot be before check-in date
Auto-clearing of form after successful booking

2. Payment Module

Add payments for bookings using CNIC
Automatically fetch room number and amount from the booking
Select payment method (Cash, Card, Online)
Search payments by CNIC
Professional table view for all payments

3. Dashboard Module

View all bookings and payments in tables
Update and delete records
Search/filter records dynamically
Highlighted table rows for better readability
Tech Stack

Programming Language: Java
GUI: Swing
Database: MySQL
Database Connection: JDBC
IDE: vscode
Installation / Setup

Clone the repository:

git clone https://github.com/<your-username>/HotelManagementSystem.git

Database Setup:

Create a MySQL database named hotel_managment_system

Import the hotel_schema.sql file (if included) or create tables manually:

CREATE TABLE bookings (
    id INT AUTO_INCREMENT PRIMARY KEY,
    room_no VARCHAR(20),
    guest_name VARCHAR(100),
    cnic VARCHAR(13),
    contact_no VARCHAR(15),
    meal_plan VARCHAR(20),
    room_type VARCHAR(20),
    room_price DOUBLE,
    check_in_date DATE,
    check_out_date DATE,
    payment_status VARCHAR(20)
);

CREATE TABLE payment (
    id INT AUTO_INCREMENT PRIMARY KEY,
    bookingid INT,
    room_no VARCHAR(20),
    cnic VARCHAR(13),
    amount DOUBLE,
    payment_method VARCHAR(20),
    FOREIGN KEY (bookingid) REFERENCES bookings(id)
);

Import Project in IDE:

Open vscode
Import as a Java Project
Add MySQL Connector JAR to project dependencies
Run the Application:
Run Main.java or individual forms like (BookingForm.java, PaymentForm.java)

How to Use:

    Booking Module:

       Enter guest details and select room type, meal plan, and payment status
       Click Save Booking
       Form clears automatically after saving

    Payment Module:

       Enter CNIC
       Room number and amount will fetch automatically
       Select payment method and click Pay Now

    Dashboard:

      View, update, delete bookings and payments
      Use search bar to filter records dynamically

Future Enhancements

Add login system for admin and staff
Generate invoices and receipts automatically
Export bookings/payments to Excel or PDF
Add email notifications for booking confirmations
