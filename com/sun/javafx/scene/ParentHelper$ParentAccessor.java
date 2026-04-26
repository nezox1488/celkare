package com.sun.javafx.scene;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/ParentHelper$ParentAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface ParentHelper$ParentAccessor {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.sg.prism.NGNode doCreatePeer(javafx.scene.Node arg0);

    public abstract void doUpdatePeer(javafx.scene.Node arg0);

    public abstract boolean doComputeContains(javafx.scene.Node arg0, double arg1, double arg2);

    public abstract com.sun.javafx.geom.BaseBounds doComputeGeomBounds(javafx.scene.Node arg0, com.sun.javafx.geom.BaseBounds arg1, com.sun.javafx.geom.transform.BaseTransform arg2);

    public abstract void doProcessCSS(javafx.scene.Node arg0);

    public abstract void doPickNodeLocal(javafx.scene.Node arg0, com.sun.javafx.geom.PickRay arg1, com.sun.javafx.scene.input.PickResultChooser arg2);

    public abstract boolean pickChildrenNode(javafx.scene.Parent arg0, com.sun.javafx.geom.PickRay arg1, com.sun.javafx.scene.input.PickResultChooser arg2);

    public abstract void setTraversalEngine(javafx.scene.Parent arg0, com.sun.javafx.scene.traversal.ParentTraversalEngine arg1);

    public abstract com.sun.javafx.scene.traversal.ParentTraversalEngine getTraversalEngine(javafx.scene.Parent arg0);

    public abstract java.util.List doGetAllParentStylesheets(javafx.scene.Parent arg0);

}
