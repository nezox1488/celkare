package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/AppletWindow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface AppletWindow {

    // ========== МЕТОДЫ ==========

    public abstract void setStageOnTop(javafx.stage.Stage arg0);

    public abstract void setBackgroundColor(int arg0);

    public abstract void setForegroundColor(int arg0);

    public abstract void setVisible(boolean arg0);

    public abstract void setSize(int arg0, int arg1);

    public abstract int getWidth();

    public abstract int getHeight();

    public abstract void setPosition(int arg0, int arg1);

    public abstract int getPositionX();

    public abstract int getPositionY();

    public abstract float getPlatformScaleX();

    public abstract float getPlatformScaleY();

    public abstract int getRemoteLayerId();

    public abstract void dispatchEvent(java.util.Map arg0);

}
