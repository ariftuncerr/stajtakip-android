package com.stajtakip.view.home

import android.content.Context
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.content.res.AppCompatResources
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.stajtakip.R
import com.stajtakip.databinding.ActivityHomeBinding
class HomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHomeBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //bottom navigation
        binding.bottomNav.setOnItemSelectedListener{ item ->
            binding.circleImageView.setImageResource(R.drawable.circle)
            when(item.itemId){
                R.id.action_home ->{
                    replaceFragment(HomeFragment())
                    binding.bottomNav.menu.findItem(R.id.action_home).isChecked = true

                }
                R.id.action_tasks -> {
                replaceFragment(TasksFragment())
                binding.bottomNav.menu.findItem(R.id.action_tasks).isChecked = true

                }
                R.id.action_settings -> {
                    replaceFragment(SettingsFragment())
                    binding.bottomNav.menu.findItem(R.id.action_settings).isChecked = true
                }
                R.id.action_my_applications -> {
                    replaceFragment(MyApplicationsFragment())
                    binding.bottomNav.menu.findItem(R.id.action_my_applications).isChecked = true
                }
                else -> {
                    replaceFragment(HomeFragment())
                    binding.bottomNav.menu.findItem(R.id.action_home).isChecked = true
                }
            }
            true
        }

        //add application button navigation
        binding.BtnAdd.setOnClickListener {
            binding.circleImageView.setImageResource(R.drawable.circle_active)
            replaceFragment(AddAplicationFragment())
            binding.bottomNav.menu.findItem(R.id.action_home).isChecked = false
            binding.bottomNav.menu.findItem(R.id.action_tasks).isChecked = false
            binding.bottomNav.menu.findItem(R.id.action_my_applications).isChecked = false
            binding.bottomNav.menu.findItem(R.id.action_settings).isChecked = false
        }


    }
    private fun replaceFragment(fragment: Fragment) {

        val fragmentManager = supportFragmentManager
        val fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.replace(R.id.navHost, fragment)
        fragmentTransaction.commit()
    }
}