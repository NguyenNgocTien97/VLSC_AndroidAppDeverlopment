package vn.edu.vlsc.lab6.ui

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import coil.load
import vn.edu.vlsc.lab6.R
import vn.edu.vlsc.lab6.databinding.ActivityDetailBinding
import vn.edu.vlsc.lab6.viewmodel.DetailViewModel

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private val viewModel: DetailViewModel by viewModels()
    private var productId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.apply {
            title = getString(R.string.detail_title)
            setDisplayHomeAsUpEnabled(true)
        }

        applyWindowInsets()

        productId = intent.getIntExtra(EXTRA_PRODUCT_ID, -1)
        if (productId != -1) {
            observeViewModel()
            viewModel.loadProductDetail(productId)
        } else {
            finish()
        }

        binding.btnRetry.setOnClickListener {
            if (productId != -1) {
                viewModel.loadProductDetail(productId)
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }

    private fun applyWindowInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.detailMain) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun observeViewModel() {
        viewModel.product.observe(this) { product ->
            binding.apply {
                scrollView.visibility = View.VISIBLE
                layoutError.visibility = View.GONE

                tvTitle.text = product.title
                tvPrice.text = getString(R.string.product_price, product.price)

                if (product.rating != null) {
                    tvRating.text = getString(R.string.rating_format, product.rating.rate, product.rating.count)
                    tvRating.visibility = View.VISIBLE
                } else {
                    tvRating.visibility = View.GONE
                }

                if (!product.category.isNullOrEmpty()) {
                    tvCategory.text = getString(R.string.category_format, product.category)
                    tvCategory.visibility = View.VISIBLE
                } else {
                    tvCategory.visibility = View.GONE
                }

                tvDescription.text = product.description ?: ""

                imgProduct.load(product.imageUrl) {
                    crossfade(true)
                }
            }
        }

        viewModel.isLoading.observe(this) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.errorMessage.observe(this) { errorMsg ->
            if (errorMsg != null) {
                binding.tvError.text = getString(R.string.error_network_prefix, errorMsg)
                binding.layoutError.visibility = View.VISIBLE
                binding.scrollView.visibility = View.GONE
            }
        }
    }

    companion object {
        const val EXTRA_PRODUCT_ID = "extra_product_id"
    }
}
