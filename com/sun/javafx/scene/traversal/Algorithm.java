package com.sun.javafx.scene.traversal;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/traversal/Algorithm.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface Algorithm {

    // ========== МЕТОДЫ ==========

    public abstract javafx.scene.Node select(javafx.scene.Node arg0, com.sun.javafx.scene.traversal.Direction arg1, com.sun.javafx.scene.traversal.TraversalContext arg2);

    public abstract javafx.scene.Node selectFirst(com.sun.javafx.scene.traversal.TraversalContext arg0);

    public abstract javafx.scene.Node selectLast(com.sun.javafx.scene.traversal.TraversalContext arg0);

}
