package com.sun.javafx.iio.common;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/common/ImageTools.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class ImageTools {

    // ========== ПОЛЯ ==========
    public static final int PROGRESS_INTERVAL = 5;

    // ========== МЕТОДЫ ==========

    public ImageTools() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int readFully(java.io.InputStream arg0, byte[] arg1, int arg2, int arg3) throws java.io.IOException {
        // Байткод инструкций: 58
        // Строковые константы: "off < 0 || len < 0 || off + le..."
        // Вызовы методов: java.lang.IndexOutOfBoundsException.<init>, java.io.InputStream.read, java.io.EOFException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int readFully(java.io.InputStream arg0, byte[] arg1) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.iio.common.ImageTools.readFully
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static void skipFully(java.io.InputStream arg0, long arg1) throws java.io.IOException {
        // Байткод инструкций: 36
        // Вызовы методов: java.io.InputStream.skip, java.io.InputStream.read, java.io.EOFException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.iio.ImageStorage$ImageType getConvertedType(com.sun.javafx.iio.ImageStorage$ImageType arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.iio.ImageStorage$ImageType.ordinal, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.javafx.iio.common.ImageTools$1.$SwitchMap$com$sun$javafx$iio$ImageStorage$ImageType, com.sun.javafx.iio.ImageStorage$ImageType.GRAY, com.sun.javafx.iio.ImageStorage$ImageType.RGBA_PRE, com.sun.javafx.iio.ImageStorage$ImageType.RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] createImageArray(com.sun.javafx.iio.ImageStorage$ImageType arg0, int arg1, int arg2) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.iio.ImageStorage$ImageType.ordinal, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.javafx.iio.common.ImageTools$1.$SwitchMap$com$sun$javafx$iio$ImageStorage$ImageType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.iio.ImageFrame convertImageFrame(com.sun.javafx.iio.ImageFrame arg0) {
        // Байткод инструкций: 140
        // Строковые константы: "!(frame.getImageData() instanc..."
        // Вызовы методов: com.sun.javafx.iio.ImageFrame.getImageType, com.sun.javafx.iio.common.ImageTools.getConvertedType, com.sun.javafx.iio.ImageFrame.getImageData, java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.hasArray и другие...
        // Доступ к полям: com.sun.javafx.iio.ImageMetadata.transparentIndex, com.sun.javafx.iio.ImageMetadata.gamma, com.sun.javafx.iio.ImageMetadata.blackIsZero, com.sun.javafx.iio.ImageMetadata.backgroundColor, com.sun.javafx.iio.ImageMetadata.delayTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static byte[] convert(int arg0, int arg1, com.sun.javafx.iio.ImageStorage$ImageType arg2, byte[] arg3, int arg4, int arg5, byte[] arg6, int arg7, int arg8, byte[][] arg9, int arg10, boolean arg11) {
        // Байткод инструкций: 731
        // Числовые константы: 255.0, 255.0, 255.0
        // Вызовы методов: java.lang.System.arraycopy, java.lang.UnsupportedOperationException.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.ImageStorage$ImageType.GRAY, com.sun.javafx.iio.ImageStorage$ImageType.RGB, com.sun.javafx.iio.ImageStorage$ImageType.RGBA_PRE, com.sun.javafx.iio.ImageStorage$ImageType.GRAY_ALPHA, com.sun.javafx.iio.ImageStorage$ImageType.GRAY_ALPHA_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String getScaledImageName(java.lang.String arg0) {
        // Байткод инструкций: 62
        // Строковые константы: ".", "@2x"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.String.lastIndexOf, java.lang.String.substring, java.lang.String.length, java.lang.StringBuilder.append и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.io.InputStream createInputStream(java.lang.String arg0) throws java.io.IOException {
        // Байткод инструкций: 34
        // Вызовы методов: java.io.File.<init>, java.io.File.exists, java.io.FileInputStream.<init>, java.net.URL.<init>, java.net.URL.openStream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void computeUpdatedPixels(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int[] arg9, int arg10) {
        // Байткод инструкций: 114
        // Вызовы методов: java.lang.Math.max и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static int[] computeUpdatedPixels(com.sun.javafx.geom.Rectangle arg0, com.sun.javafx.geom.Point2D arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13) {
        // Байткод инструкций: 41
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: com.sun.javafx.iio.common.ImageTools.computeUpdatedPixels
        // Доступ к полям: com.sun.javafx.geom.Rectangle.x, com.sun.javafx.geom.Rectangle.width, com.sun.javafx.geom.Point2D.x, com.sun.javafx.geom.Rectangle.y, com.sun.javafx.geom.Rectangle.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int[] computeDimensions(int arg0, int arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 120
        // Вызовы методов: java.lang.Math.round, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.iio.ImageFrame scaleImageFrame(com.sun.javafx.iio.ImageFrame arg0, int arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.javafx.iio.ImageFrame.getImageType, com.sun.javafx.iio.ImageStorage.getNumBands, com.sun.javafx.iio.ImageFrame.getImageData, com.sun.javafx.iio.ImageFrame.getWidth, com.sun.javafx.iio.ImageFrame.getHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.ByteBuffer scaleImage(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6) {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.javafx.iio.common.ScalerFactory.createScaler, java.nio.ByteBuffer.hasArray, java.nio.ByteBuffer.array, com.sun.javafx.iio.common.PushbroomScaler.putSourceScanline, java.nio.ByteBuffer.get и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
