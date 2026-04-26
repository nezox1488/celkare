package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/Curve.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Curve {

    // ========== ПОЛЯ ==========
    public static final int INCREASING = 1;
    public static final int DECREASING = -1;
    protected int direction;
    public static final double TMIN = 0.001;

    // ========== МЕТОДЫ ==========

    public static void insertMove(java.util.Vector arg0, double arg1, double arg2) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.geom.Order0.<init>, java.util.Vector.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void insertLine(java.util.Vector arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.javafx.geom.Order1.<init>, java.util.Vector.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void insertQuad(java.util.Vector arg0, double[] arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7) {
        // Байткод инструкций: 38
        // Вызовы методов: com.sun.javafx.geom.Order2.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void insertCubic(java.util.Vector arg0, double[] arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9) {
        // Байткод инструкций: 46
        // Вызовы методов: com.sun.javafx.geom.Order3.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Curve(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.geom.Curve.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getDirection() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Curve.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final com.sun.javafx.geom.Curve getWithDirection(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.Curve.getReversedCurve
        // Доступ к полям: com.sun.javafx.geom.Curve.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double round(double arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static int orderof(double arg0, double arg1) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static long signeddiffbits(double arg0, double arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static long diffbits(double arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Math.abs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public static double prev(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double next(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Double.doubleToLongBits, java.lang.Double.longBitsToDouble
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 27
        // Строковые константы: "D", "U"
        // Вызовы методов: com.sun.javafx.geom.Curve.getOrder, com.sun.javafx.geom.Curve.getX0, com.sun.javafx.geom.Curve.round, com.sun.javafx.geom.Curve.getY0, com.sun.javafx.geom.Curve.controlPointString
        // Доступ к полям: com.sun.javafx.geom.Curve.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String controlPointString() {
        // Байткод инструкций: 2
        // Строковые константы: ""
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract int getOrder();

    public abstract double getXTop();

    public abstract double getYTop();

    public abstract double getXBot();

    public abstract double getYBot();

    public abstract double getXMin();

    public abstract double getXMax();

    public abstract double getX0();

    public abstract double getY0();

    public abstract double getX1();

    public abstract double getY1();

    public abstract double XforY(double arg0);

    public abstract double TforY(double arg0);

    public abstract double XforT(double arg0);

    public abstract double YforT(double arg0);

    public abstract double dXforT(double arg0, int arg1);

    public abstract double dYforT(double arg0, int arg1);

    public abstract double nextVertical(double arg0, double arg1);

    public int crossingsFor(double arg0, double arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: com.sun.javafx.geom.Curve.getYTop, com.sun.javafx.geom.Curve.getYBot, com.sun.javafx.geom.Curve.getXMax, com.sun.javafx.geom.Curve.getXMin, com.sun.javafx.geom.Curve.XforY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean accumulateCrossings(com.sun.javafx.geom.Crossings arg0) {
        // Байткод инструкций: 133
        // Вызовы методов: com.sun.javafx.geom.Crossings.getXHi, com.sun.javafx.geom.Curve.getXMin, com.sun.javafx.geom.Crossings.getXLo, com.sun.javafx.geom.Crossings.getYLo, com.sun.javafx.geom.Crossings.getYHi и другие...
        // Доступ к полям: com.sun.javafx.geom.Curve.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract void enlarge(com.sun.javafx.geom.RectBounds arg0);

    public com.sun.javafx.geom.Curve getSubCurve(double arg0, double arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.geom.Curve.getSubCurve
        // Доступ к полям: com.sun.javafx.geom.Curve.direction
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract com.sun.javafx.geom.Curve getReversedCurve();

    public abstract com.sun.javafx.geom.Curve getSubCurve(double arg0, double arg1, int arg2);

    public int compareTo(com.sun.javafx.geom.Curve arg0, double[] arg1) {
        // Байткод инструкций: 453
        // Числовые константы: 1.0E-14, 1.0E-300, 1.0E13, 0.1, 2.0 и еще 2
        // Вызовы методов: com.sun.javafx.geom.Curve.getYBot, java.lang.Math.min, java.io.PrintStream.println, java.lang.InternalError.<init>, com.sun.javafx.geom.Curve.getXMax и другие...
        // Доступ к полям: java.lang.System.err, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean findIntersect(com.sun.javafx.geom.Curve arg0, double[] arg1, double arg2, int arg3, int arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14, double arg15, double arg16) {
        // Байткод инструкций: 559
        // Строковые константы: "no s progress!", "no t progress!", "no t progress!" и еще 1
        // Числовые константы: 0.001, 2.0, 0.001, 2.0, 0.001 и еще 2
        // Вызовы методов: java.lang.Math.min, java.lang.Math.max, com.sun.javafx.geom.Curve.XforT, com.sun.javafx.geom.Curve.YforT, java.io.PrintStream.println и другие...
        // Доступ к полям: java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double refineTforY(double arg0, double arg1) {
        // Байткод инструкций: 45
        // Числовые константы: 2.0
        // Вызовы методов: com.sun.javafx.geom.Curve.YforT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean fairlyClose(double arg0, double arg1) {
        // Байткод инструкций: 19
        // Числовые константы: 1.0E-10
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract int getSegment(float[] arg0);

}
