package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/ZoomGestureRecognizer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class ZoomGestureRecognizer implements com.sun.javafx.tk.quantum.GestureRecognizer {

    // ========== ПОЛЯ ==========
    private static double ZOOM_FACTOR_THRESHOLD;
    private static boolean ZOOM_INERTIA_ENABLED;
    private static double MAX_ZOOMIN_VELOCITY;
    private static double MAX_ZOOMOUT_VELOCITY;
    private static double ZOOM_INERTIA_MILLIS;
    private static double MAX_ZOOM_IN_FACTOR;
    private static double MAX_ZOOM_OUT_FACTOR;
    private com.sun.javafx.tk.quantum.ViewScene scene;
    private javafx.animation.Timeline inertiaTimeline;
    private javafx.beans.property.DoubleProperty inertiaZoomVelocity;
    private double initialInertiaZoomVelocity;
    private double zoomStartTime;
    private double lastTouchEventTime;
    private com.sun.javafx.tk.quantum.ZoomGestureRecognizer$ZoomRecognitionState state;
    private java.util.Map trackers;
    private int modifiers;
    private boolean direct;
    private int currentTouchCount;
    private boolean touchPointsSetChanged;
    private boolean touchPointsPressed;
    private double centerX;
    private double centerY;
    private double centerAbsX;
    private double centerAbsY;
    private double currentDistance;
    private double distanceReference;
    private double zoomFactor;
    private double totalZoomFactor;
    double inertiaLastTime;

    // ========== МЕТОДЫ ==========

    ZoomGestureRecognizer(com.sun.javafx.tk.quantum.ViewScene arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: java.lang.Object.<init>, javafx.animation.Timeline.<init>, javafx.beans.property.SimpleDoubleProperty.<init>, java.util.HashMap.<init>, javafx.beans.property.DoubleProperty.addListener
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.inertiaTimeline, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.inertiaZoomVelocity, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.initialInertiaZoomVelocity, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.zoomStartTime, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.lastTouchEventTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyBeginTouchEvent(long arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.params
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.touchPointsSetChanged, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.touchPointsPressed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyNextTouchEvent(long arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 53
        // Вызовы методов: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.touchPressed, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.touchMoved, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.touchReleased, java.lang.RuntimeException.<init> и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.touchPointsSetChanged, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.touchPointsPressed, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateCenter() {
        // Байткод инструкций: 81
        // Строковые константы: "Error in Zoom gesture recognit..."
        // Вызовы методов: java.lang.RuntimeException.<init>, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.currentTouchCount, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.trackers, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.centerX, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.centerY, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.centerAbsX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double calculateMaxDistance() {
        // Байткод инструкций: 47
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.sun.javafx.tk.quantum.ZoomGestureRecognizer$TouchPointTracker.getAbsX
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.trackers, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.centerAbsX, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.centerAbsY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void notifyEndTouchEvent(long arg0) {
        // Байткод инструкций: 322
        // Числовые константы: 1000000.0, 200.0, 1000.0, 1.0E9, 1.0E-4
        // Вызовы методов: java.util.Map.size, java.lang.RuntimeException.<init>, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.sendZoomFinishedEvent, javafx.animation.Timeline.getKeyFrames, javafx.util.Duration.millis и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.lastTouchEventTime, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.currentTouchCount, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.trackers, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.state, com.sun.javafx.tk.quantum.ZoomGestureRecognizer$ZoomRecognitionState.ACTIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendZoomStartedEvent() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendZoomEvent(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendZoomFinishedEvent() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void params(int arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.modifiers, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.direct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchPressed(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.tk.quantum.ZoomGestureRecognizer$TouchPointTracker.<init>, com.sun.javafx.tk.quantum.ZoomGestureRecognizer$TouchPointTracker.update, java.lang.Long.valueOf, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.currentTouchCount, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.trackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchReleased(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 36
        // Строковые константы: "Error in Zoom gesture recognit..."
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.get, java.lang.RuntimeException.<init>, java.util.Map.remove
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.state, com.sun.javafx.tk.quantum.ZoomGestureRecognizer$ZoomRecognitionState.FAILURE, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.trackers, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.currentTouchCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchMoved(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 36
        // Строковые константы: "Error in zoom gesture recognit..."
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.get, java.lang.RuntimeException.<init>, com.sun.javafx.tk.quantum.ZoomGestureRecognizer$TouchPointTracker.update
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.state, com.sun.javafx.tk.quantum.ZoomGestureRecognizer$ZoomRecognitionState.FAILURE, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.trackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer$ZoomRecognitionState.IDLE, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.state, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.zoomFactor, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.totalZoomFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$sendZoomFinishedEvent$5() {
        // Байткод инструкций: 66
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.zoomEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.ZoomEvent.ZOOM_FINISHED, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.totalZoomFactor, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$sendZoomEvent$4(boolean arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.zoomEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.ZoomEvent.ZOOM, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.zoomFactor, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.totalZoomFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$sendZoomStartedEvent$3() {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.zoomEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.ZoomEvent.ZOOM_STARTED, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.centerX, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$notifyEndTouchEvent$2(javafx.event.ActionEvent arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$1(javafx.beans.Observable arg0) {
        // Байткод инструкций: 36
        // Вызовы методов: javafx.animation.Timeline.getCurrentTime, javafx.util.Duration.toSeconds, javafx.beans.property.DoubleProperty.get, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.sendZoomEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.inertiaTimeline, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.inertiaLastTime, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.totalZoomFactor, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.inertiaZoomVelocity, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.zoomFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 22
        // Строковые константы: "com.sun.javafx.gestures.zoom.t...", "com.sun.javafx.gestures.zoom.i..."
        // Вызовы методов: java.lang.System.getProperty, java.lang.Double.valueOf, java.lang.Double.doubleValue, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // Доступ к полям: com.sun.javafx.tk.quantum.ZoomGestureRecognizer.ZOOM_FACTOR_THRESHOLD, com.sun.javafx.tk.quantum.ZoomGestureRecognizer.ZOOM_INERTIA_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
