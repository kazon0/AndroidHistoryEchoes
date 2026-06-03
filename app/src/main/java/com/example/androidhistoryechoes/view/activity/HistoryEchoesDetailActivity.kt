package com.example.androidhistoryechoes.view.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.drake.net.Get
import com.drake.net.utils.scope
import com.drake.net.utils.scopeNetLife
import com.example.androidhistoryechoes.R
import com.example.androidhistoryechoes.databinding.ActivityHistoryEchoesDetailBinding
import com.example.androidhistoryechoes.model.HistoryEchoesDetailModel
import com.example.androidhistoryechoes.network.Api

class HistoryEchoesDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityHistoryEchoesDetailBinding
    private lateinit var id: String
    companion object{
        fun start(context: Context, id: String){
            val intent = Intent(context, HistoryEchoesDetailActivity::class.java)
            intent.putExtra("id",id)
            context.startActivity(intent)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityHistoryEchoesDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        id = intent.getStringExtra("id")!!
        scopeNetLife {
            val model =  Get<HistoryEchoesDetailModel>(Api.HISTORY_DETAIL){
                param("id",id)
            }.await()
            binding.tvYear.text = model.data.year.toString()
            binding.tvDate.text = "${model.data.month}月${model.data.day}日"
            binding.tvTitle.text = model.data.title
            binding.tvContent.text = model.data.content
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}