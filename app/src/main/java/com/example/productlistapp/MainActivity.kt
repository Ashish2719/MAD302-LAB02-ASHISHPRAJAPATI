/**
 * Course: MAD302
 * Lab: Lab 2
 * Name: Ashish Prajapati
 * Student ID: A00194842
 * Date: April 7,2026
 * Description: This activity displays a list of products using RecyclerView.
 * When the user taps a product, the app opens DetailActivity and sends the
 * selected product information using Intent extras.
 */


package com.example.productlistapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

/**
 * MainActivity is the first screen of the app.
 * It shows a list of products in a RecyclerView.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var productAdapter: ProductAdapter
    private lateinit var productList: ArrayList<Product>

    /**
     * Called when the activity is first created.
     *
     * @param savedInstanceState The previously saved state of the activity, if any.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewProducts)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Sample product list with at least 6 products as required
        productList = arrayListOf(
            Product(
                "Protein Bar",
                "$3.99",
                "A delicious chocolate protein bar that is perfect for quick energy and post-workout snacking."
            ),
            Product(
                "Protein Shake",
                "$5.49",
                "A smooth vanilla protein shake that helps with muscle recovery after exercise."
            ),
            Product(
                "Protein Butter",
                "$6.99",
                "A creamy high-protein spread that tastes great on toast, fruit, or by itself."
            ),
            Product(
                "Greek Yogurt",
                "$4.79",
                "A rich and healthy Greek yogurt with high protein and a light, fresh taste."
            ),
            Product(
                "Granola Mix",
                "$7.25",
                "A crunchy granola mix made with oats, nuts, and dried fruit for a healthy snack."
            ),
            Product(
                "Energy Drink",
                "$2.99",
                "A refreshing drink that gives you a quick boost of energy during busy days."
            )
        )

        productAdapter = ProductAdapter(productList) { selectedProduct ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("product_name", selectedProduct.name)
            intent.putExtra("product_price", selectedProduct.price)
            intent.putExtra("product_description", selectedProduct.description)
            startActivity(intent)
        }

        recyclerView.adapter = productAdapter
    }
}