package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/AreaOp.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class AreaOp {

    // ========== ПОЛЯ ==========
    public static final int CTAG_LEFT = 0;
    public static final int CTAG_RIGHT = 1;
    public static final int ETAG_IGNORE = 0;
    public static final int ETAG_ENTER = 1;
    public static final int ETAG_EXIT = -1;
    public static final int RSTAG_INSIDE = 1;
    public static final int RSTAG_OUTSIDE = -1;
    private static java.util.Comparator YXTopComparator;
    private static final com.sun.javafx.geom.CurveLink[] EmptyLinkList;
    private static final com.sun.javafx.geom.ChainEnd[] EmptyChainList;

    // ========== МЕТОДЫ ==========

    private AreaOp() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void newRow();

    public abstract int classify(com.sun.javafx.geom.Edge arg0);

    public abstract int getState();

    public java.util.Vector calculate(java.util.Vector arg0, java.util.Vector arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.util.Vector.<init>, com.sun.javafx.geom.AreaOp.addEdges, com.sun.javafx.geom.AreaOp.pruneEdges
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static void addEdges(java.util.Vector arg0, java.util.Vector arg1, int arg2) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Vector.elements, java.util.Enumeration.hasMoreElements, java.util.Enumeration.nextElement, com.sun.javafx.geom.Curve.getOrder, com.sun.javafx.geom.Edge.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Vector pruneEdges(java.util.Vector arg0) {
        // Байткод инструкций: 510
        // Строковые константы: "Still inside at end of active ...", "no more curves"
        // Вызовы методов: java.util.Vector.size, java.util.Vector.toArray, java.util.Arrays.sort, java.util.Vector.<init>, com.sun.javafx.geom.Edge.getCurve и другие...
        // Доступ к полям: com.sun.javafx.geom.AreaOp.YXTopComparator, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void finalizeSubCurves(java.util.Vector arg0, java.util.Vector arg1) {
        // Байткод инструкций: 57
        // Строковые константы: "Odd number of chains!"
        // Вызовы методов: java.util.Vector.size, java.lang.InternalError.<init>, java.util.Vector.toArray, com.sun.javafx.geom.ChainEnd.linkTo, java.util.Vector.add и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void resolveLinks(java.util.Vector arg0, java.util.Vector arg1, java.util.Vector arg2) {
        // Байткод инструкций: 289
        // Строковые константы: "Odd number of new curves!", "Odd number of chains!", "Odd number of chains!"
        // Вызовы методов: java.util.Vector.size, java.lang.InternalError.<init>, java.util.Vector.toArray, java.util.Vector.clear, com.sun.javafx.geom.ChainEnd.getX и другие...
        // Доступ к полям: com.sun.javafx.geom.AreaOp.EmptyLinkList, com.sun.javafx.geom.AreaOp.EmptyChainList, java.lang.System.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean obstructs(double arg0, double arg1, int arg2) {
        // Байткод инструкций: 24
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int lambda$static$0(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: com.sun.javafx.geom.Edge.getCurve, com.sun.javafx.geom.Curve.getYTop, com.sun.javafx.geom.Curve.getXTop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
