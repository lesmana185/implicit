package com.example.implicit

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import org.w3c.dom.Text
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val websiteEditText: EditText = findViewById(R.id.website_edit_text)
        val openWebsiteButton: Button = findViewById(R.id.website_button)
        openWebsiteButton.setOnClickListener {
            val websiteurl = websiteEditText.text.toString()
            openWebsite(websiteurl)
        }

        val locationEditText: EditText = findViewById(R.id.location_edit_text)
        val locationButton: Button = findViewById(R.id.location_button)
        locationButton.setOnClickListener {
            val locationName = locationEditText.text.toString()
            openLocation(locationName)
        }

        val shareEditText: EditText = findViewById(R.id.share_edit_text)
        val shareButton: Button = findViewById(R.id.share_button)
        shareButton.setOnClickListener {
            val text = shareEditText.text.toString()
            ShareText(text)
            Log.v("cek string", text)
            Toast.makeText(applicationContext, text, Toast.LENGTH_SHORT).show()
            ShareText(text)
        }

        val impicitEdit: EditText = findViewById(R.id.implicit_edit_text)
        val impicitButton: Button = findViewById(R.id.implicit_button)
        impicitButton.setOnClickListener {
            val sendText = impicitEdit.text.toString()
            sendData(sendText)
        }







    }

   private fun ShareText(text: String) {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plan"
            intent.putExtra(Intent.EXTRA_TEXT, text)
            startActivity(Intent.createChooser(intent, "Share Text"))
    }
   private fun openLocation(location: String) {
        val uri = Uri.parse("geo:0,0?q=$location")
        val intent =Intent(Intent.ACTION_VIEW, uri)
        intent.setPackage("com.google.android.apps.maps")
        startActivity(intent)
    }
   private fun openWebsite(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)

    }

    fun sendData(text: String) {
//        Buat objek Intent untuk memulai SecondActivity
        val intent = Intent(this, SecondActivity::class.java)
//        Masukan data teks ke dalam intent menggunakan putExtra()
        intent.putExtra("INI DIKIRIM", text)
//        Mulai SecondActivity dengan intent yang telah dibuat
        startActivity(intent)
    }
}