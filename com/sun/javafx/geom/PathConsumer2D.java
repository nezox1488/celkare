package com.sun.javafx.geom;

// Декомпилировано с демаппингом из: com/sun/javafx/geom/PathConsumer2D.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PathConsumer2D {

    // ========== МЕТОДЫ ==========

    public abstract void moveTo(float arg0, float arg1);

    public abstract void lineTo(float arg0, float arg1);

    public abstract void quadTo(float arg0, float arg1, float arg2, float arg3);

    public abstract void curveTo(float arg0, float arg1, float arg2, float arg3, float arg4, float arg5);

    public abstract void closePath();

    public abstract void pathDone();

}
