package com.goraqt.adapters

import android.app.Activity
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RelativeLayout
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.fragment.app.Fragment
import androidx.viewpager.widget.PagerAdapter
import com.goraqt.interfaces.OnItemClickListener
import com.goraqt.models.BaseModel

class SliderLeftRightAdapter<T : BaseModel> : PagerAdapter {

    internal var mContext: Context
    lateinit var list: List<T>
    internal var mLayoutInflater: LayoutInflater
    lateinit var onItemClickListener: OnItemClickListener<T>
    lateinit var mFragment: Fragment
    lateinit var mActivity: Activity
    var layout: Int = 0

    constructor(
        context: Context,
        list: List<T>,
        onItemClickListener: OnItemClickListener<T>,
        layout: Int
    ) {
        mContext = context
        mLayoutInflater =
            mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        this.list = list
        this.onItemClickListener = onItemClickListener
        this.layout = layout
    }

    constructor(context: Context, list: List<T>) {
        mContext = context
        mLayoutInflater =
            mContext.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater
        this.list = list
    }

    fun setFragment(fragment: Fragment) {
        this.mFragment = fragment
    }

    fun setActivity(activity: Activity) {
        this.mActivity = activity
    }

    override fun getCount(): Int {
        return list!!.size
    }

    override fun isViewFromObject(view: View, `object`: Any): Boolean {
        return view === `object` as RelativeLayout
    }

    override fun instantiateItem(container: ViewGroup, position: Int): Any {
        val layout = getLayout(position)
        val binding = DataBindingUtil.inflate<ViewDataBinding>(
            LayoutInflater.from(mContext),
            layout,
            container,
            false
        )
       // binding.setVariable(BR.item, getItem(position))
     //   binding.setVariable(BR.itemClickListener, onItemClickListener)
        container.addView(binding.root)
        return binding.root
    }

    private fun getLayout(position: Int): Int {

        return layout
    }

    override fun destroyItem(container: ViewGroup, position: Int, `object`: Any) {
        container.removeView(`object` as RelativeLayout)
    }

    fun getItem(position: Int): T {
        return list!![position]
    }

}