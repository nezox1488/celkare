package com.sun.javafx.iio.common;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/common/SmoothMinifier.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SmoothMinifier implements com.sun.javafx.iio.common.PushbroomScaler {

    // ========== ПОЛЯ ==========
    protected int sourceWidth;
    protected int sourceHeight;
    protected int numBands;
    protected int destWidth;
    protected int destHeight;
    protected double scaleY;
    protected java.nio.ByteBuffer destBuf;
    protected int boxHeight;
    protected byte[][] sourceData;
    protected int[] leftPoints;
    protected int[] rightPoints;
    protected int[] topPoints;
    protected int[] bottomPoints;
    protected int sourceLine;
    protected int sourceDataLine;
    protected int destLine;
    protected int[] tmpBuf;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    SmoothMinifier(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 199
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.wrap и другие...
        // Доступ к полям: com.sun.javafx.iio.common.SmoothMinifier.sourceWidth, com.sun.javafx.iio.common.SmoothMinifier.sourceHeight, com.sun.javafx.iio.common.SmoothMinifier.numBands, com.sun.javafx.iio.common.SmoothMinifier.destWidth, com.sun.javafx.iio.common.SmoothMinifier.destHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.ByteBuffer getDestination() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.iio.common.SmoothMinifier.destBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean putSourceScanline(byte[] arg0, int arg1) {
        // Байткод инструкций: 459
        // Строковые константы: "off < 0!", "destBuf.hasArray() == false =>..."
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.hasArray, java.lang.AssertionError.<init>, java.nio.ByteBuffer.array, java.util.Arrays.fill и другие...
        // Доступ к полям: com.sun.javafx.iio.common.SmoothMinifier.numBands, com.sun.javafx.iio.common.SmoothMinifier.sourceWidth, com.sun.javafx.iio.common.SmoothMinifier.destWidth, com.sun.javafx.iio.common.SmoothMinifier.rightPoints, com.sun.javafx.iio.common.SmoothMinifier.leftPoints
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
