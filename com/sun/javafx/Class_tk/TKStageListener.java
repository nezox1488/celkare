package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/TKStageListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TKStageListener {

    // ========== МЕТОДЫ ==========

    public abstract void changedLocation(float arg0, float arg1);

    public abstract void changedSize(float arg0, float arg1);

    public abstract void changedScale(float arg0, float arg1);

    public abstract void changedFocused(boolean arg0, com.sun.javafx.tk.FocusCause arg1);

    public abstract void changedIconified(boolean arg0);

    public abstract void changedMaximized(boolean arg0);

    public abstract void changedAlwaysOnTop(boolean arg0);

    public abstract void changedResizable(boolean arg0);

    public abstract void changedFullscreen(boolean arg0);

    public abstract void changedScreen(java.lang.Object arg0, java.lang.Object arg1);

    public abstract void closing();

    public abstract void closed();

    public abstract void focusUngrab();

}
