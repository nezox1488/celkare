package com.sun.javafx.scene.layout;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/layout/RegionHelper$RegionAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface RegionHelper$RegionAccessor {

    // ========== МЕТОДЫ ==========

    public abstract void doUpdatePeer(javafx.scene.Node arg0);

    public abstract com.sun.javafx.sg.prism.NGNode doCreatePeer(javafx.scene.Node arg0);

    public abstract javafx.geometry.Bounds doComputeLayoutBounds(javafx.scene.Node arg0);

    public abstract com.sun.javafx.geom.BaseBounds doComputeGeomBounds(javafx.scene.Node arg0, com.sun.javafx.geom.BaseBounds arg1, com.sun.javafx.geom.transform.BaseTransform arg2);

    public abstract boolean doComputeContains(javafx.scene.Node arg0, double arg1, double arg2);

    public abstract void doNotifyLayoutBoundsChanged(javafx.scene.Node arg0);

    public abstract void doPickNodeLocal(javafx.scene.Node arg0, com.sun.javafx.geom.PickRay arg1, com.sun.javafx.scene.input.PickResultChooser arg2);

}
