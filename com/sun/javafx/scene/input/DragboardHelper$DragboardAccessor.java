package com.sun.javafx.scene.input;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/input/DragboardHelper$DragboardAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface DragboardHelper$DragboardAccessor {

    // ========== МЕТОДЫ ==========

    public abstract void setDataAccessRestriction(javafx.scene.input.Dragboard arg0, boolean arg1);

    public abstract com.sun.javafx.tk.TKClipboard getPeer(javafx.scene.input.Dragboard arg0);

    public abstract javafx.scene.input.Dragboard createDragboard(com.sun.javafx.tk.TKClipboard arg0);

}
