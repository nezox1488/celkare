package com.sun.javafx.scene;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/CameraHelper$CameraAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface CameraHelper$CameraAccessor {

    // ========== МЕТОДЫ ==========

    public abstract void doMarkDirty(javafx.scene.Node arg0, com.sun.javafx.scene.DirtyBits arg1);

    public abstract void doUpdatePeer(javafx.scene.Node arg0);

    public abstract com.sun.javafx.geom.BaseBounds doComputeGeomBounds(javafx.scene.Node arg0, com.sun.javafx.geom.BaseBounds arg1, com.sun.javafx.geom.transform.BaseTransform arg2);

    public abstract boolean doComputeContains(javafx.scene.Node arg0, double arg1, double arg2);

    public abstract javafx.geometry.Point2D project(javafx.scene.Camera arg0, javafx.geometry.Point3D arg1);

    public abstract javafx.geometry.Point2D pickNodeXYPlane(javafx.scene.Camera arg0, javafx.scene.Node arg1, double arg2, double arg3);

    public abstract javafx.geometry.Point3D pickProjectPlane(javafx.scene.Camera arg0, double arg1, double arg2);

}
