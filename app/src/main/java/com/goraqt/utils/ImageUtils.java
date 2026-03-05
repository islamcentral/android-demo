package com.goraqt.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageFormat;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.media.Image;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

public class ImageUtils {
    public static Bitmap imageToRGB(Image image) {
        // Get image dimensions
        int width = image.getWidth();
        int height = image.getHeight();

        // Get planes
        Image.Plane[] planes = image.getPlanes();
        ByteBuffer yBuffer = planes[0].getBuffer();
        ByteBuffer uBuffer = planes[1].getBuffer();
        ByteBuffer vBuffer = planes[2].getBuffer();

        // Get row strides and pixel strides
        int yStride = planes[0].getRowStride();
        int uStride = planes[1].getRowStride();
        int vStride = planes[2].getRowStride();
        int yPixelStride = planes[0].getPixelStride();
        int uPixelStride = planes[1].getPixelStride();
        int vPixelStride = planes[2].getPixelStride();

        // Calculate buffer size and create arrays
        int ySize = yBuffer.remaining();
        int uSize = uBuffer.remaining();
        int vSize = vBuffer.remaining();

        byte[] nv21 = new byte[width * height * 3 / 2];
        byte[] yData = new byte[ySize];
        byte[] uData = new byte[uSize];
        byte[] vData = new byte[vSize];

        yBuffer.get(yData);
        uBuffer.get(uData);
        vBuffer.get(vData);

        // Copy Y
        int position = 0;
        for (int y = 0; y < height; y++) {
            int rowOffset = y * yStride;
            for (int x = 0; x < width; x++) {
                nv21[position++] = yData[rowOffset + x * yPixelStride];
            }
        }

        // Copy VU
        int uvHeight = height / 2;
        int uvWidth = width / 2;
        position = width * height;

        for (int y = 0; y < uvHeight; y++) {
            int rowOffset = y * vStride;
            for (int x = 0; x < uvWidth; x++) {
                nv21[position++] = vData[rowOffset + x * vPixelStride];
                nv21[position++] = uData[rowOffset + x * uPixelStride];
            }
        }

        // Convert to Bitmap
        YuvImage yuvImage = new YuvImage(nv21, ImageFormat.NV21, width, height, null);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, width, height), 100, out);

        byte[] imageBytes = out.toByteArray();
        try {
            out.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
    }
}
