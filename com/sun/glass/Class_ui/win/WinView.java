package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinView.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinView extends com.sun.glass.ui.View {

    // ========== ПОЛЯ ==========
    private static final long multiClickTime;
    private static final int multiClickMaxX;
    private static final int multiClickMaxY;

    // ========== МЕТОДЫ ==========

    private static native void _initIDs();

    protected WinView() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.View.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native long _getMultiClickTime_impl();

    private static native int _getMultiClickMaxX_impl();

    private static native int _getMultiClickMaxY_impl();

    static long getMultiClickTime_impl() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.glass.ui.win.WinView.multiClickTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static int getMultiClickMaxX_impl() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.glass.ui.win.WinView.multiClickMaxX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getMultiClickMaxY_impl() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.glass.ui.win.WinView.multiClickMaxY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected int _getNativeFrameBuffer(long arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected native void _enableInputMethodEvents(long arg0, boolean arg1);

    protected native void _finishInputMethodComposition(long arg0);

    protected native long _create(java.util.Map arg0);

    protected native long _getNativeView(long arg0);

    protected native int _getX(long arg0);

    protected native int _getY(long arg0);

    protected native void _setParent(long arg0, long arg1);

    protected native boolean _close(long arg0);

    protected native void _scheduleRepaint(long arg0);

    protected native void _begin(long arg0);

    protected native void _end(long arg0);

    protected native void _uploadPixels(long arg0, com.sun.glass.ui.Pixels arg1);

    protected native boolean _enterFullscreen(long arg0, boolean arg1, boolean arg2, boolean arg3);

    protected native void _exitFullscreen(long arg0, boolean arg1);

}
