package com.gstech.AuraBeats

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.gstech.AuraBeats.databinding.ActivityAboutBinding

class AboutActivity : AppCompatActivity() {

    lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setTheme(MainActivity.currentThemeNav[MainActivity.themeIndex])
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        supportActionBar?.title = "About"
        binding.aboutText.text = aboutText()
    }
    private fun aboutText(): String{
        return "Developed By: Shanti Path Studio" +
                "\n\nIf you want to provide feedback, I will love to hear that."
    }
}