package com.example.portraitlandscape

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Adapter
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Spinner
import android.widget.Toast
import com.google.android.material.navigation.NavigationBarView.OnItemSelectedListener

class MainActivity : AppCompatActivity(),AdapterView.OnItemSelectedListener {
    lateinit var adapter: ArrayAdapter<CharSequence>
    private var currentImage = 0
    private val images = intArrayOf(R.drawable.car1, R.drawable.car2, R.drawable.car3)
    private val KEY_PICTURE = "picture"
    private val PREFS_NAME = "MyPrefs"
    private val KEY_PICTURE_PREFS = "picture_prefs"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        currentImage = prefs.getInt(KEY_PICTURE_PREFS, 0)

        savedInstanceState?.let { currentImage = it.getInt(KEY_PICTURE) }

        val iv = findViewById<ImageView>(R.id.picture)
        iv.setImageResource(images[currentImage])

        //adapter = ArrayAdapter()
        adapter = ArrayAdapter.createFromResource(this, R.array.pictures, R.layout.item)
        val spinner = findViewById<Spinner>(R.id.pictures_list)
        spinner.adapter = adapter
        spinner.onItemSelectedListener = this
        spinner.setSelection(currentImage)
    }
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_PICTURE, currentImage)
    }

    override fun onStop() {
        super.onStop()
        val editor = getSharedPreferences(PREFS_NAME, MODE_PRIVATE).edit()
        editor.putInt(KEY_PICTURE_PREFS, currentImage)
        editor.apply()
    }

    fun onChangePictureClick(v: View) {
        val iv = findViewById<ImageView>(R.id.picture)
        currentImage++
        if (currentImage >= images.size) {
            currentImage = 0
        }
        iv.setImageResource(images[currentImage])
        findViewById<Spinner>(R.id.pictures_list).setSelection(currentImage)
    }

    override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
        Toast.makeText(this, "выбран элемент $position", Toast.LENGTH_SHORT ).show()
        val iv = findViewById<ImageView>(R.id.picture)
        currentImage = position
        iv.setImageResource(images[currentImage])
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {
        Toast.makeText(this, "не выбран элемент", Toast.LENGTH_SHORT ).show()
    }
}
