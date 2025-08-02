package com.example.uas_pemrogramanmobile

import android.graphics.Paint // Import ini untuk efek coretan
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.firebase.firestore.FirebaseFirestore
import com.bumptech.glide.Glide
import android.widget.Button
import android.widget.ImageButton
import android.view.View
import android.widget.LinearLayout
import android.util.Log
import com.google.firebase.Timestamp
import java.io.Serializable
import java.util.HashMap

class ProductDetail : AppCompatActivity() {

    // Deklarasi variabel untuk UI elements
    private lateinit var productImage: ImageView
    private lateinit var productBrand: TextView
    private lateinit var productRating: TextView
    private lateinit var productReviewsCount: TextView
    private lateinit var productName: TextView
    private lateinit var productPriceCurrent: TextView
    private lateinit var productPriceOriginal: TextView
    private lateinit var productDescription: TextView

    // Inisialisasi Firebase Firestore
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        // Inisialisasi Firebase Firestore
        db = FirebaseFirestore.getInstance()

        // Inisialisasi UI elements dari layout activity_product_detail.xml
        productImage = findViewById(R.id.product_image)
        productBrand = findViewById(R.id.product_brand)
        productRating = findViewById(R.id.product_rating)
        productReviewsCount = findViewById(R.id.product_reviews_count)
        productName = findViewById(R.id.product_name)
        productPriceCurrent = findViewById(R.id.product_price_current)
        productPriceOriginal = findViewById(R.id.product_price_original)
        productDescription = findViewById(R.id.product_description)

        // Mengatur Toolbar (tombol kembali)
        val toolbar: androidx.appcompat.widget.Toolbar = findViewById(R.id.toolbar_detail)
        setSupportActionBar(toolbar) // Set toolbar sebagai action bar
        supportActionBar?.setDisplayHomeAsUpEnabled(true) // Tampilkan tombol kembali
        supportActionBar?.title = "" // Hapus judul default jika ingin TextView di tengah yang aktif

        toolbar.setNavigationOnClickListener {
            onBackPressedDispatcher.onBackPressed() // Aksi saat tombol kembali diklik
        }

        // --- Menerima ID Produk dari Intent ---
        val productId = intent.getStringExtra("product_id")

        if (productId != null && productId.isNotEmpty()) { // Tambahkan cek isNotEmpty
            loadProductDetails(productId)
        } else {
            Toast.makeText(this, "ID Produk tidak valid. Silakan coba produk lain.", Toast.LENGTH_SHORT).show()
            finish() // Tutup activity jika tidak ada ID produk
        }

        // Menambahkan listener untuk tombol "Keranjang" dan "Beli Sekarang"
        val btnAddToCart: Button = findViewById(R.id.btn_add_to_cart)
        val btnBuyNow: Button = findViewById(R.id.btn_buy_now)

        btnAddToCart.setOnClickListener {
            showBottomSheetDialog(R.layout.bottom_sheet_product_options)
        }

        btnBuyNow.setOnClickListener {
            showBottomSheetDialog(R.layout.bottom_sheet_product_beli)
        }
    }

    private fun showBottomSheetDialog(layoutResId: Int) {

        val bottomSheetView = layoutInflater.inflate(layoutResId, null)
        val dialog = BottomSheetDialog(this)
        val tvQuantity = bottomSheetView.findViewById<TextView>(R.id.tv_quantity)

        dialog.setContentView(bottomSheetView)

        val btnBottomSheetAction = bottomSheetView.findViewById<Button>(R.id.btn_bottom_sheet_action)
        if (layoutResId == R.layout.bottom_sheet_product_options) {
            btnBottomSheetAction.text = "KERANJANG"
        } else if (layoutResId == R.layout.bottom_sheet_product_beli) {
            btnBottomSheetAction.text = "BELI SEKARANG"
        }

        btnBottomSheetAction.setOnClickListener {
            val selectedSize = when {
                bottomSheetView.findViewById<android.widget.RadioButton>(R.id.rb_size_m)?.isChecked == true -> "M"
                bottomSheetView.findViewById<android.widget.RadioButton>(R.id.rb_size_l)?.isChecked == true -> "L"
                bottomSheetView.findViewById<android.widget.RadioButton>(R.id.rb_size_xl)?.isChecked == true -> "XL"
                else -> null
            }

            if (selectedSize == null) {
                Toast.makeText(this, "Silakan pilih ukuran terlebih dahulu.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val userId = com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid
            if (userId == null) {
                Toast.makeText(this, "Silakan login terlebih dahulu.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val productNameStr = productName.text.toString()
            val productPriceStr = productPriceCurrent.text.toString().replace("Rp", "").replace(".", "")
            val productImageUrl = intent.getStringExtra("imageUrl") ?: ""

            val quantity = tvQuantity.text.toString().toIntOrNull() ?: 1

            val cartItemId = db.collection("users").document(userId)
                .collection("cartItems").document().id

            val cartItem = hashMapOf(
                "id" to cartItemId,
                "productName" to productNameStr,
                "productPrice" to productPriceStr.toLongOrNull() ?: 0L,
                "size" to selectedSize,
                "quantity" to quantity,
                "productImageUrl" to productImageUrl,
                "timestamp" to com.google.firebase.Timestamp.now()
            )

            db.collection("users").document(userId)
                .collection("cartItems").document(cartItemId)
                .set(cartItem)
                .addOnSuccessListener {
                    Toast.makeText(this, "Berhasil ditambahkan ke keranjang.", Toast.LENGTH_SHORT).show()
                    dialog.dismiss()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Gagal menyimpan ke keranjang.", Toast.LENGTH_SHORT).show()
                }
        }



        dialog.setOnShowListener {
            val bottomSheet = dialog.findViewById<View>(com.google.android.material.R.id.design_bottom_sheet)
            bottomSheet?.post {
                val buttonBar = findViewById<LinearLayout>(R.id.bottom_button_bar)
                val behavior = com.google.android.material.bottomsheet.BottomSheetBehavior.from(bottomSheet)

                // Set the peek height to align with the top of the button bar
                behavior.peekHeight = buttonBar.top

                // Log for debugging
                android.util.Log.d("ProductDetail", "Button Bar Top: ${buttonBar.top}")
                android.util.Log.d("ProductDetail", "BottomSheet Peek Height: ${behavior.peekHeight}")
            }
        }

        val btnMinus = bottomSheetView.findViewById<ImageButton>(R.id.btn_quantity_minus)
        val btnPlus = bottomSheetView.findViewById<ImageButton>(R.id.btn_quantity_plus)

        var quantity = 1
        tvQuantity.text = quantity.toString()

        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                tvQuantity.text = quantity.toString()
            }
        }

        btnPlus.setOnClickListener {
            quantity++
            tvQuantity.text = quantity.toString()
        }

        dialog.show()
    }

    private fun hashMapOf(
        pairs: Pair<String, String>,
        pairs1: Pair<String, String>,
        pairs2: Serializable,
        pairs3: Pair<String, String>,
        pairs4: Pair<String, Int>,
        pairs5: Pair<String, String>,
        pairs6: Pair<String, Timestamp>
    ): HashMap<String, Comparable<*>> {
        TODO("Not yet implemented")
    }




    // Fungsi untuk memuat detail produk dari Firebase
    private fun loadProductDetails(productId: String) {
        db.collection("products").document(productId)
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    // Mapping data dari Firestore ke UI
                    val name = document.getString("name")
                    val brand = document.getString("brand")
                    val currentPrice = document.getString("currentPrice")
                    val originalPrice = document.getString("originalPrice")
                    val description = document.getString("description")
                    val rating = document.getDouble("rating") // Tipe data Double untuk angka desimal
                    val reviewsCount = document.getLong("reviewsCount") // Tipe data Long untuk angka bulat
                    val imageUrl = document.getString("imageUrl")

                    // Mengisi UI dengan data yang diambil
                    productName.text = name ?: "Nama Produk Tidak Ada" // Default jika null
                    productBrand.text = brand ?: "Brand Tidak Ada"     // Default jika null
                    productPriceCurrent.text = currentPrice ?: "Harga Tidak Tersedia" // Default jika null
                    productDescription.text = description ?: "Deskripsi Tidak Tersedia" // Default jika null

                    // Mengatur harga asli dengan efek coretan jika ada
                    if (!originalPrice.isNullOrEmpty()) {
                        productPriceOriginal.text = originalPrice
                        // Ini adalah baris penting untuk efek coretan
                        productPriceOriginal.paintFlags = productPriceOriginal.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                        productPriceOriginal.visibility = android.view.View.VISIBLE // Pastikan terlihat
                    } else {
                        productPriceOriginal.text = ""
                        productPriceOriginal.visibility = android.view.View.GONE // Sembunyikan jika tidak ada harga asli
                    }

                    // Mengatur rating dan reviews count
                    productRating.text = rating?.toString() ?: "N/A" // Konversi Double ke String
                    productReviewsCount.text = "(${reviewsCount?.toString() ?: "0"})"

                    // Memuat gambar menggunakan Glide
                    if (!imageUrl.isNullOrEmpty()) {
                        Glide.with(this)
                            .load(imageUrl)
                            .placeholder(R.drawable.placeholder) // Pastikan drawable ini ada di res/drawable
                            .error(R.drawable.error) // Pastikan drawable ini ada di res/drawable
                            .into(productImage)
                    } else {
                        // Jika URL gambar kosong, tampilkan gambar error
                        productImage.setImageResource(R.drawable.error) // Pastikan drawable ini ada di res/drawable
                        Toast.makeText(this, "Gambar produk tidak tersedia.", Toast.LENGTH_SHORT).show()
                    }

                } else {
                    Toast.makeText(this, "Produk tidak ditemukan di database.", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
            .addOnFailureListener { exception ->
                Toast.makeText(this, "Gagal memuat detail produk: ${exception.message}", Toast.LENGTH_LONG).show()
                finish()
            }
    }
}