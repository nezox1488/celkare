package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/RotateGestureRecognizer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class RotateGestureRecognizer implements com.sun.javafx.tk.quantum.GestureRecognizer {

    // ========== ПОЛЯ ==========
    private com.sun.javafx.tk.quantum.ViewScene scene;
    private static double ROTATATION_THRESHOLD;
    private static boolean ROTATION_INERTIA_ENABLED;
    private static double MAX_INITIAL_VELOCITY;
    private static double ROTATION_INERTIA_MILLIS;
    private com.sun.javafx.tk.quantum.RotateGestureRecognizer$RotateRecognitionState state;
    private javafx.animation.Timeline inertiaTimeline;
    private javafx.beans.property.DoubleProperty inertiaRotationVelocity;
    private double initialInertiaRotationVelocity;
    private double rotationStartTime;
    private double lastTouchEventTime;
    java.util.Map trackers;
    int modifiers;
    boolean direct;
    private int currentTouchCount;
    private boolean touchPointsSetChanged;
    private boolean touchPointsPressed;
    int touchPointsInEvent;
    long touchPointID1;
    long touchPointID2;
    double centerX;
    double centerY;
    double centerAbsX;
    double centerAbsY;
    double currentRotation;
    double angleReference;
    double totalRotation;
    double inertiaLastTime;

    // ========== МЕТОДЫ ==========

    RotateGestureRecognizer(com.sun.javafx.tk.quantum.ViewScene arg0) {
        // Байткод инструкций: 53
        // Числовые константы: -1, -1
        // Вызовы методов: java.lang.Object.<init>, javafx.animation.Timeline.<init>, javafx.beans.property.SimpleDoubleProperty.<init>, java.util.HashMap.<init>, javafx.beans.property.DoubleProperty.addListener и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer$RotateRecognitionState.IDLE, com.sun.javafx.tk.quantum.RotateGestureRecognizer.state, com.sun.javafx.tk.quantum.RotateGestureRecognizer.inertiaTimeline, com.sun.javafx.tk.quantum.RotateGestureRecognizer.inertiaRotationVelocity, com.sun.javafx.tk.quantum.RotateGestureRecognizer.initialInertiaRotationVelocity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyBeginTouchEvent(long arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 14
        // Вызовы методов: com.sun.javafx.tk.quantum.RotateGestureRecognizer.params
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPointsSetChanged, com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPointsPressed, com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPointsInEvent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyNextTouchEvent(long arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 59
        // Вызовы методов: com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPressed, com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchMoved, com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchReleased, java.lang.RuntimeException.<init> и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPointsInEvent, com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPointsSetChanged, com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPointsPressed, com.sun.javafx.tk.quantum.RotateGestureRecognizer.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void calculateCenter() {
        // Байткод инструкций: 81
        // Строковые константы: "Error in Rotate gesture recogn..."
        // Вызовы методов: java.lang.RuntimeException.<init>, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.currentTouchCount, com.sun.javafx.tk.quantum.RotateGestureRecognizer.trackers, com.sun.javafx.tk.quantum.RotateGestureRecognizer.centerX, com.sun.javafx.tk.quantum.RotateGestureRecognizer.centerY, com.sun.javafx.tk.quantum.RotateGestureRecognizer.centerAbsX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private double getAngle(com.sun.javafx.tk.quantum.RotateGestureRecognizer$TouchPointTracker arg0, com.sun.javafx.tk.quantum.RotateGestureRecognizer$TouchPointTracker arg1) {
        // Байткод инструкций: 20
        // Вызовы методов: com.sun.javafx.tk.quantum.RotateGestureRecognizer$TouchPointTracker.getAbsX, com.sun.javafx.tk.quantum.RotateGestureRecognizer$TouchPointTracker.getAbsY, java.lang.Math.atan2, java.lang.Math.toDegrees
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private double getNormalizedDelta(double arg0, double arg1) {
        // Байткод инструкций: 26
        // Числовые константы: 180.0, 360.0, -180.0, 360.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    private void assignActiveTouchpoints() {
        // Байткод инструкций: 81
        // Числовые константы: -1, -1, -1, -1
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.containsKey, java.util.Map.keySet, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.trackers, com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPointID1, com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPointID2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyEndTouchEvent(long arg0) {
        // Байткод инструкций: 291
        // Числовые константы: 1000000.0, 300.0, 1.0E9, 1.0E-4
        // Вызовы методов: java.util.Map.size, java.lang.RuntimeException.<init>, com.sun.javafx.tk.quantum.RotateGestureRecognizer.sendRotateFinishedEvent, javafx.animation.Timeline.getKeyFrames, javafx.util.Duration.millis и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.lastTouchEventTime, com.sun.javafx.tk.quantum.RotateGestureRecognizer.currentTouchCount, com.sun.javafx.tk.quantum.RotateGestureRecognizer.trackers, com.sun.javafx.tk.quantum.RotateGestureRecognizer.state, com.sun.javafx.tk.quantum.RotateGestureRecognizer$RotateRecognitionState.ACTIVE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendRotateStartedEvent() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendRotateEvent(boolean arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void sendRotateFinishedEvent() {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void params(int arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.modifiers, com.sun.javafx.tk.quantum.RotateGestureRecognizer.direct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchPressed(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 29
        // Вызовы методов: com.sun.javafx.tk.quantum.RotateGestureRecognizer$TouchPointTracker.<init>, com.sun.javafx.tk.quantum.RotateGestureRecognizer$TouchPointTracker.update, java.lang.Long.valueOf, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.currentTouchCount, com.sun.javafx.tk.quantum.RotateGestureRecognizer.trackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchReleased(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 36
        // Строковые константы: "Error in Rotate gesture recogn..."
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.get, java.lang.RuntimeException.<init>, java.util.Map.remove
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.state, com.sun.javafx.tk.quantum.RotateGestureRecognizer$RotateRecognitionState.FAILURE, com.sun.javafx.tk.quantum.RotateGestureRecognizer.trackers, com.sun.javafx.tk.quantum.RotateGestureRecognizer.currentTouchCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void touchMoved(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 36
        // Строковые константы: "Error in rotate gesture recogn..."
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.get, java.lang.RuntimeException.<init>, com.sun.javafx.tk.quantum.RotateGestureRecognizer$TouchPointTracker.update
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.state, com.sun.javafx.tk.quantum.RotateGestureRecognizer$RotateRecognitionState.FAILURE, com.sun.javafx.tk.quantum.RotateGestureRecognizer.trackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset() {
        // Байткод инструкций: 16
        // Числовые константы: -1, -1
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer$RotateRecognitionState.IDLE, com.sun.javafx.tk.quantum.RotateGestureRecognizer.state, com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPointID1, com.sun.javafx.tk.quantum.RotateGestureRecognizer.touchPointID2, com.sun.javafx.tk.quantum.RotateGestureRecognizer.currentRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$sendRotateFinishedEvent$5() {
        // Байткод инструкций: 66
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.rotateEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.RotateEvent.ROTATION_FINISHED, com.sun.javafx.tk.quantum.RotateGestureRecognizer.totalRotation, com.sun.javafx.tk.quantum.RotateGestureRecognizer.centerX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$sendRotateEvent$4(boolean arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.rotateEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.RotateEvent.ROTATE, com.sun.javafx.tk.quantum.RotateGestureRecognizer.currentRotation, com.sun.javafx.tk.quantum.RotateGestureRecognizer.totalRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Void lambda$sendRotateStartedEvent$3() {
        // Байткод инструкций: 65
        // Вызовы методов: com.sun.javafx.tk.TKSceneListener.rotateEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener, javafx.scene.input.RotateEvent.ROTATION_STARTED, com.sun.javafx.tk.quantum.RotateGestureRecognizer.centerX, com.sun.javafx.tk.quantum.RotateGestureRecognizer.centerY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$notifyEndTouchEvent$2(javafx.event.ActionEvent arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.javafx.tk.quantum.RotateGestureRecognizer.reset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$new$1(javafx.beans.Observable arg0) {
        // Байткод инструкций: 31
        // Вызовы методов: javafx.animation.Timeline.getCurrentTime, javafx.util.Duration.toSeconds, javafx.beans.property.DoubleProperty.get, com.sun.javafx.tk.quantum.RotateGestureRecognizer.sendRotateEvent
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.inertiaTimeline, com.sun.javafx.tk.quantum.RotateGestureRecognizer.inertiaLastTime, com.sun.javafx.tk.quantum.RotateGestureRecognizer.inertiaRotationVelocity, com.sun.javafx.tk.quantum.RotateGestureRecognizer.currentRotation, com.sun.javafx.tk.quantum.RotateGestureRecognizer.totalRotation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Void lambda$static$0() {
        // Байткод инструкций: 22
        // Строковые константы: "com.sun.javafx.gestures.rotate...", "com.sun.javafx.gestures.rotate..."
        // Вызовы методов: java.lang.System.getProperty, java.lang.Double.valueOf, java.lang.Double.doubleValue, java.lang.Boolean.valueOf, java.lang.Boolean.booleanValue
        // Доступ к полям: com.sun.javafx.tk.quantum.RotateGestureRecognizer.ROTATATION_THRESHOLD, com.sun.javafx.tk.quantum.RotateGestureRecognizer.ROTATION_INERTIA_ENABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
