package com.sun.javafx.embed;

// Декомпилировано с демаппингом из: com/sun/javafx/embed/EmbeddedSceneDTInterface.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface EmbeddedSceneDTInterface {

    // ========== МЕТОДЫ ==========

    public abstract javafx.scene.input.TransferMode handleDragEnter(int arg0, int arg1, int arg2, int arg3, javafx.scene.input.TransferMode arg4, com.sun.javafx.embed.EmbeddedSceneDSInterface arg5);

    public abstract void handleDragLeave();

    public abstract javafx.scene.input.TransferMode handleDragDrop(int arg0, int arg1, int arg2, int arg3, javafx.scene.input.TransferMode arg4);

    public abstract javafx.scene.input.TransferMode handleDragOver(int arg0, int arg1, int arg2, int arg3, javafx.scene.input.TransferMode arg4);

}
