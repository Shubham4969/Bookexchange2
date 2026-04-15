# Project Report: Book Exchange Application

## 1. Project Overview
The **Book Exchange** application is an Android-based platform designed to facilitate the buying, selling, and exchanging of books among users. It provides a localized marketplace where users can list their used books and find others available for purchase or trade.

## 2. Key Features
*   **User Authentication:** Complete flow including Signup, Login, Forgot Password (with OTP verification), and Personal Details management.
*   **Book Listing (Selling):** Users can list books by providing details such as title, price, condition, and uploading an image.
*   **Book Discovery (Buying):** A searchable home screen displaying available books with filtering options.
*   **Shopping Cart:** Users can add books to a cart, manage items, and proceed to a checkout flow.
*   **Profile Management:** Dedicated sections for user accounts, personal details, and profile settings.
*   **Local Data Persistence:** Uses SQLite to store user credentials, book listings, and cart items locally on the device.

## 3. Technical Stack
*   **Language:** Java
*   **Minimum SDK:** Android 24 (Nougat)
*   **Target SDK:** Android 34 / 35
*   **Database:** SQLite (`SQLiteOpenHelper`)
*   **UI Components:** RecyclerView, CardView, Fragments, Material Design Components.
*   **Authentication:** Firebase Auth (Integrated) and Local SQLite-based auth.
*   **Storage:** SharedPreferences for session management.

## 4. Database Schema (SQLite)
The application uses a database named `BookDB` with the following tables:
*   **users:** Stores `id`, `email`, and `password`.
*   **books:** Stores `id`, `title`, `price`, `condition`, `image` (resource ID), and `userId` (owner).
*   **cart:** Stores items added to the cart with details similar to the books table.

## 5. Major Components & Classes
*   **MainActivity / WelcomeActivity:** Entry points for the application.
*   **HomeActivity:** The main dashboard for browsing books.
*   **BookAdapter:** Custom RecyclerView adapter for displaying book lists with Buy/Edit/Delete actions.
*   **DBHelper:** Centralized class for all database CRUD operations.
*   **CartManager:** Utility class to manage the state of the shopping cart during a session.
*   **SellActivity / SellBookActivity:** Interfaces for users to input book data.

## 6. Project Structure
*   `com.example.bookexchange`: Contains all Java logic and Activity classes.
*   `res/layout`: XML layouts for activities, fragments, and custom list items (`item_book.xml`).
*   `res/drawable`: Vector assets and icons (`ic_home.xml`, `ic_cart.xml`).

---
**Report Generated for:** Book Exchange Project
**Date:** May 2024
