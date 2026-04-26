package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/TraversalContext.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TraversalContext {

    // ========== МЕТОДЫ ==========

    public abstract java.util.List getAllTargetNodes();

    public abstract javafx.geometry.Bounds getSceneLayoutBounds(javafx.scene.Node arg0);

    public abstract javafx.scene.Parent getRoot();

    public abstract javafx.scene.Node selectFirstInParent(javafx.scene.Parent arg0);

    public abstract javafx.scene.Node selectLastInParent(javafx.scene.Parent arg0);

    public abstract javafx.scene.Node selectInSubtree(javafx.scene.Parent arg0, javafx.scene.Node arg1, com.sun.javafx.scene.traversal.Direction arg2);

}
