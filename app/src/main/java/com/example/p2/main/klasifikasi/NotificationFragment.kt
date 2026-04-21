package com.example.p2.main.klasifikasi

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.p2.basic_api.data.local.database.AppDatabase
import com.example.p2.basic_api.data.local.entity.ProductEntity
import com.example.p2.basic_api.data.model.ProductRequest
import com.example.p2.basic_api.data.network.RetrofitInstance
import com.example.p2.basic_api.data.repository.ProductRepository
import com.example.p2.basic_api.ui.viewModel.ProductViewModel
import com.example.p2.basic_api.utils.Resource
import com.example.p2.basic_api.utils.ViewModelFactory
import com.example.p2.databinding.FragmentNotificationBinding
import com.example.p2.basic_api.ui.adapter.home.HomeNewsHorizontalAdapter
import com.example.p2.main.home.HomeNewsHorizontalModel
import com.google.android.material.snackbar.Snackbar

class NotificationFragment : Fragment() {

    private var _binding: FragmentNotificationBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: HomeNewsHorizontalAdapter

    private val productViewModel: ProductViewModel by activityViewModels {
        ViewModelFactory(ProductViewModel::class.java) {
            val repository = ProductRepository(
                RetrofitInstance.getCrudApi(),

                //room p13
                AppDatabase.getDatabase(requireContext()).productDao()
            )
            ProductViewModel(repository)
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        _binding = FragmentNotificationBinding.inflate(inflater, container, false)
        adapter = HomeNewsHorizontalAdapter(emptyList())
        binding.ProductList.adapter = adapter
        binding.ProductList.layoutManager = LinearLayoutManager(this.context)

//        getProduct()
//        createProduct()
        getProductLocal()
        createProductLocal()

        return binding.root

    }

    private fun getProduct() {
        productViewModel.getProducts(requireContext())
        productViewModel.data.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    Log.d("Loading Data", "Mohon Tunggu...")
                    binding.loadingProduct.root.visibility = View.VISIBLE
                    binding.emptyProduct.root.visibility = View.GONE
                    binding.errorProduct.root.visibility = View.GONE
                    binding.ProductList.visibility = View.GONE
                }

                is Resource.Success -> {
                    Log.d("Success", "Data berhasil diambil dari server")
                    binding.loadingProduct.root.visibility = View.VISIBLE
                    binding.emptyProduct.root.visibility = View.GONE
                    binding.errorProduct.root.visibility = View.GONE
                    binding.ProductList.visibility = View.GONE

                    val menuItems = resource.data!!.items.mapIndexed { _, data ->
                        HomeNewsHorizontalModel(data.name, "https://images.unsplash.com/photo-1628430382153-21f667aa2733?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D")
                    }
                    adapter.updateData(menuItems)
                }

                is Resource.Empty -> {
                    Log.d("Empty Data", "Data Tidak Ditemukan")
                    binding.loadingProduct.root.visibility = View.VISIBLE
                    binding.emptyProduct.root.visibility = View.GONE
                    binding.errorProduct.root.visibility = View.GONE
                    binding.ProductList.visibility = View.GONE
                }

                is Resource.Error -> {
                    Log.d("Request Error", "Terjadi Kesalahan: {$resource.message}")
                    binding.loadingProduct.root.visibility = View.VISIBLE
                    binding.emptyProduct.root.visibility = View.GONE
                    binding.errorProduct.root.visibility = View.GONE
                    binding.ProductList.visibility = View.GONE
                    binding.errorProduct.errorMessage.text = resource.message


                    //listener tombol retry yang tampil jika terjadi error
                    binding.errorProduct.retryButton.setOnClickListener {
                        productViewModel.getProducts(requireContext(), true)
                    }
                }
            }
        }
    }

    private fun createProduct() {
        val name = "Buku"
        val desc = "Ini Deskripsi Buku"
        val price = 250000

        val products = listOf(
            ProductRequest( name, desc, price )
        )
        productViewModel.createProduct(requireContext(), products)
        productViewModel.createStatus.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    Log.d("Loading Data","Mengirim Data...")
                }
                is Resource.Success -> {
                    Log.d("Success","Data berhasil diambil dari server")

                    Snackbar.make(
                        binding.root,
                        "Product created successfully!",
                        Snackbar.LENGTH_SHORT
                    ).show()
                }
                is Resource.Error -> {
                    Log.d("Request Error","Terjadi Kesalahan: {$resource.message}")

                    Snackbar.make(
                        binding.root,
                        resource.message ?: "Failed to create product.",
                        Snackbar.LENGTH_LONG
                    ).show()
                }
                else -> {}
            }
        }
    }

    private fun getProductLocal() {
        productViewModel.getProductsLocal()
        productViewModel.dataLocal.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    Log.d("Get Product Room","Memulai pengambilan data lokal Product")
                    binding.loadingProduct.root.visibility = View.VISIBLE
                    binding.emptyProduct.root.visibility = View.GONE
                    binding.errorProduct.root.visibility = View.GONE
                    binding.ProductList.visibility = View.GONE
                }

                is Resource.Success -> {
                    Log.d("Get Product Room","Data lokal Product berhasil diambil")
                    binding.loadingProduct.root.visibility = View.GONE
                    binding.emptyProduct.root.visibility = View.GONE
                    binding.errorProduct.root.visibility = View.GONE
                    binding.ProductList.visibility = View.VISIBLE

                    val menuItems = resource.data!!.mapIndexed { _, data ->
                        HomeNewsHorizontalModel(data.name, "https://images.unsplash.com/photo-1628430382153-21f667aa2733?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D")
                    }
                    adapter.updateData(menuItems)
                    /*Lanjutkan dengan set ke Adapter*/
                }

                is Resource.Empty -> {
                    Log.e("Get Product Room",resource.message.toString())
                    binding.loadingProduct.root.visibility = View.VISIBLE
                    binding.emptyProduct.root.visibility = View.GONE
                    binding.errorProduct.root.visibility = View.GONE
                    binding.ProductList.visibility = View.GONE
                }

                is Resource.Error -> {
                    Log.e("Get Product Room",resource.message.toString())
                    binding.loadingProduct.root.visibility = View.VISIBLE
                    binding.emptyProduct.root.visibility = View.GONE
                    binding.errorProduct.root.visibility = View.GONE
                    binding.ProductList.visibility = View.GONE
                    binding.errorProduct.errorMessage.text = resource.message

                    binding.errorProduct.retryButton.setOnClickListener {
                        productViewModel.getProductsLocal(true)
                    }
                }
            }
        }
    }

    private fun createProductLocal() {
        val name = "Motor Kawasaki"
        val desc = "Motor ini sangat laju"
        val price = 5200000

        val products = ProductEntity(name = name, description = desc, price = price)

        productViewModel.createProductLocal(products)
        productViewModel.createLocalStatus.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    Log.d("Insert Product Room","Memulai penambahan data lokal Product")
                }

                is Resource.Success -> {
                    Log.d("Insert Product Room","Data lokal Product berhasil ditambahkan!")

                    /*Lanjutkan dengan menampilkan SnackBar atau Alert*/
                    Snackbar.make(
                        binding.root,
                        "Product Room created successfully!",
                        Snackbar.LENGTH_SHORT
                    ).show()
                }

                is Resource.Error -> {
                    Log.e("Insert Product Room",resource.message.toString())

                    /*Lanjutkan dengan menampilkan SnackBar atau Alert*/
                    Snackbar.make(
                        binding.root,
                        resource.message ?: "Failed to create product Room.",
                        Snackbar.LENGTH_LONG
                    ).show()
                }

                else -> {}
            }
        }
    }


}