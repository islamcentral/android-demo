package com.goraqt.ui.activities

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.View
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.lifecycleScope
import com.goraqt.R
import com.goraqt.base.BaseActivity
import com.goraqt.databinding.ActivityWebViewBinding
import com.goraqt.utils.Constants
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class WebViewActivity : BaseActivity() {

    lateinit var binding: ActivityWebViewBinding
    var slug: String = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_web_view)
        init()
    }

    private fun init() {
        try {
            if (intent.hasExtra(Constants.INTENT_KEY_DATA)) {
                slug = intent.getStringExtra(Constants.INTENT_KEY_DATA)!!
            }
            initWebView()
            lifecycleScope.launch {
                withContext(Dispatchers.Main) {
                    binding.webView.loadUrl(slug)
                }
            }

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }




    override fun onClick(view: View?) {
        when (view?.id) {
            R.id.ivBack -> {
                onBackPressed()
            }
        }
    }


    /**
     * Initializes webview with enabling settings to load the specifed url
     */
    @SuppressLint("SetJavaScriptEnabled")
    private fun initWebView() {
        binding.webView.webChromeClient = WebChromeClient()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            WebView.setWebContentsDebuggingEnabled(true)
        }

        binding.webView.webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView, url: String, favicon: Bitmap?) {
                super.onPageStarted(view, url, favicon)
                enableLoadingBar(true)
                invalidateOptionsMenu()
            }

            override fun shouldOverrideUrlLoading(view: WebView, url: String): Boolean {
                Log.e("override URL", url)
                binding.webView.loadUrl(url)
                return true
            }

            override fun onPageFinished(view: WebView, url: String) {
                super.onPageFinished(view, url)
                Log.e("finish URL", url)
                enableLoadingBar(false)
                invalidateOptionsMenu()

            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                super.onReceivedError(view, request, error)
                enableLoadingBar(false)
                invalidateOptionsMenu()
            }
        }
        binding.webView.clearCache(true)
        binding.webView.clearHistory()
        binding.webView.settings.javaScriptEnabled = true
        class JsObject {
            @JavascriptInterface
            override fun toString(): String {
                return "injectedObject"
            }
        }
        binding.webView.addJavascriptInterface(JsObject(), "injectedObject")
        binding.webView.settings.pluginState = WebSettings.PluginState.ON
        binding.webView.settings.allowFileAccess = true
        binding.webView.settings.allowContentAccess = true
        binding.webView.settings.domStorageEnabled = true
        binding.webView.settings.javaScriptCanOpenWindowsAutomatically = true
        binding.webView.settings.setSupportMultipleWindows(true)

        //settings.pluginState = WebSettings.PluginState.ON
        binding.webView.settings.useWideViewPort = true
        binding.webView.settings.loadWithOverviewMode = true
        // set true, to make Webivew support viewport property <meta> tag
        // set can support zoom
        binding.webView.settings.setSupportZoom(true);
        // Set the zoom tool appears
        binding.webView.settings.builtInZoomControls = true;
        // set the zoom controls hidden
        binding.webView.settings.displayZoomControls = false;
        // minimum zoom level
        binding.webView.setInitialScale(300);
        binding.webView.settings.userAgentString = "Mozilla/5.0 (iPhone; CPU iPhone OS 9_3 like Mac OS X) AppleWebKit/601.1.46 (KHTML, like Gecko) Version/9.0 Mobile/13E233 Safari/601.1";
        binding.webView.settings.databaseEnabled = true
        binding.webView.settings.defaultTextEncodingName = "utf-8"
        binding.webView.settings.layoutAlgorithm = WebSettings.LayoutAlgorithm.SINGLE_COLUMN
        binding.webView.setLayerType(View.LAYER_TYPE_HARDWARE, null)
        binding.webView.settings.apply {
            javaScriptEnabled = true // Enable JavaScript
            domStorageEnabled = true // Enable local storage
            loadsImagesAutomatically = true // Load images faster
            mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW // Allow mixed content
            cacheMode = WebSettings.LOAD_NO_CACHE // Disable cache for better speed
            setRenderPriority(WebSettings.RenderPriority.HIGH) // High rendering priority
        }
    }

}