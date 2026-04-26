package com.sun.javafx.scene;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/SceneHelper$SceneAccessor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface SceneHelper$SceneAccessor {

    // ========== МЕТОДЫ ==========

    public abstract void enableInputMethodEvents(javafx.scene.Scene arg0, boolean arg1);

    public abstract void processKeyEvent(javafx.scene.Scene arg0, javafx.scene.input.KeyEvent arg1);

    public abstract void processMouseEvent(javafx.scene.Scene arg0, javafx.scene.input.MouseEvent arg1);

    public abstract void preferredSize(javafx.scene.Scene arg0);

    public abstract void disposePeer(javafx.scene.Scene arg0);

    public abstract void initPeer(javafx.scene.Scene arg0);

    public abstract void setWindow(javafx.scene.Scene arg0, javafx.stage.Window arg1);

    public abstract com.sun.javafx.tk.TKScene getPeer(javafx.scene.Scene arg0);

    public abstract void setAllowPGAccess(boolean arg0);

    public abstract void parentEffectiveOrientationInvalidated(javafx.scene.Scene arg0);

    public abstract javafx.scene.Camera getEffectiveCamera(javafx.scene.Scene arg0);

    public abstract javafx.scene.Scene createPopupScene(javafx.scene.Parent arg0);

    public abstract void setTransientFocusContainer(javafx.scene.Scene arg0, javafx.scene.Node arg1);

    public abstract com.sun.glass.ui.Accessible getAccessible(javafx.scene.Scene arg0);

}
