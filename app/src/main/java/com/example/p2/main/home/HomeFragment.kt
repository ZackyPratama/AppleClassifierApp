package com.example.p2.main.home

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.p2.R
import com.example.p2.basic_api.data.network.RetrofitInstance
import com.example.p2.basic_api.data.repository.UserRepository
import com.example.p2.basic_api.ui.adapter.home.HomeNewsHorizontalAdapter
import com.example.p2.basic_api.ui.viewModel.UserViewModel
import com.example.p2.basic_api.utils.Resource
import com.example.p2.basic_api.utils.ViewModelFactory
import com.example.p2.databinding.FragmentHomeBinding
import com.example.p2.LoginActivity
import com.example.p2.main.faq.FAQActivity
import com.example.p2.main.klasifikasi.FragmentKlasifikasi
import com.example.p2.main.webview_wiki_activity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class HomeFragment : Fragment() {

    //deklarasi view binding
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var auth: FirebaseAuth
    private lateinit var database: DatabaseReference


//    private val userViewModel : UserViewModel by lazy{
//        val repository = UserRepository(RetrofitInstance.getJsonPlaceholderApi())
//        ViewModelProvider(
//            this,
//            ViewModelFactory(UserViewModel::class.java) { UserViewModel(repository) }
//        )[UserViewModel::class.java]
//
//    }

    private val userViewModel: UserViewModel by activityViewModels {
        ViewModelFactory(UserViewModel::class.java) {
            val repository = UserRepository(RetrofitInstance.getJsonPlaceholderApi())
            UserViewModel(repository)
        }
    }
    private fun displayCurrentDate(binding: FragmentHomeBinding) {
        val currentDate = java.text.SimpleDateFormat("EEEE, dd-MM-yyyy", java.util.Locale.getDefault()).format(java.util.Date())
        binding.tanggal.text = currentDate
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        //deklarasi view binding untuk home fragment
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        //val view = inflater.inflate(R.layout.fragment_home, container, false)
        auth = FirebaseAuth.getInstance()
        database = FirebaseDatabase.getInstance().getReference("Users")


        // Set tanggal ke TextView
        displayCurrentDate(binding)  // Menampilkan tanggal saat ini
        //menggunakan viewBinding
        setupAutoSlide(binding)
        setupGridMenu(binding)
        apiNewsHorizontal(binding)
        // Ambil nama pengguna dan tampilkan
        displayUserName()

//        setupGridMenu(view)
//        setUpNewsHorizontal(view)
        return binding.root

        binding.btnlogout.setOnClickListener {
            FirebaseAuth.getInstance().signOut()

            val intent = Intent(activity, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            activity?.finish()
        }

    }

    private fun setupAutoSlide(binding: FragmentHomeBinding) {
        val images = listOf(
            "https://images.pexels.com/photos/206959/pexels-photo-206959.jpeg?auto=compress&cs=tinysrgb&w=1260&h=750&dpr=1",
            "https://images.pexels.com/photos/347926/pexels-photo-347926.jpeg?auto=compress&cs=tinysrgb&w=1920&h=1080&dpr=1",
            "https://images.pexels.com/photos/209439/pexels-photo-209439.jpeg?auto=compress&cs=tinysrgb&w=1920&h=1080&dpr=1"
        )


//        val viewPager: ViewPager2 = view.findViewById(R.id.autoSlider)
//        val dotsIndikator : WormDotsIndicator = view.findViewById(R.id.dots_indicator)
//        viewPager.adapter = AutoSliderAdapter(images,viewPager)


    }

    private fun setupGridMenu(binding: FragmentHomeBinding) {
//        val cardMenu1 : CardView = view.findViewById(R.id.cardmenu1)
//        val cardMenu2 : CardView = view.findViewById(R.id.cardmenu2)
//        val cardMenu3 : CardView = view.findViewById(R.id.cardmenu3)
//        val cardMenu4 : CardView = view.findViewById(R.id.cardmenu4)
//        val cardMenu5 : CardView = view.findViewById(R.id.cardmenu5)
//        val cardMenu6 : CardView = view.findViewById(R.id.cardmenu6)

        binding.includeHomeMenuGrid.cardmenu1.setOnClickListener {
            val intent = Intent(context, webview_wiki_activity::class.java)
            startActivity(intent)
            Toast.makeText(context, "Redirect to Wikipedia", Toast.LENGTH_SHORT).show()
        }

        binding.CardViewAdd.setOnClickListener {
            // Menampilkan Toast sebagai pemberitahuan
            Toast.makeText(context, "Klasifikasi", Toast.LENGTH_SHORT).show()
            // Mendapatkan FragmentManager dan memulai transaksi fragment
            val fragmentTransaction = requireActivity().supportFragmentManager.beginTransaction()
            // Menggantikan fragment yang ada dengan KlasifikasiFragment
            fragmentTransaction.replace(R.id.fragment_container, FragmentKlasifikasi())
            // Tambahkan transaksi ke back stack jika ingin bisa kembali ke fragment sebelumnya
            fragmentTransaction.addToBackStack(null)

            // Commit transaksi
            fragmentTransaction.commit()
        }

        binding.includeHomeMenuGrid.cardmenu2.setOnClickListener {
            // Menampilkan Toast sebagai pemberitahuan
            Toast.makeText(context, "Klasifikasi", Toast.LENGTH_SHORT).show()
            // Mendapatkan FragmentManager dan memulai transaksi fragment
            val fragmentTransaction = requireActivity().supportFragmentManager.beginTransaction()
            // Menggantikan fragment yang ada dengan KlasifikasiFragment
            fragmentTransaction.replace(R.id.fragment_container, FragmentKlasifikasi())
            // Tambahkan transaksi ke back stack jika ingin bisa kembali ke fragment sebelumnya
            fragmentTransaction.addToBackStack(null)

            // Commit transaksi
            fragmentTransaction.commit()
        }
        binding.includeHomeMenuGrid.cardmenu3.setOnClickListener {
            val intent = Intent(context, FAQActivity::class.java)
            startActivity(intent)
            Toast.makeText(context, "FAQ Clicked", Toast.LENGTH_SHORT).show()
        }
//        cardMenu3.setOnClickListener{
//            Toast.makeText(context, "Card Menu 3 Clicked",Toast.LENGTH_SHORT).show()
//        }
//        cardMenu4.setOnClickListener{
//            Toast.makeText(context, "Card Menu 4 Clicked",Toast.LENGTH_SHORT).show()
//        }
//        cardMenu5.setOnClickListener{
//            Toast.makeText(context, "Card Menu 5 Clicked",Toast.LENGTH_SHORT).show()
//        }
//        cardMenu6.setOnClickListener{
//            Toast.makeText(context, "Card Menu 6 Clicked",Toast.LENGTH_SHORT).show()
//        }

    }
    private fun displayUserName() {
        // Inisialisasi FirebaseAuth
        auth = FirebaseAuth.getInstance()

        // Dapatkan email pengguna yang sedang login
        val currentUser = auth.currentUser
        val email = currentUser?.email ?: "No email available"

        // Tampilkan email di TextView
        binding.welcome.text = email
    }
    //menggunakn binding
    private fun apiNewsHorizontal(binding: FragmentHomeBinding) {
        val adapter = HomeNewsHorizontalAdapter(emptyList())

        // Kode untuk mendapatkan data User
        userViewModel.getUsers(requireContext())

// Kode untuk melakukan pengamatan (observe) perubahan pada variable "data",
// dimana "data" sudah didefinisikan sebagai LiveData pada ViewModel
        userViewModel.data.observe(viewLifecycleOwner) { resource ->
            when (resource) {
                is Resource.Loading -> {
                    Log.d("GET Data User", "Mohon Tunggu...")
                    binding.loadingNewsVertical.root.visibility = View.VISIBLE
                    binding.emptyNewsVertical.root.visibility = View.GONE
                    binding.errorNewsVertical.root.visibility = View.GONE
                    binding.newsHorizontalList.visibility = View.GONE

                }

                is Resource.Success -> {
                    Log.d("GET Data User", "Data berhasil didapatkan!")
                    binding.loadingNewsVertical.root.visibility = View.GONE
                    binding.emptyNewsVertical.root.visibility = View.GONE
                    binding.errorNewsVertical.root.visibility = View.GONE
                    binding.newsHorizontalList.visibility = View.VISIBLE

                    val items = resource.data!!.mapIndexed { index, data ->
                        HomeNewsHorizontalModel(
                            data.name,
                            "https://images.unsplash.com/photo-1628430382153-21f667aa2733?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
                        )
                    }
                    adapter.updateData(items)
                }

                is Resource.Empty -> {
                    Log.d("GET Data User", resource.message.toString())
                    binding.loadingNewsVertical.root.visibility = View.GONE
                    binding.emptyNewsVertical.root.visibility = View.VISIBLE
                    binding.errorNewsVertical.root.visibility = View.GONE
                    binding.newsHorizontalList.visibility = View.GONE
                }

                is Resource.Error -> {
                    Log.e("GET Data User", resource.message.toString())
                    binding.loadingNewsVertical.root.visibility = View.GONE
                    binding.emptyNewsVertical.root.visibility = View.GONE
                    binding.errorNewsVertical.root.visibility = View.VISIBLE
                    binding.newsHorizontalList.visibility = View.GONE
                    binding.errorNewsVertical.errorMessage.text = resource.message
                }
            }
        }
//        val adapter = HomeNewsHorizontalAdapter(emptyList())
////        val newsHorizontal : RecyclerView = view.findViewById(R.id.newsHorizontalList)
//        userViewModel.getUsers().observe(requireActivity()){resp ->
//            if (resp != null){
//                val items = resp.mapIndexed { index, data ->
//                    HomeNewsHorizontalModel(
//                        data.name,
//                        "https://images.unsplash.com/photo-1628430382153-21f667aa2733?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"
//                    )
//                }
//                adapter.updateData(items)
//            }else{
//
//            }


//        val items = listOf(
//            HomeNewsHorizontalModel("News A","https://images.unsplash.com/photo-1628430382153-21f667aa2733?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"),
//            HomeNewsHorizontalModel("News B","https://images.unsplash.com/photo-1724497302427-3942dbd14fb5?q=80&w=1935&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"),
//            HomeNewsHorizontalModel("News C","https://images.unsplash.com/photo-1597942767666-0b158588c87c?q=80&w=1935&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"),
//            HomeNewsHorizontalModel("News D","https://images.unsplash.com/photo-1671447095168-b1da6958de4f?q=80&w=1887&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"),
//            HomeNewsHorizontalModel("News E","https://images.unsplash.com/photo-1628430382153-21f667aa2733?q=80&w=2071&auto=format&fit=crop&ixlib=rb-4.0.3&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D"),
//
//            )
//            //menggunakn binding
        binding.newsHorizontalList.adapter = adapter
        binding.newsHorizontalList.layoutManager = LinearLayoutManager(this.context, LinearLayoutManager.HORIZONTAL, false)
    }
}


