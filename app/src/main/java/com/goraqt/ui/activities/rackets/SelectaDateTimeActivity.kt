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
import com.goraqt.databinding.ActivitySelectaDateTimeBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.FAQActivity
import com.goraqt.ui.activities.MainActivity
import com.goraqt.utils.Constants
import com.goraqt.utils.DateTimeUtils

class SelectaDateTimeActivity : BaseActivity(), OnItemClickListener<BaseModel> {

    lateinit var binding: ActivitySelectaDateTimeBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var listingColor: ArrayList<EquipmentModel>
    lateinit var listingSize: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    lateinit var colorAdpter: RecyclerViewAdapter<BaseModel>
    var name = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_selecta_date_time
        )
 
        init()
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }


    private fun getIntentt() {
        if (intent.hasExtra(Constants.INTENT_KEY_DATA)) {
            name = intent.getStringExtra(Constants.INTENT_KEY_DATA)!!
            when (name) {
                "red" -> {
                    val drawable = ContextCompat.getDrawable(this, R.drawable.dummy_racket_straight)
                    val drawable1 = ContextCompat.getDrawable(this, R.drawable.circle_color)
                    binding.ivRacket.setImageDrawable(drawable)
                    binding.colorView.setImageDrawable(drawable1)
                    binding.racketTitle.text = "CX 200"
                    binding.tvDescription.text = "Take control of your game with the precision of the CX 200. Packing extra power and spin, this racket is fast and maneuverable. Ideal for advanced and intermediate players."
                }

                "mixed" -> {
                    val drawable =
                        ContextCompat.getDrawable(this, R.drawable.dummy_racket_staright1)
                    val drawable1 = ContextCompat.getDrawable(this, R.drawable.circle_green)
                    binding.colorView.setImageDrawable(drawable1)
                    binding.ivRacket.setImageDrawable(drawable)
                    binding.racketTitle.text = "SX 300"
                    binding.tvDescription.text = "Improved update of the previous version based on new technologies which improve the comfort and spin levels. Perfect for players who hit the ball with a normal to long swing and who are looking for a balanced combination of Power and Spin."
                }

                "blue" -> {
                    val drawable =
                        ContextCompat.getDrawable(this, R.drawable.dummy_racket_staright2)
                    val drawable1 = ContextCompat.getDrawable(this, R.drawable.circle_blue)
                    binding.colorView.setImageDrawable(drawable1)
                    binding.ivRacket.setImageDrawable(drawable)
                    binding.racketTitle.text = "FX 500"
                    binding.tvDescription.text = "Take on all-corners with the maneuverable and powerful FX 500, the ultimate all-round racket. If you play an attacking game, you’ve now got great spin to back you up and some forgiveness on those off-center strikes."
                }

                "grey" -> {
                    val drawable = ContextCompat.getDrawable(this, R.drawable.dummy_straight_grey)
                    val drawable1 = ContextCompat.getDrawable(this, R.drawable.circle_grey)
                    binding.colorView.setImageDrawable(drawable1)
                    binding.ivRacket.setImageDrawable(drawable)
                    binding.racketTitle.text = "SX 300"
                    binding.tvDescription.text = "The LX 800 features a larger head size for increased shot power and the bigger sweet spot makes your shots more comfortable and are more forgiving. So, you can play with an effortless focus on your shot quality. Suitable for players with a shorter swing style who want the racket to do the work."
                }
            }
        }
    }
    private fun init() {
        getIntentt()
        binding.mbReserve.setOnClickListener(this)
        listing = arrayListOf()
        listingColor = arrayListOf()
        listingSize = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
        setDummyListColor()
        setDummyListSize()
        setUpColorsRecyclerView()
        setUpSizeRecyclerView()
        setupClickListener()
    }

    private fun setDummyListSize() {
        listingSize.clear()
        val data = EquipmentModel()
        data.icon = ContextCompat.getDrawable(this, R.drawable.four_one_eight)
        listingSize.add(data)

        val data1 = EquipmentModel()
        data1.icon = ContextCompat.getDrawable(this, R.drawable.four_one_four)
        listingSize.add(data1)

        val data2 = EquipmentModel()
        data2.icon = ContextCompat.getDrawable(this, R.drawable.four_three_eight)
        listingSize.add(data2)

    }
    private fun setUpSizeRecyclerView() {
        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewSize.layoutManager = layoutManager
        adapter = RecyclerViewAdapter(listingSize, this, R.layout.item_sizes)
        binding.recyclerViewSize.adapter = adapter

    }

    private fun setDummyListColor() {
        listingColor.clear()
        val data = EquipmentModel()
        data.icon = ContextCompat.getDrawable(this,R.drawable.circle_color)
        listingColor.add(data)

        val data1 = EquipmentModel()
        data1.icon = ContextCompat.getDrawable(this,R.drawable.circle_color)
        listingColor.add(data1)

        val data2 = EquipmentModel()
        data2.icon = ContextCompat.getDrawable(this,R.drawable.circle_color)
        listingColor.add(data2)
    }

    private fun setUpColorsRecyclerView() {
        val layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewColor.layoutManager = layoutManager
        colorAdpter = RecyclerViewAdapter(listingColor, this, R.layout.item_color_images)
        binding.recyclerViewColor.adapter = colorAdpter

    }


    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.bottomBar.txtHelp.setOnClickListener(this)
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

            R.id.mbReserve -> {
                val intent = Intent(this,  SelectUpDownActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA, name)
                switchActivity(intent)
            }

            R.id.mbPurchase -> {
                val intent = Intent(this,  SelectUpDownActivity::class.java)
                intent.putExtra(Constants.INTENT_KEY_DATA, name)
                switchActivity(intent)
            }
        }
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
            R.id.containerMainSizes -> {
                switchActivity(Intent(this, GripSizeActivity::class.java).apply {
                })
            }
        }
    }
}