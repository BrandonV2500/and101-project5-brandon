package com.brandon.characterexplorer

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.codepath.asynchttpclient.AsyncHttpClient
import com.codepath.asynchttpclient.callback.JsonHttpResponseHandler
import com.squareup.picasso.Picasso
import okhttp3.Headers
import org.json.JSONException

class MainActivity : AppCompatActivity() {

    private lateinit var ivCharacter: ImageView
    private lateinit var tvName: TextView
    private lateinit var tvSpecies: TextView
    private lateinit var tvStatus: TextView
    private lateinit var btnNext: Button

    private var currentId = 1
    private val client = AsyncHttpClient()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ivCharacter = findViewById(R.id.ivCharacter)
        tvName = findViewById(R.id.tvName)
        tvSpecies = findViewById(R.id.tvSpecies)
        tvStatus = findViewById(R.id.tvStatus)
        btnNext = findViewById(R.id.btnNext)

        fetchCharacter(currentId)

        btnNext.setOnClickListener {
            currentId = if (currentId < 20) currentId + 1 else 1
            fetchCharacter(currentId)
        }
    }

    private fun fetchCharacter(id: Int) {
        tvName.text = getString(R.string.loading_name)
        tvSpecies.text = getString(R.string.loading_species)
        tvStatus.text = getString(R.string.loading_status)

        val url = "https://rickandmortyapi.com/api/character/$id"
        client.get(url, object : JsonHttpResponseHandler() {
            override fun onSuccess(statusCode: Int, headers: Headers, json: JSON) {
                try {
                    val jsonObject = json.jsonObject
                    val name = jsonObject.optString("name", "Unknown")
                    val species = jsonObject.optString("species", "Unknown")
                    val status = jsonObject.optString("status", "Unknown")
                    val imageUrl = jsonObject.optString("image", "")

                    tvName.text = getString(R.string.name_format, name)
                    tvSpecies.text = getString(R.string.species_format, species)
                    tvStatus.text = getString(R.string.status_format, status)

                    if (imageUrl.isNotEmpty()) {
                        Picasso.get()
                            .load(imageUrl)
                            .placeholder(android.R.drawable.ic_menu_gallery)
                            .error(android.R.drawable.ic_menu_report_image)
                            .into(ivCharacter)
                    } else {
                        ivCharacter.setImageResource(android.R.drawable.ic_menu_gallery)
                    }
                } catch (e: JSONException) {
                    Log.e("MainActivity", "JSON parsing error", e)
                    Toast.makeText(this@MainActivity, "Error parsing character data", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(
                statusCode: Int,
                headers: Headers,
                response: String,
                throwable: Throwable?
            ) {
                Log.e("MainActivity", "API request failed with status code $statusCode", throwable)
                Toast.makeText(this@MainActivity, "Failed to load character (Error $statusCode)", Toast.LENGTH_SHORT).show()
                tvName.text = getString(R.string.failed_load_name)
                tvSpecies.text = getString(R.string.loading_species)
                tvStatus.text = getString(R.string.loading_status)
                ivCharacter.setImageResource(android.R.drawable.ic_menu_report_image)
            }
        })
    }
}
