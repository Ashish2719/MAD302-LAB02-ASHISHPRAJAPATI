# MAD302 Lab 2 – Product List Android App

## 👤 Student Information
- **Name:** Ashish Prajapati
- **Student ID:** A00194842

---

## 📱 Project Description
This Android application displays a list of products using a RecyclerView.  
Users can tap on any product to navigate to a detail screen where full product information is shown.

The app focuses on interaction, click handling, and navigation between screens using Intent.

---

## 🚀 Features
- Displays **6 products** (name, price, description)
- Uses **RecyclerView with custom adapter**
- Implements **lambda-based click handling**
- Navigates to a second screen (**DetailActivity**) using Intent
- Passes product data between activities
- Uses **null safety** when receiving data
- Displays full product details on the detail screen
- Clean and modern UI design

---

## 🛠️ Technologies Used
- Kotlin
- Android Studio
- RecyclerView
- Intent (Activity Navigation)
- XML Layout Design

---

## 📂 Project Structure

com.example.productlistapp
│
├── MainActivity.kt # Displays product list using RecyclerView
├── ProductAdapter.kt # Custom adapter for RecyclerView
├── Product.kt # Data class for product model
├── DetailActivity.kt # Displays full product details
│
res/layout/
├── activity_main.xml # Main screen layout
├── item_product.xml # Product item layout
├── activity_detail.xml # Detail screen layout
│
res/drawable/
└── bg_product_card.xml # Custom card background



---

## 🔄 How It Works
1. The app starts with **MainActivity**
2. Products are displayed using **RecyclerView**
3. When a user taps a product:
    - A click event is triggered using lambda
    - An Intent is used to open **DetailActivity**
4. Product data (name, price, description) is passed using Intent extras
5. **DetailActivity** receives the data safely using null-safe Kotlin code
6. The selected product information is displayed on the screen

---
