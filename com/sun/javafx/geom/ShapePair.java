package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/ShapePair.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class ShapePair extends com.sun.javafx.geom.Shape {

    // ========== ПОЛЯ ==========
    public static final int INCLUDES_O_NOT_I = 1;
    public static final int INCLUDES_I_NOT_O = 2;
    public static final int INCLUDES_O_AND_I = 4;
    public static final int INCLUDES_NEITHER = 8;
    public static final int TYPE_SUBTRACT = 1;
    public static final int TYPE_INTERSECT = 4;

    // ========== МЕТОДЫ ==========

    public ShapePair() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.geom.Shape.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract int getCombinationType();

    public abstract com.sun.javafx.geom.Shape getOuterShape();

    public abstract com.sun.javafx.geom.Shape getInnerShape();

}
