package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinTimer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinTimer extends com.sun.glass.ui.Timer {

    // ========== ПОЛЯ ==========
    private static final int minPeriod;
    private static final int maxPeriod;

    // ========== МЕТОДЫ ==========

    protected WinTimer(java.lang.Runnable arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Timer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native int _getMinPeriod();

    private static native int _getMaxPeriod();

    static int getMinPeriod_impl() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.glass.ui.win.WinTimer.minPeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int getMaxPeriod_impl() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.glass.ui.win.WinTimer.maxPeriod
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected long _start(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "vsync timer not supported"
        // Вызовы методов: java.lang.RuntimeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    protected native long _start(java.lang.Runnable arg0, int arg1);

    protected native void _stop(long arg0);

    protected void _pause(long arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void _resume(long arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
