package com.goraqt

import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SignInInstrumentedTest {

   /* @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()


    //static language English
    private val langCode = Constants.englishCode

    @Test
    fun response200_loginUser_shouldReturnSuccess() {
        val application = ApplicationProvider.getApplicationContext() as Application
        val viewModel = UserViewModel(application)
        val result = viewModel.repo.loginUser(
            langCode,
            LoginRequest("9999999999")
        )
        if (result.value?.status != Status.LOADING && result.value?.status != Status.IDLE)
            assert(result.value?.status == Status.SUCCESS)

    }


    @Test
    fun responseError_loginUser_shouldReturnError() {
        val application = ApplicationProvider.getApplicationContext() as Application
        val viewModel = UserViewModel(application)
        val result = viewModel.repo.loginUser(
            langCode,
            LoginRequest("not_a_number")
        )
        if (result.value?.status != Status.LOADING && result.value?.status != Status.IDLE)
            assert(result.value?.status == Status.ERROR)

    }*/

}