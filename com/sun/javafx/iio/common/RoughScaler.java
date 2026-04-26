package com.sun.javafx.iio.common;

// Декомпилировано с демаппингом из: com/sun/javafx/iio/common/RoughScaler.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class RoughScaler implements com.sun.javafx.iio.common.PushbroomScaler {

    // ========== ПОЛЯ ==========
    protected int numBands;
    protected int destWidth;
    protected int destHeight;
    protected double scaleY;
    protected java.nio.ByteBuffer destBuf;
    protected int[] colPositions;
    protected int sourceLine;
    protected int nextSourceLine;
    protected int destLine;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public RoughScaler(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 91
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.wrap и другие...
        // Доступ к полям: com.sun.javafx.iio.common.RoughScaler.numBands, com.sun.javafx.iio.common.RoughScaler.destWidth, com.sun.javafx.iio.common.RoughScaler.destHeight, com.sun.javafx.iio.common.RoughScaler.destBuf, com.sun.javafx.iio.common.RoughScaler.scaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.nio.ByteBuffer getDestination() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.iio.common.RoughScaler.destBuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean putSourceScanline(byte[] arg0, int arg1) {
        // Байткод инструкций: 148
        // Строковые константы: "off < 0!", "destBuf.hasArray() == false =>..."
        // Числовые константы: 0.5, 0.5
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, java.nio.ByteBuffer.hasArray, java.lang.AssertionError.<init>, java.nio.ByteBuffer.array, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.sun.javafx.iio.common.RoughScaler.destLine, com.sun.javafx.iio.common.RoughScaler.destHeight, com.sun.javafx.iio.common.RoughScaler.sourceLine, com.sun.javafx.iio.common.RoughScaler.nextSourceLine, com.sun.javafx.iio.common.RoughScaler.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
