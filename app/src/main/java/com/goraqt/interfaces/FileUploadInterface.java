package com.goraqt.interfaces;


import com.goraqt.api.response.ImageUploadResponse;
import com.goraqt.api.response.JsonArrayResponse;
import com.goraqt.api.response.ResourceWithData;

import retrofit2.Response;



public interface FileUploadInterface {
    public void onPresignedUrlSuccess(ResourceWithData<Response<JsonArrayResponse<ImageUploadResponse>>> response);
    public void onFileUploadSuccess(ResourceWithData<Response<Void>> response);
}
