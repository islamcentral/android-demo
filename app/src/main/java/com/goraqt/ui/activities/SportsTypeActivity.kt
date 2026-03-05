package com.goraqt.ui.activities

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.LinearLayoutManager
import com.goraqt.R
import com.goraqt.adapters.RecyclerViewAdapter
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivitySportsTypeBinding
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel
import com.goraqt.models.EquipmentModel
import com.goraqt.ui.activities.padel.SelectBrandTypeActivity
import com.goraqt.ui.activities.rackets.ConfirmReviewOrderActivity
import com.goraqt.ui.activities.rackets.SelectByActivity
import com.goraqt.utils.DateTimeUtils
import pl.droidsonroids.gif.GifDrawable


class SportsTypeActivity : BaseActivity(),OnItemClickListener<BaseModel> {

    lateinit var binding: ActivitySportsTypeBinding
    lateinit var listing: ArrayList<EquipmentModel>
    lateinit var adapter: RecyclerViewAdapter<BaseModel>
    var linearLayoutManager: LinearLayoutManager? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_sports_type
        )
        init()
    }

    private fun init() {
        listing = arrayListOf()
        binding.toolBar.ivCart.visibility = View.VISIBLE
        setUpRecyclerView()
        setDummyList()
        setupClickListener()

        val gifDrawable = binding.ivGif.drawable as GifDrawable
        gifDrawable.stop()
        gifDrawable.seekToFrame(gifDrawable.duration)
        binding.ivGif.setOnClickListener {
           /* gifDrawable.loopCount = 1
            gifDrawable.setSpeed(2.0f)
            gifDrawable.start()*/
            binding.ivPaddle.visibility = View.GONE
            binding.ivRaq.visibility = View.VISIBLE
            val intent = Intent(this,  SelectByActivity::class.java)
            switchActivity(intent)
        }
        gifDrawable.addAnimationListener {
            binding.ivPaddle.visibility = View.GONE
            binding.ivRaq.visibility = View.VISIBLE
            val intent = Intent(this,  SelectByActivity::class.java)
            switchActivity(intent)
        }


        val gifDrawable1 = binding.ivGif1.drawable as GifDrawable
        gifDrawable1.stop()
        gifDrawable1.seekToFrame(gifDrawable1.duration)
        binding.ivGif1.setOnClickListener {
           /* gifDrawable1.loopCount = 1
            gifDrawable1.start()*/
            binding.ivPaddle.visibility = View.GONE
            binding.ivRaq.visibility = View.VISIBLE
            val intent = Intent(this,  SelectBrandTypeActivity::class.java)
            switchActivity(intent)
        }
        gifDrawable1.addAnimationListener {
            binding.ivRaq.visibility = View.GONE
            binding.ivPaddle.visibility = View.VISIBLE
            val intent = Intent(this,  SelectBrandTypeActivity::class.java)
            switchActivity(intent)
        }
        val gifDrawable2 = binding.ivGif2.drawable as GifDrawable
        gifDrawable2.stop()
        gifDrawable2.seekToFrame(gifDrawable2.duration)
        /*binding.ivGif2.setOnClickListener {
            gifDrawable2.loopCount = 1
            gifDrawable2.start()
        }*/
        val gifDrawable3 = binding.ivGif3.drawable as GifDrawable
        gifDrawable3.stop()
        gifDrawable3.seekToFrame(gifDrawable3.duration)
        /*binding.ivGif3.setOnClickListener {
            gifDrawable3.loopCount = 1
            gifDrawable3.start()
        }*/
        setDateTime()

    }

    private fun setDateTime(){
        binding.toolBar.txtDate.text = DateTimeUtils.getFormattedDateTime()
    }

    private fun setDummyList() {
        listing.clear()
        val data = EquipmentModel()
        data.isSelect = false
        data.name = "Tennis"
        data.icon = ContextCompat.getDrawable(this,R.drawable.icon_tennis_list)
        data.icon1 = ContextCompat.getDrawable(this,R.drawable.gif_tennis)
        listing.add(data)

        val data3 = EquipmentModel()
        data3.isSelect = false
        data3.name = "Padel"
        data3.icon = ContextCompat.getDrawable(this,R.drawable.icon_padel_list)
        data3.icon1 = ContextCompat.getDrawable(this,R.drawable.gif_padel)
        listing.add(data3)

        val data1 = EquipmentModel()
        data1.isSelect = false
        data1.name = "Platform tennis"
        data1.icon = ContextCompat.getDrawable(this,R.drawable.icon_platform_list)
        data1.icon1 = ContextCompat.getDrawable(this,R.drawable.gif_platformtennis)
        listing.add(data1)

        val data2 = EquipmentModel()
        data2.isSelect = false
        data2.name = "Pickleball"
        data2.icon = ContextCompat.getDrawable(this,R.drawable.icon_pickleball_list)
        data2.icon1 = ContextCompat.getDrawable(this,R.drawable.gif_pickleball)
        listing.add(data2)
        adapter.notifyDataSetChanged()
    }

    private fun setUpRecyclerView() {
        linearLayoutManager = LinearLayoutManager(binding.root.context)
        binding.recyclerView.layoutManager = linearLayoutManager
        adapter = RecyclerViewAdapter(
            listing,
            this, R.layout.item_sports_type
        )
        binding.recyclerView.adapter = adapter

    }

    private fun setupClickListener() {
        binding.toolBar.ivBack.setOnClickListener(this)
        binding.toolBar.icHome.setOnClickListener(this)
        binding.toolBar.ivCart.visibility =View.VISIBLE
        binding.toolBar.ivCart.setOnClickListener(this)
        /*binding.containerTennis.setOnClickListener(this)
        binding.containerPadel.setOnClickListener(this)*/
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
            R.id.ivCart -> {
                val intent = Intent(this, ConfirmReviewOrderActivity::class.java)
                startActivity(intent)
            }
            R.id.containerTennis -> {
                binding.ivPaddle.visibility = View.GONE
                binding.ivRaq.visibility = View.VISIBLE
                val intent = Intent(this,  SelectByActivity::class.java)
                switchActivity(intent)
            }
            R.id.containerPadel-> {
                binding.ivRaq.visibility = View.GONE
                binding.ivPaddle.visibility = View.VISIBLE
                val intent = Intent(this,  com.goraqt.ui.activities.padel.SelectBrandTypeActivity::class.java)
                switchActivity(intent)
            }
        }
    }

    override fun onItemClick(view: View, `object`: BaseModel) {
        when (view.id) {
            R.id.containerMain -> {
                val obj = `object` as EquipmentModel
                var pos = listing.indexOf(obj)
                for(item in listing){
                    item.isSelect = false
                }
                listing[pos].isSelect = true
                adapter.notifyDataSetChanged()
                when(obj.name) {
                    "Tennis" -> {
                        binding.ivPaddle.visibility = View.GONE
                        binding.ivRaq.visibility = View.VISIBLE
                        val intent = Intent(this,  SelectByActivity::class.java)
                        switchActivity(intent)
                    }

                    "Padel" -> {
                        binding.ivRaq.visibility = View.GONE
                        binding.ivPaddle.visibility = View.VISIBLE
                        val intent = Intent(this,  com.goraqt.ui.activities.padel.SelectBrandTypeActivity::class.java)
                        switchActivity(intent)
                      
                    }
                }
            }
        }
    }
}