package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/CurveLink.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class CurveLink {

    // ========== ПОЛЯ ==========
    com.sun.javafx.geom.Curve curve;
    double ytop;
    double ybot;
    int etag;
    com.sun.javafx.geom.CurveLink next;

    // ========== МЕТОДЫ ==========

    public CurveLink(com.sun.javafx.geom.Curve arg0, double arg1, double arg2, int arg3) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.Curve.getYTop, com.sun.javafx.geom.Curve.getYBot, java.lang.InternalError.<init>
        // Доступ к полям: com.sun.javafx.geom.CurveLink.curve, com.sun.javafx.geom.CurveLink.ytop, com.sun.javafx.geom.CurveLink.ybot, com.sun.javafx.geom.CurveLink.etag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean absorb(com.sun.javafx.geom.CurveLink arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.geom.CurveLink.absorb
        // Доступ к полям: com.sun.javafx.geom.CurveLink.curve, com.sun.javafx.geom.CurveLink.ytop, com.sun.javafx.geom.CurveLink.ybot, com.sun.javafx.geom.CurveLink.etag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean absorb(com.sun.javafx.geom.Curve arg0, double arg1, double arg2, int arg3) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.javafx.geom.Curve.getYTop, com.sun.javafx.geom.Curve.getYBot, java.lang.InternalError.<init>, java.lang.Math.min, java.lang.Math.max и другие...
        // Доступ к полям: com.sun.javafx.geom.CurveLink.curve, com.sun.javafx.geom.CurveLink.etag, com.sun.javafx.geom.CurveLink.ybot, com.sun.javafx.geom.CurveLink.ytop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 12
        // Доступ к полям: com.sun.javafx.geom.CurveLink.ytop, com.sun.javafx.geom.CurveLink.ybot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.javafx.geom.Curve getCurve() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.CurveLink.curve
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Curve getSubCurve() {
        // Байткод инструкций: 31
        // Вызовы методов: com.sun.javafx.geom.Curve.getYTop, com.sun.javafx.geom.Curve.getYBot, com.sun.javafx.geom.Curve.getWithDirection, com.sun.javafx.geom.Curve.getSubCurve
        // Доступ к полям: com.sun.javafx.geom.CurveLink.ytop, com.sun.javafx.geom.CurveLink.curve, com.sun.javafx.geom.CurveLink.ybot, com.sun.javafx.geom.CurveLink.etag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.Curve getMoveto() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.geom.CurveLink.getXTop, com.sun.javafx.geom.CurveLink.getYTop, com.sun.javafx.geom.Order0.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getXTop() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Curve.XforY
        // Доступ к полям: com.sun.javafx.geom.CurveLink.curve, com.sun.javafx.geom.CurveLink.ytop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getYTop() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.CurveLink.ytop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getXBot() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Curve.XforY
        // Доступ к полям: com.sun.javafx.geom.CurveLink.curve, com.sun.javafx.geom.CurveLink.ybot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getYBot() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.CurveLink.ybot
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getX() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.geom.Curve.XforY
        // Доступ к полям: com.sun.javafx.geom.CurveLink.curve, com.sun.javafx.geom.CurveLink.ytop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int getEdgeTag() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.CurveLink.etag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setNext(com.sun.javafx.geom.CurveLink arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.CurveLink.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.CurveLink getNext() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.CurveLink.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
