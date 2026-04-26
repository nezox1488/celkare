package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/Dasher$LengthIterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Dasher$LengthIterator {

    // ========== ПОЛЯ ==========
    private final double[][] recCurveStack;
    private final boolean[] sidesRight;
    private int curveType;
    private double nextT;
    private double lenAtNextT;
    private double lastT;
    private double lenAtLastT;
    private double lenAtLastSplit;
    private double lastSegLen;
    private int recLevel;
    private boolean done;
    private final double[] curLeafCtrlPolyLengths;
    private int cachedHaveLowAcceleration;
    private final double[] nextRoots;
    private final double[] flatLeafCoefCache;

    // ========== МЕТОДЫ ==========

    Dasher$LengthIterator() {
        // Байткод инструкций: 61
        // Числовые константы: -1.0, 1.7976931348623157E308, 1.7976931348623157E308, 4.9E-324, -2147483648 и еще 1
        // Вызовы методов: java.lang.Object.<init> и другие...
        // Доступ к полям: com.sun.marlin.Dasher$LengthIterator.curLeafCtrlPolyLengths, com.sun.marlin.Dasher$LengthIterator.cachedHaveLowAcceleration, com.sun.marlin.Dasher$LengthIterator.nextRoots, com.sun.marlin.Dasher$LengthIterator.flatLeafCoefCache, com.sun.marlin.Dasher$LengthIterator.recCurveStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void initializeIterationOnCurve(double[] arg0, int arg1) {
        // Байткод инструкций: 58
        // Вызовы методов: java.lang.System.arraycopy, com.sun.marlin.Dasher$LengthIterator.goLeft и другие...
        // Доступ к полям: com.sun.marlin.Dasher$LengthIterator.recCurveStack, com.sun.marlin.Dasher$LengthIterator.curveType, com.sun.marlin.Dasher$LengthIterator.recLevel, com.sun.marlin.Dasher$LengthIterator.lastT, com.sun.marlin.Dasher$LengthIterator.lenAtLastT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean haveLowAcceleration(double arg0) {
        // Байткод инструкций: 73
        // Вызовы методов: com.sun.marlin.Helpers.within и другие...
        // Доступ к полям: com.sun.marlin.Dasher$LengthIterator.cachedHaveLowAcceleration, com.sun.marlin.Dasher$LengthIterator.curLeafCtrlPolyLengths, com.sun.marlin.Dasher$LengthIterator.curveType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    double next(double arg0) {
        // Байткод инструкций: 211
        // Числовые константы: 0.05, 3.0, 3.0, 2.0, 3.0 и еще 2
        // Вызовы методов: com.sun.marlin.Dasher$LengthIterator.goToNextLeaf, com.sun.marlin.Dasher$LengthIterator.haveLowAcceleration, com.sun.marlin.Helpers.cubicRootsInAB, java.lang.Double.isNaN и другие...
        // Доступ к полям: com.sun.marlin.Dasher$LengthIterator.lenAtLastSplit, com.sun.marlin.Dasher$LengthIterator.lenAtNextT, com.sun.marlin.Dasher$LengthIterator.done, com.sun.marlin.Dasher$LengthIterator.lastSegLen, com.sun.marlin.Dasher$LengthIterator.lenAtLastT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double totalLength() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.marlin.Dasher$LengthIterator.goToNextLeaf, com.sun.marlin.Dasher$LengthIterator.reset
        // Доступ к полям: com.sun.marlin.Dasher$LengthIterator.done, com.sun.marlin.Dasher$LengthIterator.lenAtNextT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    double lastSegLen() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.marlin.Dasher$LengthIterator.lastSegLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void goToNextLeaf() {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.System.arraycopy, com.sun.marlin.Dasher$LengthIterator.goLeft
        // Доступ к полям: com.sun.marlin.Dasher$LengthIterator.sidesRight, com.sun.marlin.Dasher$LengthIterator.recLevel, com.sun.marlin.Dasher$LengthIterator.done, com.sun.marlin.Dasher$LengthIterator.recCurveStack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void goLeft() {
        // Байткод инструкций: 81
        // Числовые константы: 1.52587890625E-5, -1.0
        // Вызовы методов: com.sun.marlin.Dasher$LengthIterator.onLeaf, com.sun.marlin.Helpers.subdivide, com.sun.marlin.Dasher$LengthIterator.goLeft и другие...
        // Доступ к полям: com.sun.marlin.Dasher$LengthIterator.nextT, com.sun.marlin.Dasher$LengthIterator.lastT, com.sun.marlin.Dasher$LengthIterator.lenAtNextT, com.sun.marlin.Dasher$LengthIterator.lenAtLastT, com.sun.marlin.Dasher$LengthIterator.recLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double onLeaf() {
        // Байткод инструкций: 91
        // Числовые константы: 2.0, -1.0
        // Вызовы методов: com.sun.marlin.Helpers.linelen и другие...
        // Доступ к полям: com.sun.marlin.Dasher$LengthIterator.recCurveStack, com.sun.marlin.Dasher$LengthIterator.recLevel, com.sun.marlin.Dasher$LengthIterator.curveType, com.sun.marlin.Dasher$LengthIterator.curLeafCtrlPolyLengths, com.sun.marlin.Dasher.CURVE_LEN_ERR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
