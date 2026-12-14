package com.example.loginapp

import android.os.Bundle
import android.util.Log
import android.view.MenuItem
import android.view.View
import android.widget.Adapter
import android.widget.AdapterView
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.loginapp.databinding.ActivitySecondBinding
import com.example.loginapp.model.UserAPP
import com.google.android.material.navigation.NavigationBarView

class SecondActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySecondBinding
    private lateinit var userAPP: UserAPP
    private lateinit var adapterUser: ArrayAdapter<UserAPP>
    private lateinit var listUser: ArrayList<UserAPP>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        var count = 0
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)
        userAPP = intent.getSerializableExtra("userAPP") as UserAPP
        binding.textUser.text = "${resources.getString(R.string.txt_welcome)}, ${userAPP.mail}"
        personSpinner()
        binding.btnAddUser.setOnClickListener {
            adapterUser.add(UserAPP("User${count}", "${count}"))
            adapterUser.notifyDataSetChanged()
            count++
        }
        binding.btnGetUser.setOnClickListener {
            val user: UserAPP = adapterUser.getItem(binding.spinnerUser.selectedItemPosition)!!
            binding.textLogin.text = "${resources.getString(R.string.txt_password)}: ${user.pass}"
        }

        // binding.spinnerUser.onItemSelectedListener = this

        binding.spinnerUser.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                binding.textName.text = adapterUser.getItem(position)?.name ?: "Sin nombre"
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {
            }
        }
    }

    fun personSpinner() {
        listUser = arrayListOf(
                UserAPP("petro@gmail.com", "1222", 29, "Petro"),
                UserAPP("marta@gmail.com", "1444"),
                UserAPP("roman@hotmail.com", "1434"),
                UserAPP("adrian@live.com", "12300")
                )
        adapterUser = ArrayAdapter<UserAPP> (
            this,
            android.R.layout.simple_spinner_item,
            listUser
        )

        adapterUser.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item)
        binding.spinnerUser.adapter = adapterUser
    }

    /*
    override fun onItemSelected(
        parent: AdapterView<*>?,
        view: View?,
        position: Int,
        id: Long
    ) {
        // Log.v("log_onitem", "realizado")
        binding.textName.text = adapterUser.getItem(position)?.name ?: "null"
    }

    override fun onNothingSelected(parent: AdapterView<*>?) {
    }
    */
}