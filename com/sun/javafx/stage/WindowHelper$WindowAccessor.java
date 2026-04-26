package com.sun.javafx.stage;

// Декомпилировано с демаппингом из: com/sun/javafx/stage/WindowHelper$WindowAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface WindowHelper$WindowAccessor {

    // ========== МЕТОДЫ ==========

    public abstract com.sun.javafx.stage.WindowHelper getHelper(javafx.stage.Window arg0);

    public abstract void setHelper(javafx.stage.Window arg0, com.sun.javafx.stage.WindowHelper arg1);

    public abstract void doVisibleChanging(javafx.stage.Window arg0, boolean arg1);

    public abstract void doVisibleChanged(javafx.stage.Window arg0, boolean arg1);

    public abstract com.sun.javafx.tk.TKStage getPeer(javafx.stage.Window arg0);

    public abstract void setPeer(javafx.stage.Window arg0, com.sun.javafx.tk.TKStage arg1);

    public abstract com.sun.javafx.stage.WindowPeerListener getPeerListener(javafx.stage.Window arg0);

    public abstract void setPeerListener(javafx.stage.Window arg0, com.sun.javafx.stage.WindowPeerListener arg1);

    public abstract void setFocused(javafx.stage.Window arg0, boolean arg1);

    public abstract void notifyLocationChanged(javafx.stage.Window arg0, double arg1, double arg2);

    public abstract void notifySizeChanged(javafx.stage.Window arg0, double arg1, double arg2);

    public abstract void notifyScreenChanged(javafx.stage.Window arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract float getPlatformScaleX(javafx.stage.Window arg0);

    public abstract float getPlatformScaleY(javafx.stage.Window arg0);

    public abstract void notifyScaleChanged(javafx.stage.Window arg0, double arg1, double arg2);

    public abstract javafx.beans.property.ReadOnlyObjectProperty screenProperty(javafx.stage.Window arg0);

    public abstract java.security.AccessControlContext getAccessControlContext(javafx.stage.Window arg0);

}
