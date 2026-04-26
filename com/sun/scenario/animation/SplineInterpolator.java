package com.sun.scenario.animation;

// Декомпилировано с демаппингом из: com/sun/scenario/animation/SplineInterpolator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class SplineInterpolator extends javafx.animation.Interpolator {

    // ========== ПОЛЯ ==========
    private final double field43;
    private final double field44;
    private final double field93;
    private final double field94;
    private final boolean isCurveLinear;
    private static final int SAMPLE_SIZE = 16;
    private static final double SAMPLE_INCREMENT = 0.0625;
    private final double[] xSamples;

    // ========== МЕТОДЫ ==========

    public SplineInterpolator(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 103
        // Строковые константы: "Control point coordinates must..."
        // Числовые константы: 0.0625
        // Вызовы методов: javafx.animation.Interpolator.<init>, java.lang.IllegalArgumentException.<init>, com.sun.scenario.animation.SplineInterpolator.eval и другие...
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.xSamples, com.sun.scenario.animation.SplineInterpolator.x1, com.sun.scenario.animation.SplineInterpolator.y1, com.sun.scenario.animation.SplineInterpolator.x2, com.sun.scenario.animation.SplineInterpolator.y2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getX1() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.x1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getY1() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.y1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getX2() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getY2() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.y2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int hashCode() {
        // Байткод инструкций: 64
        // Вызовы методов: java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.x1, com.sun.scenario.animation.SplineInterpolator.y1, com.sun.scenario.animation.SplineInterpolator.x2, com.sun.scenario.animation.SplineInterpolator.y2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 62
        // Вызовы методов: java.lang.Object.getClass, java.lang.Double.doubleToLongBits и другие...
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.x1, com.sun.scenario.animation.SplineInterpolator.y1, com.sun.scenario.animation.SplineInterpolator.x2, com.sun.scenario.animation.SplineInterpolator.y2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double curve(double arg0) {
        // Байткод инструкций: 40
        // Строковые константы: "x must be in range [0,1]"
        // Вызовы методов: java.lang.IllegalArgumentException.<init>, com.sun.scenario.animation.SplineInterpolator.findTForX, com.sun.scenario.animation.SplineInterpolator.eval
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.isCurveLinear, com.sun.scenario.animation.SplineInterpolator.y1, com.sun.scenario.animation.SplineInterpolator.y2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double eval(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 22
        // Числовые константы: 3.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double evalDerivative(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 28
        // Числовые константы: 3.0, 2.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getInitialGuessForT(double arg0) {
        // Байткод инструкций: 61
        // Числовые константы: 0.0625, 0.0625
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.xSamples
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double findTForX(double arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.sun.scenario.animation.SplineInterpolator.getInitialGuessForT, com.sun.scenario.animation.SplineInterpolator.eval, com.sun.scenario.animation.SplineInterpolator.evalDerivative и другие...
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.x1, com.sun.scenario.animation.SplineInterpolator.x2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.scenario.animation.SplineInterpolator.x1, com.sun.scenario.animation.SplineInterpolator.y1, com.sun.scenario.animation.SplineInterpolator.x2, com.sun.scenario.animation.SplineInterpolator.y2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
