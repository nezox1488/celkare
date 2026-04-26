package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/TKSceneListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TKSceneListener {

    // ========== МЕТОДЫ ==========

    public abstract void changedLocation(float arg0, float arg1);

    public abstract void changedSize(float arg0, float arg1);

    public abstract void mouseEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, javafx.scene.input.MouseButton arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15, boolean arg16);

    public abstract void keyEvent(javafx.scene.input.KeyEvent arg0);

    public abstract void inputMethodEvent(javafx.event.EventType arg0, javafx.collections.ObservableList arg1, java.lang.String arg2, int arg3);

    public abstract void scrollEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, int arg7, int arg8, int arg9, int arg10, int arg11, double arg12, double arg13, double arg14, double arg15, boolean arg16, boolean arg17, boolean arg18, boolean arg19, boolean arg20, boolean arg21);

    public abstract void menuEvent(double arg0, double arg1, double arg2, double arg3, boolean arg4);

    public abstract void zoomEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12);

    public abstract void rotateEvent(javafx.event.EventType arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11, boolean arg12);

    public abstract void swipeEvent(javafx.event.EventType arg0, int arg1, double arg2, double arg3, double arg4, double arg5, boolean arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10);

    public abstract void touchEventBegin(long arg0, int arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6);

    public abstract void touchEventNext(javafx.scene.input.TouchPoint$State arg0, long arg1, double arg2, double arg3, double arg4, double arg5);

    public abstract void touchEventEnd();

    public abstract com.sun.glass.ui.Accessible getSceneAccessible();

}
