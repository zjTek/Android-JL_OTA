package com.jieli.otasdk.ui.home

import android.content.Intent
import android.os.Bundle
import androidx.lifecycle.ViewModelProvider
import com.jieli.component.utils.SystemUtil
import com.jieli.jl_bt_ota.util.JL_Log
import com.jieli.otasdk.R
import com.jieli.otasdk.databinding.ActivityMainBinding
import com.jieli.otasdk.ui.base.BaseActivity
import com.jieli.otasdk.ui.ota.OtaFragment
import com.jieli.otasdk.ui.settings.ConfigViewModel
import com.jieli.otasdk.util.UIHelper
import com.jieli.otasdk_autotest.ui.auto_ota.OtaAutoTestFragment

/**
 * @author zqjasonZhong
 * @since 2025/1/13
 * @email zhongzhuocheng@zh-jieli.com
 * @desc 主界面
 */
class MainActivity : BaseActivity() {


    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var configViewModel: ConfigViewModel

    var isSkipDestroyViewModel: Boolean = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        handleIntent(intent)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
        configViewModel = ViewModelProvider(this)[ConfigViewModel::class.java]
        initUI()
        // Show only OtaFragment
        showOtaFragment()
    }

    override fun onResume() {
        super.onResume()
        viewModel.startWebService(this)
    }

    override fun onPause() {
        super.onPause()
        viewModel.stopWebService(this)
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        //  弹窗询问保存的文件名
        handleIntent(intent)
    }

//    override fun onBackPressed() {
//        if (!AppUtil.isFastDoubleClick()) {
//            ToastUtil.showToastShort(R.string.double_tap_to_exit)
//        } else {
//            super.onBackPressed()
//        }
//    }

    override fun onDestroy() {
        super.onDestroy()
        if (!isSkipDestroyViewModel) {
            viewModel.destroy()
        } else {
            isSkipDestroyViewModel = false
        }
    }


    private fun initUI() {
        val appVersion = SystemUtil.getVersioName(applicationContext)
        val appVersionCode = SystemUtil.getVersion(applicationContext)
        JL_Log.i(
            TAG,
            "initUI",
            "App Version : $appVersion($appVersionCode)"
        )
    }

    private fun showOtaFragment() {
        val isAutoTest = configViewModel.isAutoTest()
        val otaFragment = if (isAutoTest) {
            OtaAutoTestFragment()
        } else {
            OtaFragment()
        }
        
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, otaFragment)
            .commit()
    }

    private fun handleIntent(intent: Intent?) {
        intent?.data?.let {
            UIHelper.showSaveFileDialog(this, supportFragmentManager, it)
        }
    }

}
