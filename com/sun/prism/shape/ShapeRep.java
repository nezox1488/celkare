package com.sun.prism.shape;

// Декомпилировано с демаппингом из: com/sun/prism/shape/ShapeRep.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ShapeRep {

    // ========== МЕТОДЫ ==========

    public abstract boolean is3DCapable();

    public abstract void invalidate(com.sun.prism.shape.ShapeRep$InvalidationType arg0);

    public abstract void fill(com.sun.prism.Graphics arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.BaseBounds arg2);

    public abstract void draw(com.sun.prism.Graphics arg0, com.sun.javafx.geom.Shape arg1, com.sun.javafx.geom.BaseBounds arg2);

    public abstract void dispose();

}
