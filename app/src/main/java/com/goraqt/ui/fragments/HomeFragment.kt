package com.goraqt.ui.fragments

import android.annotation.SuppressLint
import android.graphics.Bitmap
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.databinding.DataBindingUtil
import com.goraqt.R
import com.goraqt.base.BaseFragment
import com.goraqt.databinding.FragmentHomeBinding
import com.goraqt.utils.Constants


class HomeFragment : BaseFragment(){

    lateinit var binding: FragmentHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }


    private fun init() {
        try {
            initWebView()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        // Inflate the layout for this fragment
        binding = DataBindingUtil.inflate(
            inflater,
            R.layout.fragment_home,
            container,
            false
        )
        binding.webView.loadUrl(Constants.FIGMA_BASE_URL);
        init()
        return binding.root
    }
    /**
     * Initializes webview with enabling settings to load the specifed url
     */
    @SuppressLint("SetJavaScriptEnabled")
    private fun initWebView() {
        binding.webView.webChromeClient = WebChromeClient()
        binding.webView.webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView, url: String, favicon: Bitmap?) {
                super.onPageStarted(view, url, favicon)
                enableLoadingBar(true)
                requireActivity().invalidateOptionsMenu()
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
                requireActivity().invalidateOptionsMenu()

            }

            override fun onReceivedError(
                view: WebView,
                request: WebResourceRequest,
                error: WebResourceError
            ) {
                super.onReceivedError(view, request, error)
                enableLoadingBar(false)
                requireActivity().invalidateOptionsMenu()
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
        binding.webView.settings.setUseWideViewPort(true);
        // set can support zoom
        binding.webView.settings.setSupportZoom(false);
        // Set the zoom tool appears
        binding.webView.settings.setBuiltInZoomControls(false);
        // set the zoom controls hidden
        binding.webView.settings.setDisplayZoomControls(false);
        // minimum zoom level
        binding.webView.getSettings()
            .setUserAgentString("Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/49.0.2623.110 Safari/537.36");
        // binding.webView.settings.setUserAgentString("Mozilla/5.0 (Linux; U; Android 2.2; en-gb; Nexus One Build/FRF50) AppleWebKit/533.1 (KHTML, like Gecko) Version/4.0 Mobile Safari/533.1");
        binding.webView.settings.databaseEnabled = true
        binding.webView.settings.defaultTextEncodingName = "utf-8"
        binding.webView.settings.layoutAlgorithm = WebSettings.LayoutAlgorithm.SINGLE_COLUMN
        binding.webView.setLayerType(View.LAYER_TYPE_HARDWARE, null)
    }
}
