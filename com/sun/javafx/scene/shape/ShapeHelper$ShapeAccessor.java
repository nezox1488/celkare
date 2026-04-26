package com.sun.javafx.scene.shape;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/shape/ShapeHelper$ShapeAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ShapeHelper$ShapeAccessor {

    // ========== МЕТОДЫ ==========

    public abstract void doUpdatePeer(javafx.scene.Node arg0);

    public abstract void doMarkDirty(javafx.scene.Node arg0, com.sun.javafx.scene.DirtyBits arg1);

    public abstract com.sun.javafx.geom.BaseBounds doComputeGeomBounds(javafx.scene.Node arg0, com.sun.javafx.geom.BaseBounds arg1, com.sun.javafx.geom.transform.BaseTransform arg2);

    public abstract boolean doComputeContains(javafx.scene.Node arg0, double arg1, double arg2);

    public abstract javafx.scene.paint.Paint doCssGetFillInitialValue(javafx.scene.shape.Shape arg0);

    public abstract javafx.scene.paint.Paint doCssGetStrokeInitialValue(javafx.scene.shape.Shape arg0);

    public abstract com.sun.javafx.sg.prism.NGShape$Mode getMode(javafx.scene.shape.Shape arg0);

    public abstract void setMode(javafx.scene.shape.Shape arg0, com.sun.javafx.sg.prism.NGShape$Mode arg1);

    public abstract void setShapeChangeListener(javafx.scene.shape.Shape arg0, java.lang.Runnable arg1);

}
