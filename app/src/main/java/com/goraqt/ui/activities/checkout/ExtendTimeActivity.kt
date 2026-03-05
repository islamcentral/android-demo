package com.goraqt.ui.activities.checkout

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityExtendTimeBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity
import com.goraqt.utils.DateTimeUtils


class ExtendTimeActivity : BaseActivity(), OnItemClickListener<BaseModel> {

    lateinit var binding: ActivityExtendTimeBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null
    var hour = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_extend_time
        )
        init()
    }

    private fun init() {
        listing = arrayListOf()
        setUpRecyclerView()
        setDummyList()
        setupClickListener()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun setDummyList() {

        listing.clear()
        val data = EquipmentModel()
        data.name = "Add to order"
        listing.add(data)

        val data1 = EquipmentModel()
        data1.name = "Confirm"
        listing.add(data1)

        adapter.notifyDataSetChanged()
    }


    private fun setUpRecyclerView() {
        linearLayoutManager = LinearLayoutManager(binding.root.context)
        binding.recyclerView.layoutManager = linearLayoutManager
        adapter = RecyclerViewAdapter(
            listing,
            this, R.layout.item_selection
        )
        binding.recyclerView.adapter = adapter
    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.txtHelp.setOnClickListener(this)
        binding.bottomBar.mbLanguage.setOnClickListener(this)
        binding.bottomBar.mbFAQs.setOnClickListener(this)
        binding.btnMinus.setOnClickListener {
            if (hour > 0) {
                hour--
                binding.tvHour.text = "$hour hour"
            }
        }

        binding.btnPlus.setOnClickListener {
            hour++
            binding.tvHour.text = "$hour hour"
        }

        binding.btnMinus1.setOnClickListener {
            if (hour > 0) {
                hour--
                binding.tvHour1.text = "$hour days"
            }
        }

        binding.btnPlus1.setOnClickListener {
            hour++
            binding.tvHour1.text = "$hour days"
        }

    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                onBackPressed()

            }
            R.id.icHome -> {
                val intent = Intent(this, MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                switchActivity(intent)
            }

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)

            }
            R.id.mbLanguage -> {
                val intent = Intent(this, SelectLanguageActivity::class.java)
                switchActivity(intent)
            }
            R.id.mbFAQs -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)
            }
            R.id.ivCart -> {
                val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
                startActivity(intent)
            }
        }
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
            R.id.containerMain -> {
                val obj = `object` as EquipmentModel
                when (obj.name) {
                    "Add to order" -> {
                        val intent = Intent(this, SomethingElseActivity::class.java)
                        switchActivity(intent)
                    }
                    "Confirm" -> {
                        val intent = Intent(this, SomethingElseActivity::class.java)
                        switchActivity(intent)
                    }
                }
            }

        }
    }



}