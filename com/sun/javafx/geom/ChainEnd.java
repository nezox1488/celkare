package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/ChainEnd.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class ChainEnd {

    // ========== ПОЛЯ ==========
    com.sun.javafx.geom.CurveLink head;
    com.sun.javafx.geom.CurveLink tail;
    com.sun.javafx.geom.ChainEnd partner;
    int etag;

    // ========== МЕТОДЫ ==========

    public ChainEnd(com.sun.javafx.geom.CurveLink arg0, com.sun.javafx.geom.ChainEnd arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.geom.CurveLink.getEdgeTag
        // Доступ к полям: com.sun.javafx.geom.ChainEnd.head, com.sun.javafx.geom.ChainEnd.tail, com.sun.javafx.geom.ChainEnd.partner, com.sun.javafx.geom.ChainEnd.etag
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.CurveLink getChain() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.ChainEnd.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setOtherEnd(com.sun.javafx.geom.ChainEnd arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.geom.ChainEnd.partner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.javafx.geom.ChainEnd getPartner() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.geom.ChainEnd.partner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.geom.CurveLink linkTo(com.sun.javafx.geom.ChainEnd arg0) {
        // Байткод инструкций: 105
        // Строковые константы: "ChainEnd linked more than once...", "Linking chains of the same typ..."
        // Вызовы методов: java.lang.InternalError.<init>, com.sun.javafx.geom.CurveLink.setNext, com.sun.javafx.geom.CurveLink.getYTop и другие...
        // Доступ к полям: com.sun.javafx.geom.ChainEnd.etag, com.sun.javafx.geom.ChainEnd.tail, com.sun.javafx.geom.ChainEnd.head, com.sun.javafx.geom.ChainEnd.partner
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void addLink(com.sun.javafx.geom.CurveLink arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.javafx.geom.CurveLink.setNext
        // Доступ к полям: com.sun.javafx.geom.ChainEnd.etag, com.sun.javafx.geom.ChainEnd.tail, com.sun.javafx.geom.ChainEnd.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getX() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.javafx.geom.CurveLink.getXBot
        // Доступ к полям: com.sun.javafx.geom.ChainEnd.etag, com.sun.javafx.geom.ChainEnd.tail, com.sun.javafx.geom.ChainEnd.head
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
