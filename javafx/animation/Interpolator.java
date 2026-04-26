package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/Interpolator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Interpolator {

    // ========== ПОЛЯ ==========
    private static final double EPSILON = 1.0E-12;
    public static final javafx.animation.Interpolator DISCRETE;
    public static final javafx.animation.Interpolator LINEAR;
    public static final javafx.animation.Interpolator EASE_BOTH;
    public static final javafx.animation.Interpolator EASE_IN;
    public static final javafx.animation.Interpolator EASE_OUT;

    // ========== МЕТОДЫ ==========

    protected Interpolator() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static javafx.animation.Interpolator SPLINE(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.animation.SplineInterpolator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.animation.Interpolator TANGENT(javafx.util.Duration arg0, double arg1, javafx.util.Duration arg2, double arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.scenario.animation.NumberTangentInterpolator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static javafx.animation.Interpolator TANGENT(javafx.util.Duration arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.scenario.animation.NumberTangentInterpolator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object interpolate(java.lang.Object arg0, java.lang.Object arg1, double arg2) {
        // Байткод инструкций: 92
        // Вызовы методов: java.lang.Number.doubleValue, javafx.animation.Interpolator.curve, java.lang.Double.valueOf, java.lang.Float.valueOf, java.lang.Math.round и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean interpolate(boolean arg0, boolean arg1, double arg2) {
        // Байткод инструкций: 15
        // Числовые константы: 1.0E-12
        // Вызовы методов: javafx.animation.Interpolator.curve, java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double interpolate(double arg0, double arg1, double arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.animation.Interpolator.curve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int interpolate(int arg0, int arg1, double arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: javafx.animation.Interpolator.curve, java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long interpolate(long arg0, long arg1, double arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.animation.Interpolator.curve, java.lang.Math.round
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static double clamp(double arg0) {
        // Байткод инструкций: 17
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    protected abstract double curve(double arg0);

}
