package com.goraqt.ui.activities.checkout

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityConfirmOrderBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.KioskMachineActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.ui.activities.SelectLanguageActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils


class ConfirmOrderActivity : BaseActivity(), OnItemClickListener<BaseModel> {

    lateinit var binding: ActivityConfirmOrderBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null
    var type: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_confirm_order
        )
        init()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun init() {
        if (intent.hasExtra(Constants.INTENT_KEY_DATA)) {
            type = intent.getStringExtra(Constants.INTENT_KEY_DATA)!!
        }
        listing = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
        setUpRecyclerView()
        if(type.equals(Constants.CHECKOUT)){
            setDummyList1()
        }else{
            setDummyList()
        }
        setupClickListener()
    }

    private fun setDummyList() {
        listing.clear()
        val data = EquipmentModel()
        data.name = "Confirm"
        listing.add(data)

        val data1 = EquipmentModel()
        data1.name = "Modify reservation"
        listing.add(data1)

        val data2 = EquipmentModel()
        data2.name = "Add to order"
        listing.add(data2)

        adapter.notifyDataSetChanged()
    }

    private fun setDummyList1() {
        listing.clear()
        val data = EquipmentModel()
        data.name = "Return equipment"
        listing.add(data)

        val data1 = EquipmentModel()
        data1.name = "Extend playtime"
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
        }
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
            R.id.containerMain -> {
                val obj = `object` as EquipmentModel

                when (obj.name) {
                    "Confirm" -> {
                        val intent = Intent(this,  KioskMachineActivity::class.java)
                        if(type.equals(Constants.RETURN)){
                            intent.putExtra(Constants.INTENT_KEY_DATA,operations[2])
                        }else{
                            intent.putExtra(Constants.INTENT_KEY_DATA,operations[3])
                        }
                        switchActivity(intent)

                    }
                    "Modify reservation" -> {
                        val intent = Intent(this,  KioskMachineActivity::class.java)
                        if(type.equals(Constants.RETURN)){
                            intent.putExtra(Constants.INTENT_KEY_DATA,operations[2])
                        }else{
                            intent.putExtra(Constants.INTENT_KEY_DATA,operations[3])
                        }
                        switchActivity(intent)

                    }
                    "Add to order" -> {
                        val intent = Intent(this,  KioskMachineActivity::class.java)
                        if(type.equals(Constants.RETURN)){
                            intent.putExtra(Constants.INTENT_KEY_DATA,operations[2])
                        }else{
                            intent.putExtra(Constants.INTENT_KEY_DATA,operations[3])
                        }
                        switchActivity(intent)

                    }
                    "Return equipment"-> {
                        val intent = Intent(this, ReturnOrderActivity::class.java)
                        switchActivity(intent)
                    }
                    "Extent playtime"-> {
                        val intent = Intent(this, ExtendTimeActivity::class.java)
                        switchActivity(intent)
                    }
                }
            }

        }
    }
}