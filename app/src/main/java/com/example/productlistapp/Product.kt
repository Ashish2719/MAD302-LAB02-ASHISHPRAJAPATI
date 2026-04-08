/**
 * Course: MAD302
 * Lab: Lab 2
 * Name: Ashish Prajapati
 * Student ID: A00194842
 * Date: April 7, 2026
 * Description: This data class stores product information such as name,
 * price, and description.
 */
package com.example.productlistapp

/**
 * Product data class used to hold the product details.
 *
 * @property name The name of the product
 * @property price The price of the product
 * @property description The description of the product
 */
data class Product(
    val name: String,
    val price: String,
    val description: String
)