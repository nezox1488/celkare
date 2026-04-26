package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/TKClipboard.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TKClipboard {

    // ========== МЕТОДЫ ==========

    public abstract void setSecurityContext(java.security.AccessControlContext arg0);

    public abstract java.util.Set getContentTypes();

    public abstract boolean putContent(javafx.util.Pair[] arg0);

    public abstract java.lang.Object getContent(javafx.scene.input.DataFormat arg0);

    public abstract boolean hasContent(javafx.scene.input.DataFormat arg0);

    public abstract java.util.Set getTransferModes();

    public abstract void setDragView(javafx.scene.image.Image arg0);

    public abstract void setDragViewOffsetX(double arg0);

    public abstract void setDragViewOffsetY(double arg0);

    public abstract javafx.scene.image.Image getDragView();

    public abstract double getDragViewOffsetX();

    public abstract double getDragViewOffsetY();

}
