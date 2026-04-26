package com.sun.javafx.iio.bmp;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/bmp/BMPImageLoader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class BMPImageLoader extends com.sun.javafx.iio.common.ImageLoaderImpl {

    // ========== ПОЛЯ ==========
    static final short BM = 19778;
    static final int BFH_SIZE = 14;
    final com.sun.javafx.iio.bmp.LEInputStream data;
    int bfSize;
    int bfOffBits;
    byte[] bgra_palette;
    com.sun.javafx.iio.bmp.BitmapInfoHeader bih;
    int[] bitMasks;
    int[] bitOffsets;

    // ========== МЕТОДЫ ==========

    BMPImageLoader(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 23
        // Строковые константы: "Invalid BMP file signature"
        // Вызовы методов: com.sun.javafx.iio.common.ImageLoaderImpl.<init>, com.sun.javafx.iio.bmp.LEInputStream.<init>, com.sun.javafx.iio.bmp.LEInputStream.readShort, java.io.IOException.<init>, com.sun.javafx.iio.bmp.BMPImageLoader.readHeader
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPDescriptor.theInstance, com.sun.javafx.iio.bmp.BMPImageLoader.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readHeader() throws java.io.IOException {
        // Байткод инструкций: 131
        // Строковые константы: "Invalid bitmap bits offset"
        // Вызовы методов: com.sun.javafx.iio.bmp.LEInputStream.readInt, com.sun.javafx.iio.bmp.LEInputStream.skipBytes, com.sun.javafx.iio.bmp.BitmapInfoHeader.<init>, java.io.IOException.<init>, java.io.InputStream.read и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPImageLoader.data, com.sun.javafx.iio.bmp.BMPImageLoader.bfSize, com.sun.javafx.iio.bmp.BMPImageLoader.bfOffBits, com.sun.javafx.iio.bmp.BMPImageLoader.bih, com.sun.javafx.iio.bmp.BitmapInfoHeader.biSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parseBitfields() throws java.io.IOException {
        // Байткод инструкций: 91
        // Строковые константы: "Invalid bit masks", "Bit mask is not contiguous", "Bit masks overlap"
        // Вызовы методов: java.io.IOException.<init>, com.sun.javafx.iio.bmp.BMPImageLoader.getDWord, com.sun.javafx.iio.bmp.BMPImageLoader.isPow2Minus1, com.sun.javafx.iio.bmp.BMPImageLoader.checkDisjointMasks и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPImageLoader.bgra_palette, com.sun.javafx.iio.bmp.BMPImageLoader.bitMasks, com.sun.javafx.iio.bmp.BMPImageLoader.bitOffsets
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean checkDisjointMasks(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static boolean isPow2Minus1(int arg0) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void dispose() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readRLE(byte[] arg0, int arg1, int arg2, boolean arg3) throws java.io.IOException {
        // Байткод инструкций: 241
        // Вызовы методов: com.sun.javafx.iio.common.ImageTools.readFully, com.sun.javafx.iio.bmp.BMPImageLoader.getByte, com.sun.javafx.iio.bmp.BMPImageLoader.setRGBFromPalette и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPImageLoader.bih, com.sun.javafx.iio.bmp.BitmapInfoHeader.biSizeImage, com.sun.javafx.iio.bmp.BMPImageLoader.bfSize, com.sun.javafx.iio.bmp.BMPImageLoader.bfOffBits, com.sun.javafx.iio.bmp.BMPImageLoader.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int setRGBFromPalette(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 34
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPImageLoader.bgra_palette
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readPackedBits(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 112
        // Вызовы методов: com.sun.javafx.iio.common.ImageTools.readFully, com.sun.javafx.iio.bmp.BMPImageLoader.setRGBFromPalette и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPImageLoader.bih, com.sun.javafx.iio.bmp.BitmapInfoHeader.biBitCount, com.sun.javafx.iio.bmp.BitmapInfoHeader.biWidth, com.sun.javafx.iio.bmp.BMPImageLoader.data, com.sun.javafx.iio.bmp.LEInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int getDWord(byte[] arg0, int arg1) {
        // Байткод инструкций: 36
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getWord(byte[] arg0, int arg1) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getByte(byte[] arg0, int arg1) {
        // Байткод инструкций: 6
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static byte convertFrom5To8Bit(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 15
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static byte convertFromXTo8Bit(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 18
        // Числовые константы: 255.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void read16Bit(byte[] arg0, int arg1, int arg2, com.sun.javafx.iio.bmp.BMPImageLoader$BitConverter arg3) throws java.io.IOException {
        // Байткод инструкций: 90
        // Вызовы методов: com.sun.javafx.iio.common.ImageTools.readFully, com.sun.javafx.iio.bmp.BMPImageLoader.getWord, com.sun.javafx.iio.bmp.BMPImageLoader$BitConverter.convert и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPImageLoader.bih, com.sun.javafx.iio.bmp.BitmapInfoHeader.biWidth, com.sun.javafx.iio.bmp.BMPImageLoader.data, com.sun.javafx.iio.bmp.LEInputStream.in, com.sun.javafx.iio.bmp.BitmapInfoHeader.biHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void read32BitRGB(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 83
        // Вызовы методов: com.sun.javafx.iio.common.ImageTools.readFully и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPImageLoader.bih, com.sun.javafx.iio.bmp.BitmapInfoHeader.biWidth, com.sun.javafx.iio.bmp.BMPImageLoader.data, com.sun.javafx.iio.bmp.LEInputStream.in, com.sun.javafx.iio.bmp.BitmapInfoHeader.biHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void read32BitBF(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 85
        // Вызовы методов: com.sun.javafx.iio.common.ImageTools.readFully, com.sun.javafx.iio.bmp.BMPImageLoader.getDWord, com.sun.javafx.iio.bmp.BMPImageLoader.convertFromXTo8Bit и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPImageLoader.bih, com.sun.javafx.iio.bmp.BitmapInfoHeader.biWidth, com.sun.javafx.iio.bmp.BMPImageLoader.data, com.sun.javafx.iio.bmp.LEInputStream.in, com.sun.javafx.iio.bmp.BitmapInfoHeader.biHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void read24Bit(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.iio.common.ImageTools.readFully, com.sun.javafx.iio.bmp.LEInputStream.skipBytes, com.sun.javafx.iio.bmp.BMPImageLoader.BGRtoRGB и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPImageLoader.bih, com.sun.javafx.iio.bmp.BitmapInfoHeader.biHeight, com.sun.javafx.iio.bmp.BMPImageLoader.data, com.sun.javafx.iio.bmp.LEInputStream.in
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void BGRtoRGB(byte[] arg0, int arg1, int arg2) {
        // Байткод инструкций: 32
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.iio.ImageFrame load(int arg0, int arg1, int arg2, boolean arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 204
        // Строковые константы: "Unknown BMP bit depth"
        // Вызовы методов: java.lang.Math.abs, com.sun.javafx.iio.common.ImageTools.computeDimensions, java.lang.Integer.valueOf, com.sun.javafx.iio.ImageMetadata.<init>, com.sun.javafx.iio.bmp.BMPImageLoader.updateImageMetadata и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BMPImageLoader.bih, com.sun.javafx.iio.bmp.BitmapInfoHeader.biHeight, com.sun.javafx.iio.bmp.BitmapInfoHeader.biWidth, java.lang.Boolean.TRUE, com.sun.javafx.iio.bmp.BitmapInfoHeader.biBitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
