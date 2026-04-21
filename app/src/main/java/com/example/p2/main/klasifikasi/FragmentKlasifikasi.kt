package com.example.p2.main.klasifikasi

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.android.volley.Response
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.example.p2.R
import com.example.p2.SecondActivity
import com.example.p2.databinding.FragmentHomeBinding
import com.example.p2.databinding.FragmentKlasifikasiBinding
import com.example.p2.main.BottomSheetFragment
import org.json.JSONException
import org.json.JSONObject
import java.lang.reflect.Method
import java.nio.charset.Charset

class FragmentKlasifikasi: Fragment() {
    private val url = "http://10.0.2.2:5000/predict"


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        val rootView = inflater.inflate(R.layout.fragment_klasifikasi, container, false)

        // Inisialisasi komponen UI

        val size: EditText = rootView.findViewById(R.id.input2)
        val weight: EditText = rootView.findViewById(R.id.input3)
        val sweetness: EditText = rootView.findViewById(R.id.input4)
        val crunchiness: EditText = rootView.findViewById(R.id.input5)
        val juiciness: EditText = rootView.findViewById(R.id.input6)
        val ripeness: EditText = rootView.findViewById(R.id.input7)
        val acidity: EditText = rootView.findViewById(R.id.input8)
        val hasil: TextView = rootView.findViewById(R.id.hasil)


        val btnCek: Button = rootView.findViewById(R.id.btnCek)

        // Set listener untuk tombol 'Next'
        btnCek.setOnClickListener {
            val jsonObject = JSONObject()
            jsonObject.put("Size", size.text.toString())
            jsonObject.put("Weight", weight.text.toString())
            jsonObject.put("Sweetness", sweetness.text.toString())
            jsonObject.put("Crunchiness", crunchiness.text.toString())
            jsonObject.put("Juiciness", juiciness.text.toString())
            jsonObject.put("Ripeness", ripeness.text.toString())
            jsonObject.put("Acidity", acidity.text.toString())

            val requestBody = jsonObject.toString()

            val jsonObjectRequest = object : JsonObjectRequest(
                Method.POST, url, jsonObject,
                Response.Listener { response ->
                    try {
                        val data = response.getString("Quality")
                        hasil.text = if (data == "1") {
                            "Kualitas Apel anda : Buruk"
                        }else {
                            "Kualitas Apel anda : Bagus"
                        }
                    } catch (e: JSONException) {
                        e.printStackTrace()
                    }

//                    // Tampilkan BottomSheet
//                    val bottomSheetFragment = BottomSheetFragment()
//                    bottomSheetFragment.show(
//                        requireActivity().supportFragmentManager,
//                        bottomSheetFragment.tag
//                    )
                },
                Response.ErrorListener { error ->
                    Toast.makeText(requireContext(), "Error: ${error.message}", Toast.LENGTH_SHORT).show()
                }) {
                override fun getBodyContentType(): String {
                    return "application/json"
                }
                override fun getBody(): ByteArray {
                    return requestBody.toByteArray(Charset.defaultCharset())
                }
            }
            val queue = Volley.newRequestQueue(requireContext())
            queue.add(jsonObjectRequest)
        }

        // Set listener untuk tombol 'Logout'
        return rootView
    }
}
