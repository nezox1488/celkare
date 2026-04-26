package com.sun.prism;

// Декомпилировано с демаппингом из: com/sun/prism/Image.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class Image implements com.sun.javafx.tk.PlatformImage {

    // ========== ПОЛЯ ==========
    static final javafx.scene.image.WritablePixelFormat FX_ByteBgraPre_FORMAT;
    static final javafx.scene.image.WritablePixelFormat FX_IntArgbPre_FORMAT;
    static final javafx.scene.image.PixelFormat FX_ByteRgb_FORMAT;
    private final java.nio.Buffer pixelBuffer;
    private final int minX;
    private final int minY;
    private final int width;
    private final int height;
    private final int scanlineStride;
    private final com.sun.prism.PixelFormat pixelFormat;
    private final float pixelScale;
    private com.sun.prism.Image$Serial serial;
    private com.sun.prism.Image$Accessor pixelaccessor;
    static javafx.scene.image.PixelFormat FX_ByteGray_FORMAT;

    // ========== МЕТОДЫ ==========

    public static com.sun.prism.Image fromIntArgbPreData(int[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromIntArgbPreData(java.nio.IntBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromIntArgbPreData(java.nio.IntBuffer arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromIntArgbPreData(java.nio.IntBuffer arg0, int arg1, int arg2, int arg3, float arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.INT_ARGB_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteBgraPreData(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_BGRA_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteBgraPreData(byte[] arg0, int arg1, int arg2, float arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: java.nio.ByteBuffer.wrap, com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_BGRA_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteBgraPreData(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_BGRA_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromPixelBufferPreData(com.sun.prism.PixelFormat arg0, java.nio.Buffer arg1, int arg2, int arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteBgraPreData(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_BGRA_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteBgraPreData(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, float arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_BGRA_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteRgbData(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteRgbData(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteRgbData(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteRgbData(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, float arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteGrayData(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_GRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteGrayData(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_GRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteGrayData(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_GRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteGrayData(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3, float arg4) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_GRAY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteAlphaData(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_ALPHA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteAlphaData(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_ALPHA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteAlphaData(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_ALPHA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteApple422Data(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_APPLE_422
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteApple422Data(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_APPLE_422
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromByteApple422Data(java.nio.ByteBuffer arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.BYTE_APPLE_422
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image fromFloatMapData(java.nio.FloatBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.PixelFormat.FLOAT_XYZW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.prism.Image convertImageFrame(com.sun.javafx.iio.ImageFrame arg0) {
        // Байткод инструкций: 124
        // Строковые константы: "Bad stride for GRAY_ALPHA"
        // Вызовы методов: com.sun.javafx.iio.ImageFrame.getImageData, com.sun.javafx.iio.ImageFrame.getImageType, com.sun.javafx.iio.ImageFrame.getWidth, com.sun.javafx.iio.ImageFrame.getHeight, com.sun.javafx.iio.ImageFrame.getStride и другие...
        // Доступ к полям: com.sun.prism.Image$1.$SwitchMap$com$sun$javafx$iio$ImageStorage$ImageType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private Image(com.sun.prism.PixelFormat arg0, int[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.IntBuffer.wrap, com.sun.prism.Image.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Image(com.sun.prism.PixelFormat arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: java.nio.ByteBuffer.wrap, com.sun.prism.Image.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Image(com.sun.prism.PixelFormat arg0, java.nio.Buffer arg1, int arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Image.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Image(com.sun.prism.PixelFormat arg0, java.nio.Buffer arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Image.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Image(com.sun.prism.PixelFormat arg0, java.nio.Buffer arg1, int arg2, int arg3, int arg4, int arg5, int arg6, float arg7) {
        // Байткод инструкций: 106
        // Строковые константы: "Pixel buffer must be non-null", "Image dimensions must be > 0", "Image minX and minY must be >=..." и еще 2
        // Вызовы методов: java.lang.Object.<init>, com.sun.prism.Image$Serial.<init>, com.sun.prism.PixelFormat.name, java.lang.IllegalArgumentException.<init>, com.sun.prism.PixelFormat.getBytesPerPixelUnit и другие...
        // Доступ к полям: com.sun.prism.Image.serial, com.sun.prism.PixelFormat.MULTI_YCbCr_420, com.sun.prism.Image.pixelFormat, com.sun.prism.Image.pixelBuffer, com.sun.prism.Image.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.PixelFormat getPixelFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image.pixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.PixelFormat$DataType getDataType() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.PixelFormat.getDataType
        // Доступ к полям: com.sun.prism.Image.pixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBytesPerPixelUnit() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.PixelFormat.getBytesPerPixelUnit
        // Доступ к полям: com.sun.prism.Image.pixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.nio.Buffer getPixelBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image.pixelBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getMinX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image.minX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMinY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image.minY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getWidth() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getHeight() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getScanlineStride() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image.scanlineStride
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float getPixelScale() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image.pixelScale
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int getRowLength() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.prism.PixelFormat.getBytesPerPixelUnit
        // Доступ к полям: com.sun.prism.Image.scanlineStride, com.sun.prism.Image.pixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isTightlyPacked() {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.Image.getRowLength
        // Доступ к полям: com.sun.prism.Image.minX, com.sun.prism.Image.minY, com.sun.prism.Image.width
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.prism.Image createSubImage(int arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 72
        // Строковые константы: "Subimage dimensions must be > ...", "Subimage minX and minY must be...", "Subimage minX+width must be <=..." и еще 1
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.prism.Image.<init> и другие...
        // Доступ к полям: com.sun.prism.Image.width, com.sun.prism.Image.height, com.sun.prism.Image.pixelFormat, com.sun.prism.Image.pixelBuffer, com.sun.prism.Image.minX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Image createPackedCopy() {
        // Байткод инструкций: 37
        // Вызовы методов: com.sun.prism.PixelFormat.getBytesPerPixelUnit, com.sun.prism.Image.createPackedBuffer, com.sun.prism.Image.<init>
        // Доступ к полям: com.sun.prism.Image.width, com.sun.prism.Image.pixelFormat, com.sun.prism.Image.pixelBuffer, com.sun.prism.Image.minX, com.sun.prism.Image.minY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Image createPackedCopyIfNeeded() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.prism.PixelFormat.getBytesPerPixelUnit, com.sun.prism.Image.createPackedCopy
        // Доступ к полям: com.sun.prism.Image.width, com.sun.prism.Image.pixelFormat, com.sun.prism.Image.scanlineStride, com.sun.prism.Image.minX, com.sun.prism.Image.minY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.nio.Buffer createPackedBuffer(java.nio.Buffer arg0, com.sun.prism.PixelFormat arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 235
        // Строковые константы: "Image scanlineStride must be a...", "Unknown data type"
        // Вызовы методов: com.sun.prism.PixelFormat.getBytesPerPixelUnit, java.lang.IllegalArgumentException.<init>, com.sun.prism.PixelFormat.getElemsPerPixelUnit, com.sun.prism.PixelFormat.getDataType, com.sun.prism.PixelFormat$DataType.ordinal и другие...
        // Доступ к полям: com.sun.prism.PixelFormat.MULTI_YCbCr_420, com.sun.prism.Image$1.$SwitchMap$com$sun$prism$PixelFormat$DataType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Image iconify(java.nio.ByteBuffer arg0, int arg1, int arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.prism.Image.getBytesPerPixelUnit, com.sun.javafx.image.impl.ByteGray.ToIntArgbPreConverter, com.sun.javafx.image.impl.ByteBgraPre.ToIntArgbPreConverter, com.sun.javafx.image.impl.ByteRgb.ToIntArgbPreConverter и другие...
        // Доступ к полям: com.sun.prism.Image.pixelFormat, com.sun.prism.PixelFormat.MULTI_YCbCr_420, com.sun.prism.PixelFormat.BYTE_BGRA_PRE, com.sun.prism.PixelFormat.INT_ARGB_PRE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Object.toString, com.sun.prism.Image.getBytesPerPixelUnit
        // Доступ к полям: com.sun.prism.Image.pixelFormat, com.sun.prism.Image.width, com.sun.prism.Image.height, com.sun.prism.Image.scanlineStride, com.sun.prism.Image.minX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.prism.Image$Serial getSerial() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.prism.Image.serial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void updateSerial() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Image.updateSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void updateSerial(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.prism.Image$Serial.update
        // Доступ к полям: com.sun.prism.Image.serial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.prism.Image promoteByteRgbToByteBgra() {
        // Байткод инструкций: 58
        // Вызовы методов: java.nio.ByteBuffer.allocate, com.sun.javafx.image.impl.ByteRgb.ToByteBgraPreConverter, com.sun.javafx.image.ByteToBytePixelConverter.convert, com.sun.prism.Image.getPixelScale, com.sun.prism.Image.<init> и другие...
        // Доступ к полям: com.sun.prism.Image.pixelBuffer, com.sun.prism.Image.width, com.sun.prism.Image.height, com.sun.prism.Image.minY, com.sun.prism.Image.scanlineStride
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.prism.Image$Accessor getPixelAccessor() {
        // Байткод инструкций: 87
        // Вызовы методов: com.sun.prism.Image.getPixelFormat, com.sun.prism.PixelFormat.ordinal, com.sun.prism.Image$UnsupportedAccess.<init>, com.sun.prism.Image.getGrayFXPixelFormat, com.sun.prism.Image$ByteAccess.<init> и другие...
        // Доступ к полям: com.sun.prism.Image.pixelaccessor, com.sun.prism.Image$1.$SwitchMap$com$sun$prism$PixelFormat, com.sun.javafx.image.impl.ByteGray.getter, com.sun.prism.Image.pixelBuffer, com.sun.prism.Image.FX_ByteBgraPre_FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void bufferDirty(com.sun.javafx.geom.Rectangle arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Image.updateSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.PixelFormat getPlatformPixelFormat() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.getPlatformPixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isWritable() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.isWritable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.tk.PlatformImage promoteToWritableImage() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.promoteToWritableImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getArgb(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.getArgb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setArgb(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.setArgb, com.sun.prism.Image.updateSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, java.nio.Buffer arg5, int arg6) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.getPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, byte[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.getPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void getPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.WritablePixelFormat arg4, int[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.getPixels
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, java.nio.Buffer arg5, int arg6) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.setPixels, com.sun.prism.Image.updateSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, byte[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.setPixels, com.sun.prism.Image.updateSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelFormat arg4, int[] arg5, int arg6, int arg7) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.setPixels, com.sun.prism.Image.updateSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setPixels(int arg0, int arg1, int arg2, int arg3, javafx.scene.image.PixelReader arg4, int arg5, int arg6) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.prism.Image.getPixelAccessor, com.sun.prism.Image$Accessor.setPixels, com.sun.prism.Image.updateSerial
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isOpaque() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.PixelFormat.isOpaque
        // Доступ к полям: com.sun.prism.Image.pixelFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static com.sun.javafx.image.PixelSetter getSetterIfWritable(javafx.scene.image.PixelFormat arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.image.PixelUtils.getSetter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static javafx.scene.image.PixelFormat getGrayFXPixelFormat() {
        // Байткод инструкций: 30
        // Числовые константы: -16777216, 65793
        // Вызовы методов: javafx.scene.image.PixelFormat.createByteIndexedPremultipliedInstance
        // Доступ к полям: com.sun.prism.Image.FX_ByteGray_FORMAT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
