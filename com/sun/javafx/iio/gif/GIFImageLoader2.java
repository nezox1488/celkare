package com.sun.javafx.iio.gif;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/gif/GIFImageLoader2.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class GIFImageLoader2 extends com.sun.javafx.iio.common.ImageLoaderImpl {

    // ========== ПОЛЯ ==========
    static final byte[] FILE_SIG87;
    static final byte[] FILE_SIG89;
    static final byte[] NETSCAPE_SIG;
    static final int DEFAULT_FPS = 25;
    java.io.InputStream stream;
    int screenW;
    int screenH;
    int bgColor;
    byte[][] globalPalette;
    byte[] image;
    int loopCount;

    // ========== МЕТОДЫ ==========

    public GIFImageLoader2(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.iio.gif.GIFDescriptor.getInstance, com.sun.javafx.iio.common.ImageLoaderImpl.<init>, com.sun.javafx.iio.gif.GIFImageLoader2.readGlobalHeader
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.stream, com.sun.javafx.iio.gif.GIFImageLoader2.loopCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readGlobalHeader() throws java.io.IOException {
        // Байткод инструкций: 63
        // Строковые константы: "Bad GIF signature!"
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2.readBytes, java.util.Arrays.equals, java.io.IOException.<init>, com.sun.javafx.iio.gif.GIFImageLoader2.readShort, com.sun.javafx.iio.gif.GIFImageLoader2.readByte и другие...
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.FILE_SIG87, com.sun.javafx.iio.gif.GIFImageLoader2.FILE_SIG89, com.sun.javafx.iio.gif.GIFImageLoader2.screenW, com.sun.javafx.iio.gif.GIFImageLoader2.screenH, com.sun.javafx.iio.gif.GIFImageLoader2.bgColor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte[][] readPalete(int arg0, int arg1) throws java.io.IOException {
        // Байткод инструкций: 55
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2.readBytes и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void consumeAnExtension() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2.readByte, com.sun.javafx.iio.gif.GIFImageLoader2.skipBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readAppExtension() throws java.io.IOException {
        // Байткод инструкций: 60
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2.readByte, com.sun.javafx.iio.gif.GIFImageLoader2.readBytes, java.util.Arrays.equals, com.sun.javafx.iio.gif.GIFImageLoader2.consumeAnExtension и другие...
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.NETSCAPE_SIG, com.sun.javafx.iio.gif.GIFImageLoader2.loopCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int readControlCode() throws java.io.IOException {
        // Байткод инструкций: 37
        // Строковые константы: "Bad GIF GraphicControlExtensio..."
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2.readByte, com.sun.javafx.iio.gif.GIFImageLoader2.readShort, java.io.IOException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int waitForImageFrame() throws java.io.IOException {
        // Байткод инструкций: 49
        // Строковые константы: "%02X"
        // Вызовы методов: java.io.InputStream.read, com.sun.javafx.iio.gif.GIFImageLoader2.readByte, com.sun.javafx.iio.gif.GIFImageLoader2.readControlCode, com.sun.javafx.iio.gif.GIFImageLoader2.readAppExtension, com.sun.javafx.iio.gif.GIFImageLoader2.consumeAnExtension
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void decodeImage(byte[] arg0, int arg1, int arg2, int[] arg3) throws java.io.IOException {
        // Байткод инструкций: 92
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.<init>, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.getString, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.readString, com.sun.javafx.iio.gif.GIFImageLoader2$LZWDecoder.waitForTerminator, java.lang.System.arraycopy и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int[] computeInterlaceReIndex(int arg0) {
        // Байткод инструкций: 63
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.iio.ImageFrame load(int arg0, int arg1, int arg2, boolean arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 198
        // Строковые константы: "Wrong GIF image frame size"
        // Числовые константы: 65535
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2.waitForImageFrame, com.sun.javafx.iio.gif.GIFImageLoader2.readShort, java.io.IOException.<init>, com.sun.javafx.iio.gif.GIFImageLoader2.readByte, com.sun.javafx.iio.gif.GIFImageLoader2.readPalete и другие...
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.screenW, com.sun.javafx.iio.gif.GIFImageLoader2.screenH, com.sun.javafx.iio.gif.GIFImageLoader2.globalPalette, com.sun.javafx.iio.ImageStorage$ImageType.RGBA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int readByte() throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.InputStream.read, java.io.EOFException.<init>
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int readShort() throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2.readByte
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private byte[] readBytes(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.iio.gif.GIFImageLoader2.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private byte[] readBytes(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 29
        // Вызовы методов: java.io.InputStream.read, java.io.EOFException.<init>
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void skipBytes(int arg0) throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.iio.common.ImageTools.skipFully
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void restoreToBackground(byte[] arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 37
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.screenW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.nio.ByteBuffer decodePalette(byte[] arg0, byte[][] arg1, int arg2, int arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 184
        // Вызовы методов: [B.clone, com.sun.javafx.iio.gif.GIFImageLoader2.restoreToBackground, java.nio.ByteBuffer.wrap и другие...
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.image, com.sun.javafx.iio.gif.GIFImageLoader2.screenW
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private com.sun.javafx.iio.ImageMetadata updateMetadata(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Boolean.valueOf, java.lang.Integer.valueOf, com.sun.javafx.iio.ImageMetadata.<init>, com.sun.javafx.iio.gif.GIFImageLoader2.updateImageMetadata
        // Доступ к полям: com.sun.javafx.iio.gif.GIFImageLoader2.loopCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
