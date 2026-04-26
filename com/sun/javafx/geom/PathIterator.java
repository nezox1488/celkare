package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/PathIterator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PathIterator {

    // ========== ПОЛЯ ==========
    public static final int WIND_EVEN_ODD = 0;
    public static final int WIND_NON_ZERO = 1;
    public static final int SEG_MOVETO = 0;
    public static final int SEG_LINETO = 1;
    public static final int SEG_QUADTO = 2;
    public static final int SEG_CUBICTO = 3;
    public static final int SEG_CLOSE = 4;

    // ========== МЕТОДЫ ==========

    public abstract int getWindingRule();

    public abstract boolean isDone();

    public abstract void next();

    public abstract int currentSegment(float[] arg0);

}
