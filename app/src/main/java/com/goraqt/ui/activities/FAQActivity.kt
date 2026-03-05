package com.goraqt.ui.activities

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.EquipmentAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityFaqactivityBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.utils.DateTimeUtils

class FAQActivity : BaseActivity(), OnItemClickListener<BaseModel> {

    lateinit var binding: ActivityFaqactivityBinding
    lateinit var listing: ArrayList<EquipmentModel>
//    lateinit var adapter: RecyclerViewAdapter<BaseModel>
//    var linearLayoutManager: LinearLayoutManager? = null
    private lateinit var adapter: EquipmentAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_faqactivity
        )
        init()
    }

    private fun init(){
        listing = arrayListOf()
        setDummyList()
        setUpRecyclerView()
        setupClickListener()
        searchListener()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun searchListener() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                adapter.filter(s.toString())
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })
    }

    private fun setDummyList() {
        listing.clear()
        val data = EquipmentModel()
        data.isSelect = false
        data.name = "How do I purchase the racquet I demo’d?"
//        data.icon = ContextCompat.getDrawable(this,R.drawable.icon_racket_list)
        listing.add(data)

        val data1 = EquipmentModel()
        data1.isSelect = false
        data1.name = "My racquet or balls did not dispense?"
//        data1.icon = ContextCompat.getDrawable(this,R.drawable.icon_ball_list)
        listing.add(data1)

        val data2 = EquipmentModel()
        data2.isSelect = false
        data2.name = "My racquet is damaged?"
//        data2.icon = ContextCompat.getDrawable(this,R.drawable.icon_bag_list)
        listing.add(data2)

        val data3 = EquipmentModel()
        data3.isSelect = false
        data3.name = "How do I return my racket or padel?"
//        data3.icon = ContextCompat.getDrawable(this,R.drawable.icon_locker_list)
        listing.add(data3)

//        adapter.notifyDataSetChanged()
    }

    private fun setUpRecyclerView() {
//        linearLayoutManager = LinearLayoutManager(binding.root.context)
//        binding.recyclerView.layoutManager = linearLayoutManager
//        adapter = RecyclerViewAdapter(listing, this, R.layout.item_questions)
//        binding.recyclerView.adapter = adapter
        adapter = EquipmentAdapter(listing)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.txtHelp.setOnClickListener(this)
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                onBackPressed()

            }
            R.id.icHome -> {
                val intent = Intent(this,  MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                switchActivity(intent)
                finish()
            }

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)

            }
        }
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
           /* R.id.containerMain -> {
                val obj = `object` as EquipmentModel
                for(item in listing){
                    item.isSelect = item.name.equals(obj.name)
                }
                adapter.notifyDataSetChanged()
                when(obj.name) {
                    "How do I purchase the racquet I demo’d?" -> {
                        val intent = Intent(this,  SportsTypeActivity::class.java)
                        switchActivity(intent)

                    }
                    "Balls" -> {
                        val intent = Intent(this,  SportsTypeBallActivity::class.java)
                        switchActivity(intent)


                    }
                }
            }*/

        }
    }
}