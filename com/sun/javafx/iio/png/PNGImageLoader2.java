package com.sun.javafx.iio.png;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/png/PNGImageLoader2.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class PNGImageLoader2 extends com.sun.javafx.iio.common.ImageLoaderImpl {

    // ========== ПОЛЯ ==========
    static final byte[] FILE_SIG;
    static final int IHDR_TYPE = 1229472850;
    static final int PLTE_TYPE = 1347179589;
    static final int IDAT_TYPE = 1229209940;
    static final int IEND_TYPE = 1229278788;
    static final int tRNS_TYPE = 1951551059;
    static final int PNG_COLOR_GRAY = 0;
    static final int PNG_COLOR_RGB = 2;
    static final int PNG_COLOR_PALETTE = 3;
    static final int PNG_COLOR_GRAY_ALPHA = 4;
    static final int PNG_COLOR_RGB_ALPHA = 6;
    static final int[] numBandsPerColorType;
    static final int PNG_FILTER_NONE = 0;
    static final int PNG_FILTER_SUB = 1;
    static final int PNG_FILTER_UP = 2;
    static final int PNG_FILTER_AVERAGE = 3;
    static final int PNG_FILTER_PAETH = 4;
    private final java.io.DataInputStream stream;
    private int width;
    private int height;
    private int bitDepth;
    private int colorType;
    private boolean isInterlaced;
    private boolean tRNS_present;
    private boolean tRNS_GRAY_RGB;
    private int trnsR;
    private int trnsG;
    private int trnsB;
    private byte[][] palette;
    private static final int[] starting_y;
    private static final int[] starting_x;
    private static final int[] increment_y;
    private static final int[] increment_x;

    // ========== МЕТОДЫ ==========

    public PNGImageLoader2(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 33
        // Строковые константы: "Bad PNG signature!"
        // Вызовы методов: com.sun.javafx.iio.png.PNGDescriptor.getInstance, com.sun.javafx.iio.common.ImageLoaderImpl.<init>, java.io.DataInputStream.<init>, com.sun.javafx.iio.png.PNGImageLoader2.readBytes, java.util.Arrays.equals
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.tRNS_present, com.sun.javafx.iio.png.PNGImageLoader2.tRNS_GRAY_RGB, com.sun.javafx.iio.png.PNGImageLoader2.stream, com.sun.javafx.iio.png.PNGImageLoader2.FILE_SIG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readHeader() throws java.io.IOException {
        // Байткод инструкций: 178
        // Строковые константы: "Bad PNG header!", "Bad PNG image size!", "Bad PNG bit depth" и еще 5
        // Числовые константы: 1229472850
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.readChunk, java.io.IOException.<init>, java.io.DataInputStream.readInt, java.io.DataInputStream.readByte и другие...
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.stream, com.sun.javafx.iio.png.PNGImageLoader2.width, com.sun.javafx.iio.png.PNGImageLoader2.height, com.sun.javafx.iio.png.PNGImageLoader2.bitDepth, com.sun.javafx.iio.png.PNGImageLoader2.colorType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int[] readChunk() throws java.io.IOException {
        // Байткод инструкций: 15
        // Вызовы методов: java.io.DataInputStream.readInt
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private byte[] readBytes(byte[] arg0) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.readBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private byte[] readBytes(byte[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 8
        // Вызовы методов: java.io.DataInputStream.readFully
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void skip(int arg0) throws java.io.IOException {
        // Байткод инструкций: 12
        // Вызовы методов: java.io.DataInputStream.skipBytes, java.io.EOFException.<init>
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readPaletteChunk(int arg0) throws java.io.IOException {
        // Байткод инструкций: 59
        // Строковые константы: "PLTE chunk contains too many e..."
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.emitWarning, com.sun.javafx.iio.png.PNGImageLoader2.readBytes и другие...
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.bitDepth, com.sun.javafx.iio.png.PNGImageLoader2.palette
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void parsePaletteChunk(int arg0) throws java.io.IOException {
        // Байткод инструкций: 28
        // Строковые константы: "A PNG image may not contain mo...", "A PNG gray or gray alpha image..."
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.emitWarning, com.sun.javafx.iio.png.PNGImageLoader2.skip, com.sun.javafx.iio.png.PNGImageLoader2.readPaletteChunk
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.palette, com.sun.javafx.iio.png.PNGImageLoader2.colorType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean readPaletteTransparency(int arg0) throws java.io.IOException {
        // Байткод инструкций: 79
        // Строковые константы: "tRNS chunk without prior PLTE ..."
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.emitWarning, com.sun.javafx.iio.png.PNGImageLoader2.skip, java.lang.System.arraycopy, com.sun.javafx.iio.png.PNGImageLoader2.readBytes и другие...
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.palette
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean readGrayTransparency(int arg0) throws java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.DataInputStream.readShort
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.stream, com.sun.javafx.iio.png.PNGImageLoader2.trnsG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean readRgbTransparency(int arg0) throws java.io.IOException {
        // Байткод инструкций: 23
        // Вызовы методов: java.io.DataInputStream.readShort
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.stream, com.sun.javafx.iio.png.PNGImageLoader2.trnsR, com.sun.javafx.iio.png.PNGImageLoader2.trnsG, com.sun.javafx.iio.png.PNGImageLoader2.trnsB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void parseTransparencyChunk(int arg0) throws java.io.IOException {
        // Байткод инструкций: 39
        // Строковые константы: "TransparencyChunk may not pres..."
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.readPaletteTransparency, com.sun.javafx.iio.png.PNGImageLoader2.readGrayTransparency, com.sun.javafx.iio.png.PNGImageLoader2.readRgbTransparency, com.sun.javafx.iio.png.PNGImageLoader2.emitWarning, com.sun.javafx.iio.png.PNGImageLoader2.skip
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.colorType, com.sun.javafx.iio.png.PNGImageLoader2.tRNS_present, com.sun.javafx.iio.png.PNGImageLoader2.tRNS_GRAY_RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int parsePngMeta() throws java.io.IOException {
        // Байткод инструкций: 52
        // Строковые константы: "Invalid chunk length"
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.readChunk, java.io.IOException.<init>, com.sun.javafx.iio.png.PNGImageLoader2.parsePaletteChunk, com.sun.javafx.iio.png.PNGImageLoader2.parseTransparencyChunk, com.sun.javafx.iio.png.PNGImageLoader2.skip и другие...
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void dispose() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.iio.ImageStorage$ImageType getType() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.colorType, com.sun.javafx.iio.png.PNGImageLoader2.tRNS_present, com.sun.javafx.iio.ImageStorage$ImageType.GRAY_ALPHA, com.sun.javafx.iio.ImageStorage$ImageType.GRAY, com.sun.javafx.iio.ImageStorage$ImageType.RGBA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doSubFilter(byte[] arg0, int arg1) {
        // Байткод инструкций: 26
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doUpFilter(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doAvrgFilter(byte[] arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 60
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int paethPr(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void doPaethFilter(byte[] arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 61
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.paethPr и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void doFilter(byte[] arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.doSubFilter, com.sun.javafx.iio.png.PNGImageLoader2.doUpFilter, com.sun.javafx.iio.png.PNGImageLoader2.doAvrgFilter, com.sun.javafx.iio.png.PNGImageLoader2.doPaethFilter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void downsample16to8trns_gray(byte[] arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 68
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.trnsG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void downsample16to8trns_rgb(byte[] arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 138
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.trnsR, com.sun.javafx.iio.png.PNGImageLoader2.trnsG, com.sun.javafx.iio.png.PNGImageLoader2.trnsB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void downsample16to8_plain(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 53
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void downsample16to8(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 35
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.downsample16to8_plain, com.sun.javafx.iio.png.PNGImageLoader2.downsample16to8trns_gray, com.sun.javafx.iio.png.PNGImageLoader2.downsample16to8trns_rgb
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.tRNS_GRAY_RGB, com.sun.javafx.iio.png.PNGImageLoader2.colorType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void copyTrns_gray(byte[] arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 46
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.trnsG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void copyTrns_rgb(byte[] arg0, byte[] arg1, int arg2, int arg3) {
        // Байткод инструкций: 94
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.trnsR, com.sun.javafx.iio.png.PNGImageLoader2.trnsG, com.sun.javafx.iio.png.PNGImageLoader2.trnsB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void copy_plain(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 45
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void copy(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 47
        // Вызовы методов: java.lang.System.arraycopy, com.sun.javafx.iio.png.PNGImageLoader2.copy_plain, com.sun.javafx.iio.png.PNGImageLoader2.copyTrns_gray, com.sun.javafx.iio.png.PNGImageLoader2.copyTrns_rgb
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.tRNS_GRAY_RGB, com.sun.javafx.iio.png.PNGImageLoader2.colorType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void upsampleTo8Palette(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 80
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.bitDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void upsampleTo8Gray(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 90
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.bitDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void upsampleTo8GrayTrns(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 110
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.bitDepth, com.sun.javafx.iio.png.PNGImageLoader2.trnsG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void upsampleTo8(byte[] arg0, byte[] arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.upsampleTo8Palette, com.sun.javafx.iio.png.PNGImageLoader2.upsampleTo8Gray, com.sun.javafx.iio.png.PNGImageLoader2.upsampleTo8GrayTrns
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.colorType, com.sun.javafx.iio.png.PNGImageLoader2.tRNS_GRAY_RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int mipSize(int arg0, int arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int mipPos(int arg0, int arg1, int[] arg2, int[] arg3) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void loadMip(byte[] arg0, java.io.InputStream arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 142
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.mipSize, com.sun.javafx.iio.png.PNGImageLoader2.bpp, com.sun.javafx.iio.png.PNGImageLoader2.bytesPerColor, java.io.InputStream.read, java.io.EOFException.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.width, com.sun.javafx.iio.png.PNGImageLoader2.starting_x, com.sun.javafx.iio.png.PNGImageLoader2.increment_x, com.sun.javafx.iio.png.PNGImageLoader2.height, com.sun.javafx.iio.png.PNGImageLoader2.starting_y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void load(byte[] arg0, java.io.InputStream arg1) throws java.io.IOException {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.loadMip
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.isInterlaced, com.sun.javafx.iio.png.PNGImageLoader2.width, com.sun.javafx.iio.png.PNGImageLoader2.starting_x, com.sun.javafx.iio.png.PNGImageLoader2.height, com.sun.javafx.iio.png.PNGImageLoader2.starting_y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.sun.javafx.iio.ImageFrame decodePalette(byte[] arg0, com.sun.javafx.iio.ImageMetadata arg1) {
        // Байткод инструкций: 168
        // Вызовы методов: java.nio.ByteBuffer.wrap, com.sun.javafx.iio.ImageFrame.<init> и другие...
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.tRNS_present, com.sun.javafx.iio.png.PNGImageLoader2.width, com.sun.javafx.iio.png.PNGImageLoader2.height, com.sun.javafx.iio.png.PNGImageLoader2.palette, com.sun.javafx.iio.ImageStorage$ImageType.RGBA
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int bpp() {
        // Байткод инструкций: 14
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.numBandsPerColorType, com.sun.javafx.iio.png.PNGImageLoader2.colorType, com.sun.javafx.iio.png.PNGImageLoader2.tRNS_GRAY_RGB
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int bytesPerColor() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.bitDepth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.sun.javafx.iio.ImageFrame load(int arg0, int arg1, int arg2, boolean arg3, boolean arg4) throws java.io.IOException {
        // Байткод инструкций: 162
        // Строковые константы: "No image data in PNG"
        // Вызовы методов: com.sun.javafx.iio.png.PNGImageLoader2.parsePngMeta, com.sun.javafx.iio.png.PNGImageLoader2.emitWarning, com.sun.javafx.iio.common.ImageTools.computeDimensions, java.lang.Boolean.valueOf, java.lang.Integer.valueOf и другие...
        // Доступ к полям: com.sun.javafx.iio.png.PNGImageLoader2.width, com.sun.javafx.iio.png.PNGImageLoader2.height, com.sun.javafx.iio.png.PNGImageLoader2.stream, com.sun.javafx.iio.png.PNGImageLoader2.colorType, com.sun.javafx.iio.png.PNGImageLoader2.palette
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
