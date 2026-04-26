package com.sun.javafx.tk;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/TKStage.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract interface TKStage {

    // ========== ПОЛЯ ==========
    public static final javafx.scene.input.KeyCodeCombination defaultFullScreenExitKeycombo;

    // ========== МЕТОДЫ ==========

    public abstract void setTKStageListener(com.sun.javafx.tk.TKStageListener arg0);

    public abstract com.sun.javafx.tk.TKScene createTKScene(boolean arg0, boolean arg1, java.security.AccessControlContext arg2);

    public abstract void setScene(com.sun.javafx.tk.TKScene arg0);

    public abstract void setBounds(float arg0, float arg1, boolean arg2, boolean arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9, float arg10, float arg11);

    public abstract float getPlatformScaleX();

    public abstract float getPlatformScaleY();

    public abstract float getOutputScaleX();

    public abstract float getOutputScaleY();

    public abstract void setIcons(java.util.List arg0);

    public abstract void setTitle(java.lang.String arg0);

    public abstract void setVisible(boolean arg0);

    public abstract void setOpacity(float arg0);

    public abstract void setIconified(boolean arg0);

    public abstract void setMaximized(boolean arg0);

    public abstract void setAlwaysOnTop(boolean arg0);

    public abstract void setResizable(boolean arg0);

    public abstract void setImportant(boolean arg0);

    public abstract void setMinimumSize(int arg0, int arg1);

    public abstract void setMaximumSize(int arg0, int arg1);

    public abstract void setFullScreen(boolean arg0);

    public abstract void requestFocus();

    public abstract void toBack();

    public abstract void toFront();

    public abstract void close();

    public void postponeClose() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closePostponed() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void requestFocus(com.sun.javafx.tk.FocusCause arg0);

    public abstract boolean grabFocus();

    public abstract void ungrabFocus();

    public abstract void requestInput(java.lang.String arg0, int arg1, double arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14, double arg15);

    public abstract void releaseInput();

    public abstract void setRTL(boolean arg0);

    public abstract void setEnabled(boolean arg0);

    public abstract long getRawHandle();

}
