package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/Curve.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Curve {

    // ========== ПОЛЯ ==========
    double field170;
    double field171;
    double field172;
    double field173;
    double field133;
    double field134;
    double field1;
    double field90;
    double dax;
    double day;
    double dbx;
    double dby;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    Curve() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void set(double[] arg0, int arg1) {
        // Байткод инструкций: 72
        // Вызовы методов: com.sun.marlin.Curve.set и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void set(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7) {
        // Байткод инструкций: 85
        // Числовые константы: 3.0, 3.0, 3.0, 3.0, 3.0 и еще 3
        // Доступ к полям: com.sun.marlin.Curve.ax, com.sun.marlin.Curve.ay, com.sun.marlin.Curve.bx, com.sun.marlin.Curve.by, com.sun.marlin.Curve.cx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void set(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 63
        // Числовые константы: 2.0, 2.0, 2.0, 2.0
        // Доступ к полям: com.sun.marlin.Curve.ax, com.sun.marlin.Curve.ay, com.sun.marlin.Curve.bx, com.sun.marlin.Curve.by, com.sun.marlin.Curve.cx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void set(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 45
        // Доступ к полям: com.sun.marlin.Curve.ax, com.sun.marlin.Curve.ay, com.sun.marlin.Curve.bx, com.sun.marlin.Curve.by, com.sun.marlin.Curve.cx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int dxRoots(double[] arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.marlin.Helpers.quadraticRoots
        // Доступ к полям: com.sun.marlin.Curve.dax, com.sun.marlin.Curve.dbx, com.sun.marlin.Curve.cx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int dyRoots(double[] arg0, int arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.marlin.Helpers.quadraticRoots
        // Доступ к полям: com.sun.marlin.Curve.day, com.sun.marlin.Curve.dby, com.sun.marlin.Curve.cy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int infPoints(double[] arg0, int arg1) {
        // Байткод инструкций: 45
        // Числовые константы: 2.0
        // Вызовы методов: com.sun.marlin.Helpers.quadraticRoots
        // Доступ к полям: com.sun.marlin.Curve.dax, com.sun.marlin.Curve.dby, com.sun.marlin.Curve.dbx, com.sun.marlin.Curve.day, com.sun.marlin.Curve.cy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int xPoints(double[] arg0, int arg1, double arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.marlin.Helpers.cubicRootsInAB
        // Доступ к полям: com.sun.marlin.Curve.ax, com.sun.marlin.Curve.bx, com.sun.marlin.Curve.cx, com.sun.marlin.Curve.dx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int yPoints(double[] arg0, int arg1, double arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.marlin.Helpers.cubicRootsInAB
        // Доступ к полям: com.sun.marlin.Curve.ay, com.sun.marlin.Curve.by, com.sun.marlin.Curve.cy, com.sun.marlin.Curve.dy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int perpendiculardfddf(double[] arg0, int arg1) {
        // Байткод инструкций: 89
        // Числовые константы: 2.0, 3.0, 2.0
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.marlin.Helpers.cubicRootsInAB и другие...
        // Доступ к полям: com.sun.marlin.Curve.$assertionsDisabled, com.sun.marlin.Curve.dax, com.sun.marlin.Curve.day, com.sun.marlin.Curve.dbx, com.sun.marlin.Curve.dby
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    int rootsOfROCMinusW(double[] arg0, int arg1, double arg2, double arg3) {
        // Байткод инструкций: 91
        // Вызовы методов: java.lang.AssertionError.<init>, com.sun.marlin.Curve.perpendiculardfddf, com.sun.marlin.Curve.ROCsq, com.sun.marlin.Curve.falsePositionROCsqMinusX и другие...
        // Доступ к полям: com.sun.marlin.Curve.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static double eliminateInf(double arg0) {
        // Байткод инструкций: 17
        // Числовые константы: Infinity, 1.7976931348623157E308, -Infinity, 4.9E-324
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double falsePositionROCsqMinusX(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 113
        // Вызовы методов: com.sun.marlin.Curve.ROCsq, com.sun.marlin.Curve.eliminateInf, java.lang.Math.abs, com.sun.marlin.Curve.sameSign и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private static boolean sameSign(double arg0, double arg1) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private double ROCsq(double arg0) {
        // Байткод инструкций: 84
        // Числовые константы: 2.0, 2.0
        // Доступ к полям: com.sun.marlin.Curve.dax, com.sun.marlin.Curve.dbx, com.sun.marlin.Curve.cx, com.sun.marlin.Curve.day, com.sun.marlin.Curve.dby
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
