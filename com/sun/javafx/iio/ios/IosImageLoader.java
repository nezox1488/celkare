package com.sun.javafx.iio.ios;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/ios/IosImageLoader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class IosImageLoader extends com.sun.javafx.iio.common.ImageLoaderImpl {

    // ========== ПОЛЯ ==========
    public static final int GRAY = 0;
    public static final int GRAY_ALPHA = 1;
    public static final int GRAY_ALPHA_PRE = 2;
    public static final int PALETTE = 3;
    public static final int PALETTE_ALPHA = 4;
    public static final int PALETTE_ALPHA_PRE = 5;
    public static final int PALETTE_TRANS = 6;
    public static final int RGB = 7;
    public static final int RGBA = 8;
    public static final int RGBA_PRE = 9;
    private static final java.util.Map COLOR_SPACE_MAPPING;
    private long structPointer;
    private int inWidth;
    private int inHeight;
    private int nImages;
    private boolean isDisposed;
    private int delayTime;
    private int loopCount;

    // ========== МЕТОДЫ ==========

    private static native void initNativeLoading();

    private native long loadImage(java.io.InputStream arg0, boolean arg1) throws java.io.IOException;

    private native long loadImageFromURL(java.lang.String arg0, boolean arg1) throws java.io.IOException;

    private native void resizeImage(long arg0, int arg1, int arg2);

    private native byte[] getImageBuffer(long arg0, int arg1);

    private native int getNumberOfComponents(long arg0);

    private native int getColorSpaceCode(long arg0);

    private native int getDelayTime(long arg0);

    private static native void disposeLoader(long arg0);

    private void setInputParameters(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 13
        // Доступ к полям: com.sun.javafx.iio.ios.IosImageLoader.inWidth, com.sun.javafx.iio.ios.IosImageLoader.inHeight, com.sun.javafx.iio.ios.IosImageLoader.nImages, com.sun.javafx.iio.ios.IosImageLoader.loopCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateProgress(float arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.javafx.iio.ios.IosImageLoader.updateImageProgress
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean shouldReportProgress() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.HashSet.isEmpty
        // Доступ к полям: com.sun.javafx.iio.ios.IosImageLoader.listeners
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void checkNativePointer() throws java.io.IOException {
        // Байткод инструкций: 12
        // Строковые константы: "Unable to initialize image nat..."
        // Вызовы методов: java.io.IOException.<init>
        // Доступ к полям: com.sun.javafx.iio.ios.IosImageLoader.structPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void retrieveDelayTime() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.iio.ios.IosImageLoader.getDelayTime
        // Доступ к полям: com.sun.javafx.iio.ios.IosImageLoader.nImages, com.sun.javafx.iio.ios.IosImageLoader.structPointer, com.sun.javafx.iio.ios.IosImageLoader.delayTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IosImageLoader(java.lang.String arg0, com.sun.javafx.iio.common.ImageDescriptor arg1) throws java.io.IOException {
        // Байткод инструкций: 43
        // Строковые константы: "Image loader: Malformed URL!"
        // Вызовы методов: com.sun.javafx.iio.common.ImageLoaderImpl.<init>, java.net.URL.<init>, java.lang.IllegalArgumentException.<init>, com.sun.javafx.iio.ios.IosImageLoader.shouldReportProgress, com.sun.javafx.iio.ios.IosImageLoader.loadImageFromURL
        // Доступ к полям: com.sun.javafx.iio.ios.IosImageLoader.isDisposed, com.sun.javafx.iio.ios.IosImageLoader.structPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IosImageLoader(java.io.InputStream arg0, com.sun.javafx.iio.common.ImageDescriptor arg1) throws java.io.IOException {
        // Байткод инструкций: 35
        // Строковые константы: "Image loader: input stream == ..."
        // Вызовы методов: com.sun.javafx.iio.common.ImageLoaderImpl.<init>, java.lang.IllegalArgumentException.<init>, com.sun.javafx.iio.ios.IosImageLoader.shouldReportProgress, com.sun.javafx.iio.ios.IosImageLoader.loadImage, com.sun.javafx.iio.ios.IosImageLoader.dispose
        // Доступ к полям: com.sun.javafx.iio.ios.IosImageLoader.isDisposed, com.sun.javafx.iio.ios.IosImageLoader.structPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized void dispose() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.iio.ios.IosImageLoader.disposeLoader
        // Доступ к полям: com.sun.javafx.iio.ios.IosImageLoader.isDisposed, com.sun.javafx.iio.ios.IosImageLoader.structPointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.iio.ImageFrame load(int arg0, int arg1, int arg2, boolean arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 109
        // Вызовы методов: com.sun.javafx.iio.ios.IosImageLoader.dispose, com.sun.javafx.iio.common.ImageTools.computeDimensions, java.lang.Boolean.valueOf, java.lang.Integer.valueOf, com.sun.javafx.iio.ImageMetadata.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.ios.IosImageLoader.nImages, com.sun.javafx.iio.ios.IosImageLoader.inWidth, com.sun.javafx.iio.ios.IosImageLoader.inHeight, com.sun.javafx.iio.ios.IosImageLoader.delayTime, com.sun.javafx.iio.ios.IosImageLoader.loopCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object lambda$static$0() {
        // Байткод инструкций: 4
        // Строковые константы: "nativeiio"
        // Вызовы методов: com.sun.glass.utils.NativeLibLoader.loadLibrary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
