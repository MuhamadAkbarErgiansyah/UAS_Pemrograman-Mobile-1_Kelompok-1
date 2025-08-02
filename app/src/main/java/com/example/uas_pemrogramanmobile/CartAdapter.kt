package com.example.uas_pemrogramanmobile.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.example.uas_pemrogramanmobile.R
import com.example.uas_pemrogramanmobile.models.CartItem
import java.text.NumberFormat
import java.util.*

class CartAdapter(
    val onQuantityChangeListener: (CartItem, Int) -> Unit,
    val onDeleteClickListener: (String) -> Unit,
    val onItemSelectedListener: (CartItem, Boolean) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    private val cartItems = mutableListOf<CartItem>()

    var selectedItemsIds: Set<String> = emptySet()

    val currentList: List<CartItem>
        get() = cartItems

    fun updateCartItems(newItems: List<CartItem>) {
        cartItems.clear()
        cartItems.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun getItemCount() = cartItems.size

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]
        holder.bind(cartItem)
    }

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(cartItem: CartItem) {
            val checkbox = itemView.findViewById<CheckBox>(R.id.checkboxItem1)
            val nameText = itemView.findViewById<TextView>(R.id.tvProductName)
            val priceText = itemView.findViewById<TextView>(R.id.tvProductPrice)
            val quantityText = itemView.findViewById<TextView>(R.id.etQuantity)
            val btnDelete = itemView.findViewById<ImageButton>(R.id.btnDelete)

            nameText.text = cartItem.productName
            val format = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
            format.maximumFractionDigits = 0
            priceText.text = format.format(cartItem.productPrice)

            quantityText.text = cartItem.quantity.toString()

            checkbox.setOnCheckedChangeListener(null)
            checkbox.isChecked = selectedItemsIds.contains(cartItem.id)
            checkbox.setOnCheckedChangeListener { _, isChecked ->
                onItemSelectedListener(cartItem, isChecked)
            }



            btnDelete.setOnClickListener {
                onDeleteClickListener(cartItem.id)
            }
        }
    }
}
