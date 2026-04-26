package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinWindow.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class WinWindow extends com.sun.glass.ui.Window {

    // ========== ПОЛЯ ==========
    public static final int RESIZE_DISABLE = 0;
    public static final int RESIZE_AROUND_ANCHOR = 1;
    public static final int RESIZE_TO_FX_ORIGIN = 2;
    public static final long ANCHOR_NO_CAPTURE = -9223372036854775808;
    float fxReqWidth;
    float fxReqHeight;
    int pfReqWidth;
    int pfReqHeight;
    private boolean deferredClosing;
    private boolean closingRequested;

    // ========== МЕТОДЫ ==========

    private static native void _initIDs();

    protected WinWindow(com.sun.glass.ui.Window arg0, com.sun.glass.ui.Screen arg1, int arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.glass.ui.Window.<init>
        // Доступ к полям: com.sun.glass.ui.win.WinWindow.deferredClosing, com.sun.glass.ui.win.WinWindow.closingRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected WinWindow(long arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.Window.<init>
        // Доступ к полям: com.sun.glass.ui.win.WinWindow.deferredClosing, com.sun.glass.ui.win.WinWindow.closingRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setBounds(float arg0, float arg1, boolean arg2, boolean arg3, float arg4, float arg5, float arg6, float arg7, float arg8, float arg9) {
        // Байткод инструкций: 323
        // Числовые константы: 65535, 65535, 65535, 65535, -9223372036854775808
        // Вызовы методов: com.sun.glass.ui.win.WinWindow.getRawHandle, com.sun.glass.ui.win.WinWindow._getInsets, com.sun.glass.ui.Screen.toPlatformX, com.sun.glass.ui.Screen.fromPlatformX, com.sun.glass.ui.Screen.toPlatformY и другие...
        // Доступ к полям: com.sun.glass.ui.win.WinWindow.screen, com.sun.glass.ui.win.WinWindow.x, com.sun.glass.ui.win.WinWindow.y, com.sun.glass.ui.win.WinWindow.platformScaleX, com.sun.glass.ui.win.WinWindow.fxReqWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected int[] notifyMoving(int arg0, int arg1, int arg2, int arg3, float arg4, float arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12) {
        // Байткод инструкций: 232
        // Числовые константы: 0.5, 0.6
        // Вызовы методов: com.sun.glass.ui.Screen.containsPlatformRect, com.sun.glass.ui.Screen.portionIntersectsPlatformRect, com.sun.glass.ui.Screen.getScreens, java.util.List.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.glass.ui.win.WinWindow.screen, com.sun.glass.ui.win.WinWindow.platformScaleX, com.sun.glass.ui.win.WinWindow.platformScaleY, com.sun.glass.ui.win.WinWindow.fxReqWidth, com.sun.glass.ui.win.WinWindow.fxReqHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void notifyResize(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 97
        // Числовые константы: 65535, 65535, 65535, 65535
        // Вызовы методов: com.sun.glass.ui.win.WinWindow.getRawHandle, com.sun.glass.ui.win.WinWindow._getInsets, com.sun.glass.ui.Window.notifyResize и другие...
        // Доступ к полям: com.sun.glass.ui.win.WinWindow.platformScaleX, com.sun.glass.ui.win.WinWindow.platformScaleY, com.sun.glass.ui.win.WinWindow.pfReqWidth, com.sun.glass.ui.win.WinWindow.fxReqWidth, com.sun.glass.ui.win.WinWindow.pfReqHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native boolean _setBackground2(long arg0, float arg1, float arg2, float arg3);

    protected boolean _setBackground(long arg0, float arg1, float arg2, float arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.win.WinWindow.getAppletMode, com.sun.glass.ui.win.WinWindow._setBackground2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private native long _getInsets(long arg0);

    private native long _getAnchor(long arg0);

    protected native long _createWindow(long arg0, long arg1, int arg2);

    protected native long _createChildWindow(long arg0);

    protected native boolean _close(long arg0);

    protected native boolean _setView(long arg0, com.sun.glass.ui.View arg1);

    protected native boolean _setMenubar(long arg0, long arg1);

    protected native boolean _minimize(long arg0, boolean arg1);

    protected native boolean _maximize(long arg0, boolean arg1, boolean arg2);

    protected native void _setBounds(long arg0, int arg1, int arg2, boolean arg3, boolean arg4, int arg5, int arg6, int arg7, int arg8, float arg9, float arg10);

    protected native boolean _setVisible(long arg0, boolean arg1);

    protected native boolean _setResizable(long arg0, boolean arg1);

    protected native boolean _requestFocus(long arg0, int arg1);

    protected native void _setFocusable(long arg0, boolean arg1);

    protected native boolean _setTitle(long arg0, java.lang.String arg1);

    protected native void _setLevel(long arg0, int arg1);

    protected native void _setAlpha(long arg0, float arg1);

    protected native void _setEnabled(long arg0, boolean arg1);

    protected native boolean _setMinimumSize(long arg0, int arg1, int arg2);

    protected native boolean _setMaximumSize(long arg0, int arg1, int arg2);

    protected native void _setIcon(long arg0, com.sun.glass.ui.Pixels arg1);

    protected native void _toFront(long arg0);

    protected native void _toBack(long arg0);

    protected native void _enterModal(long arg0);

    protected native void _enterModalWithWindow(long arg0, long arg1);

    protected native void _exitModal(long arg0);

    protected native boolean _grabFocus(long arg0);

    protected native void _ungrabFocus(long arg0);

    protected native int _getEmbeddedX(long arg0);

    protected native int _getEmbeddedY(long arg0);

    protected native void _setCursor(long arg0, com.sun.glass.ui.Cursor arg1);

    protected void _requestInput(long arg0, java.lang.String arg1, int arg2, double arg3, double arg4, double arg5, double arg6, double arg7, double arg8, double arg9, double arg10, double arg11, double arg12, double arg13, double arg14, double arg15, double arg16) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _releaseInput(long arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "Not supported yet."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setDeferredClosing(boolean arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.win.WinWindow.close
        // Доступ к полям: com.sun.glass.ui.win.WinWindow.deferredClosing, com.sun.glass.ui.win.WinWindow.closingRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.glass.ui.Window.close, com.sun.glass.ui.win.WinWindow.setVisible
        // Доступ к полям: com.sun.glass.ui.win.WinWindow.deferredClosing, com.sun.glass.ui.win.WinWindow.closingRequested
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
