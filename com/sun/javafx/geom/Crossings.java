package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/Crossings.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class Crossings {

    // ========== ПОЛЯ ==========
    public static final boolean debug = 0;
    int limit;
    double[] yranges;
    double xlo;
    double ylo;
    double xhi;
    double yhi;

    // ========== МЕТОДЫ ==========

    public Crossings(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.geom.Crossings.limit, com.sun.javafx.geom.Crossings.yranges, com.sun.javafx.geom.Crossings.xlo, com.sun.javafx.geom.Crossings.ylo, com.sun.javafx.geom.Crossings.xhi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final double getXLo() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Crossings.xlo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getYLo() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Crossings.ylo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getXHi() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Crossings.xhi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public final double getYHi() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Crossings.yhi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public abstract void record(double arg0, double arg1, int arg2);

    public void print() {
        // Байткод инструкций: 37
        // Строковые константы: "Crossings [", "]"
        // Вызовы методов: java.io.PrintStream.println
        // Доступ к полям: java.lang.System.out, com.sun.javafx.geom.Crossings.ylo, com.sun.javafx.geom.Crossings.yhi, com.sun.javafx.geom.Crossings.limit, com.sun.javafx.geom.Crossings.yranges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.sun.javafx.geom.Crossings.limit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract boolean covers(double arg0, double arg1);

    public static com.sun.javafx.geom.Crossings findCrossings(java.util.Vector arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 30
        // Вызовы методов: com.sun.javafx.geom.Crossings$EvenOdd.<init>, java.util.Vector.elements, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, com.sun.javafx.geom.Curve.accumulateCrossings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
