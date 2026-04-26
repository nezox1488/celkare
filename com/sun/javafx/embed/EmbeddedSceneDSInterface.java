package com.sun.javafx.embed;

// Декомпилировано с демаппингом из: com/sun/javafx/embed/EmbeddedSceneDSInterface.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface EmbeddedSceneDSInterface {

    // ========== МЕТОДЫ ==========

    public abstract java.util.Set getSupportedActions();

    public abstract java.lang.Object getData(java.lang.String arg0);

    public abstract java.lang.String[] getMimeTypes();

    public abstract boolean isMimeTypeAvailable(java.lang.String arg0);

    public abstract void dragDropEnd(javafx.scene.input.TransferMode arg0);

}
