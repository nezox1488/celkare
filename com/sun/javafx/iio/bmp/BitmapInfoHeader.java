package com.sun.javafx.iio.bmp;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/bmp/BitmapInfoHeader.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class BitmapInfoHeader {

    // ========== ПОЛЯ ==========
    static final int BIH_SIZE = 40;
    static final int BIH4_SIZE = 108;
    static final int BIH5_SIZE = 124;
    static final int BI_RGB = 0;
    static final int BI_RLE8 = 1;
    static final int BI_RLE4 = 2;
    static final int BI_BITFIELDS = 3;
    static final int BI_JPEG = 4;
    static final int BI_PNG = 5;
    final int biSize;
    final int biWidth;
    final int biHeight;
    final short biPlanes;
    final short biBitCount;
    final int biCompression;
    final int biSizeImage;
    final int biXPelsPerMeter;
    final int biYPelsPerMeter;
    final int biClrUsed;
    final int biClrImportant;

    // ========== МЕТОДЫ ==========

    BitmapInfoHeader(com.sun.javafx.iio.bmp.LEInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 76
        // Строковые константы: "BitmapInfoHeader is corrupt"
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.iio.bmp.LEInputStream.readInt, com.sun.javafx.iio.bmp.LEInputStream.readShort, com.sun.javafx.iio.bmp.LEInputStream.skipBytes, java.io.IOException.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BitmapInfoHeader.biSize, com.sun.javafx.iio.bmp.BitmapInfoHeader.biWidth, com.sun.javafx.iio.bmp.BitmapInfoHeader.biHeight, com.sun.javafx.iio.bmp.BitmapInfoHeader.biPlanes, com.sun.javafx.iio.bmp.BitmapInfoHeader.biBitCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void validate() throws java.io.IOException {
        // Байткод инструкций: 66
        // Строковые константы: "Unsupported BMP image: Embedde...", "Invalid BMP image: Only 4 bpp ...", "Invalid BMP image: Only 8 bpp ..." и еще 2
        // Вызовы методов: java.io.IOException.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.bmp.BitmapInfoHeader.biBitCount, com.sun.javafx.iio.bmp.BitmapInfoHeader.biCompression
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
