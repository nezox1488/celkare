package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/TKDropTargetListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TKDropTargetListener {

    // ========== МЕТОДЫ ==========

    public abstract javafx.scene.input.TransferMode dragEnter(double arg0, double arg1, double arg2, double arg3, javafx.scene.input.TransferMode arg4, com.sun.javafx.tk.TKClipboard arg5);

    public abstract javafx.scene.input.TransferMode dragOver(double arg0, double arg1, double arg2, double arg3, javafx.scene.input.TransferMode arg4);

    public abstract void dragExit(double arg0, double arg1, double arg2, double arg3);

    public abstract javafx.scene.input.TransferMode drop(double arg0, double arg1, double arg2, double arg3, javafx.scene.input.TransferMode arg4);

}
