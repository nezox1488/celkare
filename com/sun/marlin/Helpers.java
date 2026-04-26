package com.sun.marlin;

// Декомпилировано с демаппингом из: com/sun/marlin/Helpers.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Helpers implements com.sun.marlin.MarlinConst {

    // ========== МЕТОДЫ ==========

    private Helpers() {
        // Байткод инструкций: 7
        // Строковые константы: "This is a non instantiable cla..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.Error.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static boolean within(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 19
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static double evalCubic(double arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 14
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double evalQuad(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 10
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static int quadraticRoots(double arg0, double arg1, double arg2, double[] arg3, int arg4) {
        // Байткод инструкций: 114
        // Числовые константы: 4.0, 2.0, 2.0, 2.0, 2.0 и еще 1
        // Вызовы методов: java.lang.Math.sqrt и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int cubicRootsInAB(double arg0, double arg1, double arg2, double arg3, double[] arg4, int arg5, double arg6, double arg7) {
        // Байткод инструкций: 189
        // Числовые константы: 0.3333333333333333, 0.3333333333333333, -0.3333333333333333, 0.5, 0.07407407407407407 и еще 6
        // Вызовы методов: com.sun.marlin.Helpers.quadraticRoots, com.sun.marlin.Helpers.filterOutNotInAB, java.lang.Math.sqrt, java.lang.Math.acos, java.lang.Math.cos и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int filterOutNotInAB(double[] arg0, int arg1, int arg2, double arg3, double arg4) {
        // Байткод инструкций: 37
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static double fastLineLen(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double linelen(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Math.sqrt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double fastQuadLen(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double quadlen(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5) {
        // Байткод инструкций: 20
        // Числовые константы: 2.0
        // Вызовы методов: com.sun.marlin.Helpers.linelen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double fastCurvelen(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7) {
        // Байткод инструкций: 42
        // Вызовы методов: java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static double curvelen(double arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7) {
        // Байткод инструкций: 26
        // Числовые константы: 2.0
        // Вызовы методов: com.sun.marlin.Helpers.linelen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    static int findSubdivPoints(com.sun.marlin.Curve arg0, double[] arg1, double[] arg2, int arg3, double arg4) {
        // Байткод инструкций: 217
        // Числовые константы: 1.0E-4, 1.0E-4, 0.9999
        // Вызовы методов: java.lang.Math.sqrt, com.sun.marlin.Curve.set, com.sun.marlin.Curve.dxRoots, com.sun.marlin.Curve.dyRoots, com.sun.marlin.Curve.infPoints и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int findClipPoints(com.sun.marlin.Curve arg0, double[] arg1, double[] arg2, int arg3, int arg4, double[] arg5) {
        // Байткод инструкций: 71
        // Вызовы методов: com.sun.marlin.Curve.set, com.sun.marlin.Curve.xPoints, com.sun.marlin.Curve.yPoints, com.sun.marlin.Helpers.isort и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static void subdivide(double[] arg0, double[] arg1, double[] arg2, int arg3) {
        // Байткод инструкций: 20
        // Строковые константы: "Unsupported curve type"
        // Вызовы методов: com.sun.marlin.Helpers.subdivideCubic, com.sun.marlin.Helpers.subdivideQuad, java.lang.InternalError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void isort(double[] arg0, int arg1) {
        // Байткод инструкций: 44
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void subdivideCubic(double[] arg0, double[] arg1, double[] arg2) {
        // Байткод инструкций: 169
        // Числовые константы: 2.0, 2.0, 2.0, 2.0, 2.0 и еще 7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void subdivideCubicAt(double arg0, double[] arg1, int arg2, double[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 235
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void subdivideQuad(double[] arg0, double[] arg1, double[] arg2) {
        // Байткод инструкций: 109
        // Числовые константы: 2.0, 2.0, 2.0, 2.0, 2.0 и еще 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void subdivideQuadAt(double arg0, double[] arg1, int arg2, double[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 151
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void subdivideLineAt(double arg0, double[] arg1, int arg2, double[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 83
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void subdivideAt(double arg0, double[] arg1, int arg2, double[] arg3, int arg4, int arg5) {
        // Байткод инструкций: 39
        // Вызовы методов: com.sun.marlin.Helpers.subdivideCubicAt, com.sun.marlin.Helpers.subdivideLineAt, com.sun.marlin.Helpers.subdivideQuadAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static int outcode(double arg0, double arg1, double[] arg2) {
        // Байткод инструкций: 48
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
