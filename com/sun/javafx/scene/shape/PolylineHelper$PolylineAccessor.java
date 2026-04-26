package com.sun.javafx.scene.shape;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/shape/PolylineHelper$PolylineAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface PolylineHelper$PolylineAccessor {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.sg.prism.NGNode doCreatePeer(javafx.scene.Node arg0);

    public abstract void doUpdatePeer(javafx.scene.Node arg0);

    public abstract com.sun.javafx.geom.BaseBounds doComputeGeomBounds(javafx.scene.Node arg0, com.sun.javafx.geom.BaseBounds arg1, com.sun.javafx.geom.transform.BaseTransform arg2);

    public abstract javafx.scene.paint.Paint doCssGetFillInitialValue(javafx.scene.shape.Shape arg0);

    public abstract javafx.scene.paint.Paint doCssGetStrokeInitialValue(javafx.scene.shape.Shape arg0);

    public abstract com.sun.javafx.geom.Shape doConfigShape(javafx.scene.shape.Shape arg0);

}
