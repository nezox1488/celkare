package com.sun.javafx.scene;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/SubSceneHelper$SubSceneAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface SubSceneHelper$SubSceneAccessor {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.sg.prism.NGNode doCreatePeer(javafx.scene.Node arg0);

    public abstract void doUpdatePeer(javafx.scene.Node arg0);

    public abstract com.sun.javafx.geom.BaseBounds doComputeGeomBounds(javafx.scene.Node arg0, com.sun.javafx.geom.BaseBounds arg1, com.sun.javafx.geom.transform.BaseTransform arg2);

    public abstract boolean doComputeContains(javafx.scene.Node arg0, double arg1, double arg2);

    public abstract void doProcessCSS(javafx.scene.Node arg0);

    public abstract void doPickNodeLocal(javafx.scene.Node arg0, com.sun.javafx.geom.PickRay arg1, com.sun.javafx.scene.input.PickResultChooser arg2);

    public abstract boolean isDepthBuffer(javafx.scene.SubScene arg0);

    public abstract javafx.scene.Camera getEffectiveCamera(javafx.scene.SubScene arg0);

}
