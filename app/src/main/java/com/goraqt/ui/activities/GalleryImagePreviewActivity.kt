package com.goraqt.ui.activities

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.binding.DataBindingAdapter
import com.goraqt.databinding.ActivityGalleryImagePreviewBinding
import com.goraqt.utils.Constants
import com.goraqt.utils.Utils


class GalleryImagePreviewActivity : BaseActivity() {
    lateinit var binding: ActivityGalleryImagePreviewBinding
    lateinit var imageUri: Uri

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(
            this,
            R.layout.activity_gallery_image_preview
        )

        setUpToolBar()
        val isLocalFile = intent.getBooleanExtra(Constants.INTENT_KEY_DATA_TWO, false)
        val bundle = intent.extras
        if (bundle != null) {
            val uriString = bundle.getString(Constants.INTENT_KEY_DATA)
            imageUri = Uri.parse(uriString)
        }

        if (isLocalFile) {
            DataBindingAdapter.loadSdCardImage(
                binding.imageoView,
                Utils.getRealPathFromURI_2(this, imageUri)
            )
        }

    }

    private fun setUpToolBar() {
        binding.toolBar.tvRight.text = resources.getText(R.string.done)
        binding.toolBar.tvRight.visibility = View.VISIBLE
        binding.toolBar.ivBack.visibility = View.VISIBLE
    }

    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                onBackPressed()
            }
            R.id.tvRight -> {
                setResult(
                    RESULT_OK,
                    Intent().putExtra(Constants.INTENT_KEY_DATA, imageUri.toString())
                )
                onBackPressed()
            }
        }
    }
}