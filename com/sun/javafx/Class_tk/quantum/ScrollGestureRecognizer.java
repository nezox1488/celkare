package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/ScrollGestureRecognizer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class ScrollGestureRecognizer implements com.sun.javafx.tk.quantum.GestureRecognizer {

    // ========== ПОЛЯ ==========
    private static double SCROLL_THRESHOLD;
    private static boolean SCROLL_INERTIA_ENABLED;
    private static double MAX_INITIAL_VELOCITY;
    private static double SCROLL_INERTIA_MILLIS;
    private com.sun.javafx.tk.quantum.ViewScene scene;
    private com.sun.javafx.tk.quantum.ScrollGestureRecognizer$ScrollRecognitionState state;
    private javafx.animation.Timeline inertiaTimeline;
    private javafx.beans.property.DoubleProperty inertiaScrollVelocity;
    private double initialInertiaScrollVelocity;
    private double scrollStartTime;
    private double lastTouchEventTime;
    private java.util.Map trackers;
    private int modifiers;
    private boolean direct;
    private int currentTouchCount;
    private int lastTouchCount;
    private boolean touchPointsSetChanged;
    private boolean touchPointsPressed;
    private double centerX;
    private double centerY;
    private double centerAbsX;
    private double centerAbsY;
    private double lastCenterAbsX;
    private double lastCenterAbsY;
    private double deltaX;
    private double deltaY;
    private double totalDeltaX;
    private double totalDeltaY;
    private double factorX;
    private double factorY;
    double inertiaLastTime;

    // ========== МЕТОДЫ ==========

    ScrollGestureRecognizer(com.sun.javafx.tk.quantum.ViewScene arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.Object.<init>, javafx.animation.Timeline.<init>, javafx.beans.property.SimpleDoubleProperty.<init>, java.util.HashMap.<init>, javafx.beans.property.DoubleProperty.addListener
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer$ScrollRecognitionState.IDLE, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.state, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.inertiaTimeline, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.inertiaScrollVelocity, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.initialInertiaScrollVelocity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyBeginTouchEvent(long arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.params
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.touchPointsSetChanged, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.touchPointsPressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyNextTouchEvent(long arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.touchPressed, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.touchMoved, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.touchReleased, java.lang.RuntimeException.<init> и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.touchPointsSetChanged, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.touchPointsPressed, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateCenter() {
        // Байткод инструкций: 81
        // Строковые константы: "Error in Scroll gesture recogn..."
        // Вызовы методов: java.lang.RuntimeException.<init>, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.currentTouchCount, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.trackers, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.centerX, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.centerY, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.centerAbsX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyEndTouchEvent(long arg0) {
        // Байткод инструкций: 329
        // Числовые константы: 1000000.0, 300.0, 1.0E9, 1.0E-4
        // Вызовы методов: java.util.Map.size, java.lang.RuntimeException.<init>, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.sendScrollFinishedEvent, javafx.animation.Timeline.getKeyFrames, javafx.util.Duration.millis и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.lastTouchEventTime, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.currentTouchCount, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.trackers, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.state, com.sun.javafx.tk.quantum.ScrollGestureRecognizer$ScrollRecognitionState.ACTIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendScrollStartedEvent(double arg0, double arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendScrollEvent(boolean arg0, double arg1, double arg2, int arg3) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendScrollFinishedEvent(double arg0, double arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void params(int arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.modifiers, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.direct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchPressed(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.tk.quantum.ScrollGestureRecognizer$TouchPointTracker.<init>, com.sun.javafx.tk.quantum.ScrollGestureRecognizer$TouchPointTracker.update, java.lang.Long.valueOf, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.currentTouchCount, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.trackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchReleased(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 36
        // Строковые константы: "Error in Scroll gesture recogn..."
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.get, java.lang.RuntimeException.<init>, java.util.Map.remove
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.state, com.sun.javafx.tk.quantum.ScrollGestureRecognizer$ScrollRecognitionState.FAILURE, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.trackers, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.currentTouchCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchMoved(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 36
        // Строковые константы: "Error in scroll gesture recogn..."
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.get, java.lang.RuntimeException.<init>, com.sun.javafx.tk.quantum.ScrollGestureRecognizer$TouchPointTracker.update
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.state, com.sun.javafx.tk.quantum.ScrollGestureRecognizer$ScrollRecognitionState.FAILURE, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.trackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer$ScrollRecognitionState.IDLE, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.state, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.totalDeltaX, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.totalDeltaY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$sendScrollFinishedEvent$5(int arg0, double arg1, double arg2) {
        // Байткод инструкций: 74
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.scrollEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.ScrollEvent.SCROLL_FINISHED, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.totalDeltaX, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.totalDeltaY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$sendScrollEvent$4(int arg0, double arg1, double arg2, boolean arg3) {
        // Байткод инструкций: 76
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.scrollEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.ScrollEvent.SCROLL, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.deltaX, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.deltaY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$sendScrollStartedEvent$3(int arg0, double arg1, double arg2) {
        // Байткод инструкций: 72
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.scrollEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.ScrollEvent.SCROLL_STARTED, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.centerX, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$notifyEndTouchEvent$2(javafx.event.ActionEvent arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$1(javafx.beans.Observable arg0) {
        // Байткод инструкций: 55
        // Вызовы методов: javafx.animation.Timeline.getCurrentTime, javafx.util.Duration.toSeconds, javafx.beans.property.DoubleProperty.get, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.sendScrollEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.inertiaTimeline, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.inertiaLastTime, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.inertiaScrollVelocity, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.factorX, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.deltaX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 22
        // Строковые константы: "com.sun.javafx.gestures.scroll...", "com.sun.javafx.gestures.scroll..."
        // Вызовы методов: java.lang.System.getProperty, java.lang.Double.valueOf, java.lang.Double.doubleValue, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // Доступ к полям: com.sun.javafx.tk.quantum.ScrollGestureRecognizer.SCROLL_THRESHOLD, com.sun.javafx.tk.quantum.ScrollGestureRecognizer.SCROLL_INERTIA_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
