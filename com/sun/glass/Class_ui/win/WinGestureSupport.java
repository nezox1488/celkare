package com.sun.glass.ui.win;

// Декомпилировано с демаппингом из: com/sun/glass/ui/win/WinGestureSupport.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class WinGestureSupport {

    // ========== ПОЛЯ ==========
    private static final double multiplier = 1.0;
    private static final com.sun.glass.ui.GestureSupport gestures;
    private static final com.sun.glass.ui.TouchInputSupport touches;
    private static int modifiers;
    private static boolean isDirect;

    // ========== МЕТОДЫ ==========

    WinGestureSupport() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static native void _initIDs();

    public static void notifyBeginTouchEvent(com.sun.glass.ui.View arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.glass.ui.TouchInputSupport.notifyBeginTouchEvent
        // Доступ к полям: com.sun.glass.ui.win.WinGestureSupport.touches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void notifyNextTouchEvent(com.sun.glass.ui.View arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.TouchInputSupport.notifyNextTouchEvent
        // Доступ к полям: com.sun.glass.ui.win.WinGestureSupport.touches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void notifyEndTouchEvent(com.sun.glass.ui.View arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.glass.ui.TouchInputSupport.notifyEndTouchEvent, com.sun.glass.ui.TouchInputSupport.getTouchCount, com.sun.glass.ui.win.WinGestureSupport.gestureFinished
        // Доступ к полям: com.sun.glass.ui.win.WinGestureSupport.touches
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void gestureFinished(com.sun.glass.ui.View arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 52
        // Числовые константы: 2147483647, 2147483647, 2147483647, 2147483647, 2147483647 и еще 7
        // Вызовы методов: com.sun.glass.ui.GestureSupport.isScrolling, com.sun.glass.ui.GestureSupport.handleScrollingEnd, com.sun.glass.ui.GestureSupport.isRotating, com.sun.glass.ui.GestureSupport.handleRotationEnd, com.sun.glass.ui.GestureSupport.isZooming и другие...
        // Доступ к полям: com.sun.glass.ui.win.WinGestureSupport.gestures, com.sun.glass.ui.win.WinGestureSupport.modifiers, com.sun.glass.ui.win.WinGestureSupport.isDirect
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void inertiaGestureFinished(com.sun.glass.ui.View arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.win.WinGestureSupport.gestureFinished
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void gesturePerformed(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, float arg8, float arg9, float arg10, float arg11, float arg12, float arg13, float arg14) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.glass.ui.TouchInputSupport.getTouchCount, com.sun.glass.ui.GestureSupport.handleTotalZooming, java.lang.Math.toDegrees, com.sun.glass.ui.GestureSupport.handleTotalRotation, com.sun.glass.ui.GestureSupport.handleTotalScrolling и другие...
        // Доступ к полям: com.sun.glass.ui.win.WinGestureSupport.modifiers, com.sun.glass.ui.win.WinGestureSupport.isDirect, com.sun.glass.ui.win.WinGestureSupport.touches, com.sun.glass.ui.win.WinGestureSupport.gestures
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
