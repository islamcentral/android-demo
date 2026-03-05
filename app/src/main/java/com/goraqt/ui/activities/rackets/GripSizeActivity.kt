package com.goraqt.ui.activities.rackets

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityGripSizeBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.utils.DateTimeUtils


class GripSizeActivity : BaseActivity() , OnItemClickListener<BaseModel> {

    lateinit var binding: ActivityGripSizeBinding
    lateinit var leftHandlisting: ArrayList<EquipmentModel>
    lateinit var rightHandlisting: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    private var isLeftHanded = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_grip_size
        )

        init()
    }

    private fun init() {
        leftHandlisting = arrayListOf()
        rightHandlisting = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
        updateUI()
        tabSwitch()
        setUpRecyclerView()
        setUpRecyclerView1()
        setDummyList()
        setDummyList1()
        setupClickListener()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun setDummyList() {
        leftHandlisting.clear()
        val data = EquipmentModel()
        data.icon = ContextCompat.getDrawable(this,R.drawable.right_hand_image_grey)
        leftHandlisting.add(data)

        val data1 = EquipmentModel()
        data1.icon = ContextCompat.getDrawable(this,R.drawable.right_hand_image)
        leftHandlisting.add(data1)

        val data2 = EquipmentModel()
        data2.icon = ContextCompat.getDrawable(this,R.drawable.right_hand_image)
        leftHandlisting.add(data2)

        val data3 = EquipmentModel()
        data3.icon = ContextCompat.getDrawable(this,R.drawable.right_hand_image)
        leftHandlisting.add(data3)
        adapter.notifyDataSetChanged()
    }


    private fun setDummyList1() {
        rightHandlisting.clear()
        val data = EquipmentModel()
        data.icon = ContextCompat.getDrawable(this,R.drawable.right_hand_image_grey)
        rightHandlisting.add(data)

        val data1 = EquipmentModel()
        data1.icon = ContextCompat.getDrawable(this,R.drawable.right_hand_image)
        rightHandlisting.add(data1)

        val data2 = EquipmentModel()
        data2.icon = ContextCompat.getDrawable(this,R.drawable.right_hand_image)
        rightHandlisting.add(data2)

        val data3 = EquipmentModel()
        data3.icon = ContextCompat.getDrawable(this,R.drawable.right_hand_image)
        rightHandlisting.add(data3)

        adapter.notifyDataSetChanged()
    }
    private fun setUpRecyclerView() {

        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewLeftHand.layoutManager = layoutManager
        adapter = RecyclerViewAdapter(leftHandlisting, this, R.layout.item_hand_grip)
        binding.recyclerViewLeftHand.adapter = adapter
    }

    private fun setUpRecyclerView1() {

        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewRightHand.layoutManager = layoutManager
        adapter = RecyclerViewAdapter(rightHandlisting, this, R.layout.item_hand_grip)
        binding.recyclerViewRightHand.adapter = adapter
    }


    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.txtHelp.setOnClickListener(this)
    }
    private fun tabSwitch() {
        binding.tabLeft.setOnClickListener {
            if (!isLeftHanded) {
                isLeftHanded = true
                updateUI()
            }
        }

        binding.tabRight.setOnClickListener {
            if (isLeftHanded) {
                isLeftHanded = false
                updateUI()
            }
        }

    }

    private fun updateUI() {
        if (isLeftHanded) {
            binding.recyclerViewLeftHand.visibility = View.VISIBLE
            binding.recyclerViewRightHand.visibility = View.GONE
            binding.slider.animate().translationX(0f).setDuration(200).start()
            binding.tabLeft.setTextColor(resources.getColor(android.R.color.white))
            binding.tabRight.setTextColor(resources.getColor(android.R.color.white))
        } else {
            binding.recyclerViewRightHand.visibility = View.VISIBLE
            binding.recyclerViewLeftHand.visibility = View.GONE
            val moveDistance =  binding.tabRight.width.toFloat()
            binding.slider.animate().translationX(moveDistance).setDuration(200).start()
            binding.tabLeft.setTextColor(resources.getColor(android.R.color.white))
            binding.tabRight.setTextColor(resources.getColor(android.R.color.white))
        }
        binding.toolBar.ivCart.visibility =View.VISIBLE
        binding.toolBar.ivCart.setOnClickListener(this)
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                finish()
            }
            R.id.icHome -> {
                val intent = Intent(this,  MainActivity::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                switchActivity(intent)
            }

            R.id.txtHelp -> {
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
               finish()
            }
        }
    }
}