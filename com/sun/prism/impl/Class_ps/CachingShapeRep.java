package com.sun.prism.impl.ps;

// Декомпилировано с демаппингом из: com/sun/prism/impl/ps/CachingShapeRep.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class CachingShapeRep implements com.sun.prism.shape.ShapeRep {

    // ========== ПОЛЯ ==========
    private com.sun.prism.impl.ps.CachingShapeRepState fillState;
    private com.sun.prism.impl.ps.CachingShapeRepState drawState;

    // ========== МЕТОДЫ ==========

    public CachingShapeRep() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.sun.prism.impl.ps.CachingShapeRepState createState() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.prism.impl.ps.CachingShapeRepState.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean is3DCapable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void invalidate(com.sun.prism.shape.ShapeRep$InvalidationType arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.prism.impl.ps.CachingShapeRepState.invalidate
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRep.fillState, com.sun.prism.impl.ps.CachingShapeRep.drawState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void fill(com.sun.prism.Graphics arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.BaseBounds arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.prism.impl.ps.CachingShapeRep.createState, com.sun.prism.impl.ps.CachingShapeRepState.render
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRep.fillState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void draw(com.sun.prism.Graphics arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.BaseBounds arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.prism.impl.ps.CachingShapeRep.createState, com.sun.prism.Graphics.getStroke, com.sun.prism.impl.ps.CachingShapeRepState.render
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRep.drawState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void dispose() {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.prism.impl.ps.CachingShapeRepState.dispose
        // Доступ к полям: com.sun.prism.impl.ps.CachingShapeRep.fillState, com.sun.prism.impl.ps.CachingShapeRep.drawState
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
