package com.example.androidhistoryechoes

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.androidhistoryechoes.databinding.ActivityMainBinding
import com.example.androidhistoryechoes.view.activity.HistoryEchoesDetailActivity
import com.example.androidhistoryechoes.view.adapter.HistoryEchoesAdapter
import com.example.androidhistoryechoes.viewmodel.MainViewModel
import com.google.android.material.datepicker.MaterialDatePicker
import java.text.SimpleDateFormat
import java.util.Locale
import java.util.Date

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val mainViewModel: MainViewModel by viewModels()
    private val adapter = HistoryEchoesAdapter()
    private var selectedDatetTime = System.currentTimeMillis()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        val simpleDateFormat = SimpleDateFormat("MM月dd日",Locale.getDefault())
        val currentDate = simpleDateFormat.format(Date())
        binding.tvDate.text = currentDate
        binding.rvHistoryEchoes.adapter = adapter
        adapter.setOnItemHistoryEchoesClickListener { view, model ->
           // Toast.makeText(this, model.title, Toast.LENGTH_SHORT).show()
            HistoryEchoesDetailActivity.start(this,model.id)
        }
        mainViewModel.getHistoryEchoesList(binding.tvDate.text.toString())
        mainViewModel.historyEchoesListLiveData.observe(this){
            Log.i("TAG","it: ${it}")
            adapter.mData = it
        }
        binding.tvDate.setOnClickListener{
            showDatePickerDialog()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


    }
    private fun showDatePickerDialog(){
        val picker = MaterialDatePicker.Builder.datePicker()
            .setTitleText("选择日期")
            .setSelection(selectedDatetTime)
            .build()
        picker.addOnPositiveButtonClickListener {
            val simpleDateFormat = SimpleDateFormat("MM月dd日",Locale.getDefault())
            val selectDate = simpleDateFormat.format(Date(it))
            mainViewModel.getHistoryEchoesList(selectDate)
            selectedDatetTime = it
            binding.tvDate.text =selectDate
        }
        picker.show(supportFragmentManager,"DATE_PICKER")
    }
}