package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/GestureSupport.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class GestureSupport {

    // ========== ПОЛЯ ==========
    private static final double THRESHOLD_SCROLL = 1.0;
    private static final double THRESHOLD_SCALE = 0.01;
    private static final double THRESHOLD_EXPANSION = 0.01;
    private static final double THRESHOLD_ROTATE;
    private final com.sun.glass.ui.GestureSupport$GestureState scrolling;
    private final com.sun.glass.ui.GestureSupport$GestureState rotating;
    private final com.sun.glass.ui.GestureSupport$GestureState zooming;
    private final com.sun.glass.ui.GestureSupport$GestureState swiping;
    private double totalScrollX;
    private double totalScrollY;
    private double totalScale;
    private double totalExpansion;
    private double totalRotation;
    private double multiplierX;
    private double multiplierY;
    private boolean zoomWithExpansion;

    // ========== МЕТОДЫ ==========

    public GestureSupport(boolean arg0) {
        // Байткод инструкций: 47
        // Числовые константы: NaN, NaN, NaN
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.GestureSupport$GestureState.<init>
        // Доступ к полям: com.sun.glass.ui.GestureSupport.scrolling, com.sun.glass.ui.GestureSupport.rotating, com.sun.glass.ui.GestureSupport.zooming, com.sun.glass.ui.GestureSupport.swiping, com.sun.glass.ui.GestureSupport.totalScrollX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static double multiplicativeDelta(double arg0, double arg1) {
        // Байткод инструкций: 11
        // Числовые константы: NaN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private int setScrolling(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.updateProgress
        // Доступ к полям: com.sun.glass.ui.GestureSupport.scrolling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setRotating(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.updateProgress
        // Доступ к полям: com.sun.glass.ui.GestureSupport.rotating
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setZooming(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.updateProgress
        // Доступ к полям: com.sun.glass.ui.GestureSupport.zooming
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int setSwiping(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.updateProgress
        // Доступ к полям: com.sun.glass.ui.GestureSupport.swiping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isScrolling() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.isIdle
        // Доступ к полям: com.sun.glass.ui.GestureSupport.scrolling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isRotating() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.isIdle
        // Доступ к полям: com.sun.glass.ui.GestureSupport.rotating
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isZooming() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.isIdle
        // Доступ к полям: com.sun.glass.ui.GestureSupport.zooming
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isSwiping() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.isIdle
        // Доступ к полям: com.sun.glass.ui.GestureSupport.swiping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void handleScrollingEnd(com.sun.glass.ui.View arg0, int arg1, int arg2, boolean arg3, boolean arg4, int arg5, int arg6, int arg7, int arg8) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.setIdle, com.sun.glass.ui.View.notifyScrollGestureEvent
        // Доступ к полям: com.sun.glass.ui.GestureSupport.scrolling, com.sun.glass.ui.GestureSupport.totalScrollX, com.sun.glass.ui.GestureSupport.totalScrollY, com.sun.glass.ui.GestureSupport.multiplierX, com.sun.glass.ui.GestureSupport.multiplierY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleRotationEnd(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 21
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.setIdle, com.sun.glass.ui.View.notifyRotateGestureEvent
        // Доступ к полям: com.sun.glass.ui.GestureSupport.rotating, com.sun.glass.ui.GestureSupport.totalRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleZoomingEnd(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 24
        // Числовые константы: NaN
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.setIdle, com.sun.glass.ui.View.notifyZoomGestureEvent
        // Доступ к полям: com.sun.glass.ui.GestureSupport.zooming, com.sun.glass.ui.GestureSupport.totalScale, com.sun.glass.ui.GestureSupport.totalExpansion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleSwipeEnd(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7) {
        // Байткод инструкций: 20
        // Числовые константы: 2147483647, 2147483647
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.setIdle, com.sun.glass.ui.View.notifySwipeGestureEvent
        // Доступ к полям: com.sun.glass.ui.GestureSupport.swiping
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleTotalZooming(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, double arg8, double arg9) {
        // Байткод инструкций: 78
        // Числовые константы: 0.01, 0.01, NaN, NaN
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.doesGestureStart, java.lang.Math.abs, com.sun.glass.ui.GestureSupport.setZooming, com.sun.glass.ui.GestureSupport.multiplicativeDelta, com.sun.glass.ui.View.notifyZoomGestureEvent и другие...
        // Доступ к полям: com.sun.glass.ui.GestureSupport.totalScale, com.sun.glass.ui.GestureSupport.totalExpansion, com.sun.glass.ui.GestureSupport.zooming, com.sun.glass.ui.GestureSupport.zoomWithExpansion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleTotalRotation(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, double arg8) {
        // Байткод инструкций: 42
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.doesGestureStart, java.lang.Math.abs, com.sun.glass.ui.GestureSupport.setRotating, com.sun.glass.ui.View.notifyRotateGestureEvent
        // Доступ к полям: com.sun.glass.ui.GestureSupport.totalRotation, com.sun.glass.ui.GestureSupport.rotating, com.sun.glass.ui.GestureSupport.THRESHOLD_ROTATE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleTotalScrolling(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, int arg8, double arg9, double arg10, double arg11, double arg12) {
        // Байткод инструкций: 72
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.doesGestureStart, java.lang.Math.abs, com.sun.glass.ui.GestureSupport.setScrolling, com.sun.glass.ui.View.notifyScrollGestureEvent и другие...
        // Доступ к полям: com.sun.glass.ui.GestureSupport.multiplierX, com.sun.glass.ui.GestureSupport.multiplierY, com.sun.glass.ui.GestureSupport.totalScrollX, com.sun.glass.ui.GestureSupport.totalScrollY, com.sun.glass.ui.GestureSupport.scrolling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleDeltaZooming(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, double arg8, double arg9) {
        // Байткод инструкций: 61
        // Числовые константы: NaN
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.doesGestureStart, com.sun.glass.ui.GestureSupport.setZooming, com.sun.glass.ui.GestureSupport.multiplicativeDelta, com.sun.glass.ui.View.notifyZoomGestureEvent и другие...
        // Доступ к полям: com.sun.glass.ui.GestureSupport.totalScale, com.sun.glass.ui.GestureSupport.totalExpansion, com.sun.glass.ui.GestureSupport.zooming, com.sun.glass.ui.GestureSupport.zoomWithExpansion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleDeltaRotation(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, double arg8) {
        // Байткод инструкций: 34
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.doesGestureStart, com.sun.glass.ui.GestureSupport.setRotating, com.sun.glass.ui.View.notifyRotateGestureEvent
        // Доступ к полям: com.sun.glass.ui.GestureSupport.totalRotation, com.sun.glass.ui.GestureSupport.rotating
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleDeltaScrolling(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, int arg8, double arg9, double arg10, double arg11, double arg12) {
        // Байткод инструкций: 56
        // Вызовы методов: com.sun.glass.ui.GestureSupport$GestureState.doesGestureStart, com.sun.glass.ui.GestureSupport.setScrolling, com.sun.glass.ui.View.notifyScrollGestureEvent и другие...
        // Доступ к полям: com.sun.glass.ui.GestureSupport.multiplierX, com.sun.glass.ui.GestureSupport.multiplierY, com.sun.glass.ui.GestureSupport.totalScrollX, com.sun.glass.ui.GestureSupport.totalScrollY, com.sun.glass.ui.GestureSupport.scrolling
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handleSwipe(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.glass.ui.GestureSupport.setSwiping, com.sun.glass.ui.View.notifySwipeGestureEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void handleSwipePerformed(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.glass.ui.View.notifySwipeGestureEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void handleScrollingPerformed(com.sun.glass.ui.View arg0, int arg1, boolean arg2, boolean arg3, int arg4, int arg5, int arg6, int arg7, int arg8, double arg9, double arg10, double arg11, double arg12) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.glass.ui.View.notifyScrollGestureEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.TouchInputSupport$TouchCountListener createTouchCountListener() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$createTouchCountListener$0(com.sun.glass.ui.TouchInputSupport arg0, com.sun.glass.ui.View arg1, int arg2, boolean arg3) {
        // Байткод инструкций: 47
        // Числовые константы: 2147483647, 2147483647, 2147483647, 2147483647, 2147483647 и еще 7
        // Вызовы методов: com.sun.glass.ui.GestureSupport.isScrolling, com.sun.glass.ui.TouchInputSupport.getTouchCount, com.sun.glass.ui.GestureSupport.handleScrollingEnd, com.sun.glass.ui.GestureSupport.isRotating, com.sun.glass.ui.GestureSupport.handleRotationEnd
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
