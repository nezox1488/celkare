package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinCursor.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinCursor extends com.sun.glass.ui.Cursor {

    // ========== МЕТОДЫ ==========

    private static native void _initIDs();

    protected WinCursor(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Cursor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected WinCursor(int arg0, int arg1, com.sun.glass.ui.Pixels arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.glass.ui.Cursor.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected native long _createCursor(int arg0, int arg1, com.sun.glass.ui.Pixels arg2);

    private static native void _setVisible(boolean arg0);

    private static native com.sun.glass.ui.Size _getBestSize(int arg0, int arg1);

    static void setVisible_impl(boolean arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.glass.ui.win.WinCursor._setVisible
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.sun.glass.ui.Size getBestSize_impl(int arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.win.WinCursor._getBestSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
