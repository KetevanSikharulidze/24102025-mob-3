package com.example.a24102025_mob_3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.a24102025_mob_3.fragments1.MainFragment

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

    }

    private fun startWithMainFragment(){
        supportFragmentManager
            .beginTransaction()
            .replace(
                R.id.main, MainFragment()
            ).commit()
    }
}