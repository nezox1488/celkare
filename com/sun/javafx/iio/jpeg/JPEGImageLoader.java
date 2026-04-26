package com.sun.javafx.iio.jpeg;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/jpeg/JPEGImageLoader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class JPEGImageLoader extends com.sun.javafx.iio.common.ImageLoaderImpl {

    // ========== ПОЛЯ ==========
    public static final int JCS_UNKNOWN = 0;
    public static final int JCS_GRAYSCALE = 1;
    public static final int JCS_RGB = 2;
    public static final int JCS_YCbCr = 3;
    public static final int JCS_CMYK = 4;
    public static final int JCS_YCC = 5;
    public static final int JCS_RGBA = 6;
    public static final int JCS_YCbCrA = 7;
    public static final int JCS_YCCA = 10;
    public static final int JCS_YCCK = 11;
    private long structPointer;
    private int inWidth;
    private int inHeight;
    private int inColorSpaceCode;
    private int outColorSpaceCode;
    private byte[] iccData;
    private int outWidth;
    private int outHeight;
    private com.sun.javafx.iio.ImageStorage$ImageType outImageType;
    private boolean isDisposed;
    private com.sun.javafx.iio.jpeg.JPEGImageLoader$Lock accessLock;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    private static native void initJPEGMethodIDs(java.lang.Class arg0);

    private static native void disposeNative(long arg0);

    private native long initDecompressor(java.io.InputStream arg0) throws java.io.IOException;

    private native int startDecompression(long arg0, int arg1, int arg2, int arg3);

    private native boolean decompressIndirect(long arg0, boolean arg1, byte[] arg2) throws java.io.IOException;

    private void setInputAttributes(int arg0, int arg1, int arg2, int arg3, int arg4, byte[] arg5) {
        // Байткод инструкций: 66
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.jpeg.JPEGImageLoader.inWidth, com.sun.javafx.iio.jpeg.JPEGImageLoader.inHeight, com.sun.javafx.iio.jpeg.JPEGImageLoader.inColorSpaceCode, com.sun.javafx.iio.jpeg.JPEGImageLoader.outColorSpaceCode, com.sun.javafx.iio.jpeg.JPEGImageLoader.iccData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setOutputAttributes(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.iio.jpeg.JPEGImageLoader.outWidth, com.sun.javafx.iio.jpeg.JPEGImageLoader.outHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateImageProgress(int arg0) {
        // Байткод инструкций: 11
        // Числовые константы: 100.0
        // Вызовы методов: com.sun.javafx.iio.jpeg.JPEGImageLoader.updateImageProgress
        // Доступ к полям: com.sun.javafx.iio.jpeg.JPEGImageLoader.outHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    JPEGImageLoader(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 48
        // Строковые константы: "input == null!", "Unable to initialize JPEG deco..."
        // Вызовы методов: com.sun.javafx.iio.jpeg.JPEGDescriptor.getInstance, com.sun.javafx.iio.common.ImageLoaderImpl.<init>, com.sun.javafx.iio.jpeg.JPEGImageLoader$Lock.<init>, java.lang.IllegalArgumentException.<init>, com.sun.javafx.iio.jpeg.JPEGImageLoader.initDecompressor
        // Доступ к полям: com.sun.javafx.iio.jpeg.JPEGImageLoader.structPointer, com.sun.javafx.iio.jpeg.JPEGImageLoader.isDisposed, com.sun.javafx.iio.jpeg.JPEGImageLoader.accessLock
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void dispose() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.javafx.iio.jpeg.JPEGImageLoader$Lock.isLocked, com.sun.javafx.iio.jpeg.JPEGImageLoader.disposeNative
        // Доступ к полям: com.sun.javafx.iio.jpeg.JPEGImageLoader.accessLock, com.sun.javafx.iio.jpeg.JPEGImageLoader.isDisposed, com.sun.javafx.iio.jpeg.JPEGImageLoader.structPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.iio.ImageFrame load(int arg0, int arg1, int arg2, boolean arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 203
        // Строковые константы: "negative dimension.", "bad width.", "bad height." и еще 1
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: com.sun.javafx.iio.jpeg.JPEGImageLoader$Lock.lock, com.sun.javafx.iio.common.ImageTools.computeDimensions, java.lang.Boolean.valueOf, java.lang.Integer.valueOf, com.sun.javafx.iio.ImageMetadata.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.jpeg.JPEGImageLoader.accessLock, com.sun.javafx.iio.jpeg.JPEGImageLoader.inWidth, com.sun.javafx.iio.jpeg.JPEGImageLoader.inHeight, com.sun.javafx.iio.jpeg.JPEGImageLoader.structPointer, com.sun.javafx.iio.jpeg.JPEGImageLoader.outColorSpaceCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "javafx_iio"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
