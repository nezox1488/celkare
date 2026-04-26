package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/Edge.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class Edge {

    // ========== ПОЛЯ ==========
    static final int INIT_PARTS = 4;
    static final int GROW_PARTS = 10;
    com.sun.javafx.geom.Curve curve;
    int ctag;
    int etag;
    double activey;
    int equivalence;
    private com.sun.javafx.geom.Edge lastEdge;
    private int lastResult;
    private double lastLimit;

    // ========== МЕТОДЫ ==========

    public Edge(com.sun.javafx.geom.Curve arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Edge.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Edge(com.sun.javafx.geom.Curve arg0, int arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.geom.Edge.curve, com.sun.javafx.geom.Edge.ctag, com.sun.javafx.geom.Edge.etag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.Curve getCurve() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Edge.curve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCurveTag() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Edge.ctag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getEdgeTag() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Edge.etag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setEdgeTag(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.Edge.etag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getEquivalence() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.Edge.equivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setEquivalence(int arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.Edge.equivalence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compareTo(com.sun.javafx.geom.Edge arg0, double[] arg1) {
        // Байткод инструкций: 78
        // Вызовы методов: com.sun.javafx.geom.Curve.compareTo и другие...
        // Доступ к полям: com.sun.javafx.geom.Edge.lastEdge, com.sun.javafx.geom.Edge.lastLimit, com.sun.javafx.geom.Edge.lastResult, com.sun.javafx.geom.Edge.curve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void record(double arg0, int arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.geom.Edge.activey, com.sun.javafx.geom.Edge.etag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isActiveFor(double arg0, int arg1) {
        // Байткод инструкций: 15
        // Доступ к полям: com.sun.javafx.geom.Edge.etag, com.sun.javafx.geom.Edge.activey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 28
        // Строковые константы: "L", "R", "I" и еще 2
        // Доступ к полям: com.sun.javafx.geom.Edge.curve, com.sun.javafx.geom.Edge.ctag, com.sun.javafx.geom.Edge.etag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
