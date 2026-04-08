/**
 * Course: MAD302
 * Lab: Lab 2
 * Name: Ashish Prajapati
 * Student ID: A00194842
 * Date: April 7, 2026
 * Description: This adapter connects product data to the RecyclerView and
 * handles product click events using a lambda function.
 */
package com.example.productlistapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class ProductAdapter(
    private val productList: List<Product>,
    private val onItemClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvProductName: TextView = itemView.findViewById(R.id.tvProductName)
        val tvProductPrice: TextView = itemView.findViewById(R.id.tvProductPrice)
        val tvProductDescriptionShort: TextView = itemView.findViewById(R.id.tvProductDescriptionShort)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }
    
    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]

        holder.tvProductName.text = product.name
        holder.tvProductPrice.text = product.price
        holder.tvProductDescriptionShort.text = product.description

        holder.itemView.setOnClickListener {
            onItemClick(product)
        }
    }

    /**
     * Returns the total number of products.
     *
     * @return The size of the product list
     */
    override fun getItemCount(): Int {
        return productList.size
    }
}