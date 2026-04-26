package com.sun.javafx.embed;

// Декомпилировано с демаппингом из: com/sun/javafx/embed/EmbeddedSceneInterface.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface EmbeddedSceneInterface {

    // ========== МЕТОДЫ ==========

    public abstract void setSize(int arg0, int arg1);

    public abstract void setPixelScaleFactors(float arg0, float arg1);

    public abstract boolean getPixels(java.nio.IntBuffer arg0, int arg1, int arg2);

    public abstract javafx.scene.image.PixelFormat getPixelFormat();

    public abstract void mouseEvent(int arg0, int arg1, boolean arg2, boolean arg3, boolean arg4, boolean arg5, boolean arg6, int arg7, int arg8, int arg9, int arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15);

    public abstract void scrollEvent(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, boolean arg11, boolean arg12, boolean arg13, boolean arg14, boolean arg15);

    public abstract void keyEvent(int arg0, int arg1, char[] arg2, int arg3);

    public abstract void zoomEvent(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11);

    public abstract void rotateEvent(int arg0, double arg1, double arg2, double arg3, double arg4, double arg5, double arg6, boolean arg7, boolean arg8, boolean arg9, boolean arg10, boolean arg11);

    public abstract void swipeEvent(int arg0, double arg1, double arg2, double arg3, double arg4, boolean arg5, boolean arg6, boolean arg7, boolean arg8);

    public abstract void menuEvent(int arg0, int arg1, int arg2, int arg3, boolean arg4);

    public abstract boolean traverseOut(com.sun.javafx.scene.traversal.Direction arg0);

    public abstract void setDragStartListener(com.sun.javafx.embed.HostDragStartListener arg0);

    public abstract com.sun.javafx.embed.EmbeddedSceneDTInterface createDropTarget();

    public abstract void inputMethodEvent(javafx.event.EventType arg0, javafx.collections.ObservableList arg1, java.lang.String arg2, int arg3);

    public abstract javafx.scene.input.InputMethodRequests getInputMethodRequests();

}
