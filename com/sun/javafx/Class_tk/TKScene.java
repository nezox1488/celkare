package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/TKScene.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TKScene {

    // ========== МЕТОДЫ ==========

    public abstract void dispose();

    public abstract void waitForRenderingToComplete();

    public abstract void waitForSynchronization();

    public abstract void releaseSynchronization(boolean arg0);

    public abstract void setTKSceneListener(com.sun.javafx.tk.TKSceneListener arg0);

    public abstract void setTKScenePaintListener(com.sun.javafx.tk.TKScenePaintListener arg0);

    public abstract void setRoot(com.sun.javafx.sg.prism.NGNode arg0);

    public abstract void markDirty();

    public abstract void setCamera(com.sun.javafx.sg.prism.NGCamera arg0);

    public abstract com.sun.javafx.sg.prism.NGLightBase[] getLights();

    public abstract void setLights(com.sun.javafx.sg.prism.NGLightBase[] arg0);

    public abstract void setFillPaint(java.lang.Object arg0);

    public abstract void setCursor(java.lang.Object arg0);

    public abstract void enableInputMethodEvents(boolean arg0);

    public abstract void finishInputMethodComposition();

    public abstract void entireSceneNeedsRepaint();

    public abstract com.sun.javafx.tk.TKClipboard createDragboard(boolean arg0);

    public abstract java.security.AccessControlContext getAccessControlContext();

}
