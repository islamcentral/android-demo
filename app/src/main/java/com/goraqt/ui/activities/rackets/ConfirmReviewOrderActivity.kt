package com.goraqt.ui.activities.rackets

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityConfirmOrder2Binding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.EquipmentActivity
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.KioskMachineActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils

class ConfirmReviewOrderActivity : BaseActivity(), OnItemClickListener<BaseModel> {

    lateinit var binding: ActivityConfirmOrder2Binding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null
    var isPaddleFlow= false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_confirm_order2
        )

        init()

    }

    private fun init() {
        if(intent.hasExtra(Constants.INTENT_KEY_DATA_TWO)){
            isPaddleFlow = intent.getBooleanExtra(Constants.INTENT_KEY_DATA_TWO,false)
        }
        listing = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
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
        data.isSelect = true
        data.name = "Confirm"
        listing.add(data)

        val data1 = EquipmentModel()
        data1.isSelect = false
        data1.name = "Modify Order"
        listing.add(data1)

        val data2 = EquipmentModel()
        data2.isSelect = false
        data2.name = "Continue shopping"
        listing.add(data2)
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

            R.id.txtHelp -> {
                val intent = Intent(this, FAQActivity::class.java)
                switchActivity(intent)

            }
        }
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
            R.id.containerMain -> {
                val obj = `object` as EquipmentModel
                for (item in listing) {
                    item.isSelect = item.name.equals(obj.name)
                }
                adapter.notifyDataSetChanged()
                when (obj.name) {
                    "Confirm" -> {
                        val intent = Intent(this,  KioskMachineActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,operations[1])
                        intent.putExtra(Constants.INTENT_KEY_DATA_TWO,isPaddleFlow)
                        switchActivity(intent)
                    }

                    "Modify" -> {
                      /*  val intent = Intent(this,  SdkdemoActivity::class.java)
                        intent.putExtra(Constants.INTENT_KEY_DATA,operations[1])
                        switchActivity(intent)*/
                    }

                    "Continue shopping" -> {
                        val intent = Intent(this, EquipmentActivity::class.java)
                        switchActivity(intent)
                        finish()
                    }
                }
            }

        }
    }
}