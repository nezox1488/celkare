package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/SwipeGestureRecognizer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class SwipeGestureRecognizer implements com.sun.javafx.tk.quantum.GestureRecognizer {

    // ========== ПОЛЯ ==========
    private static final double TANGENT_30_DEGREES = 0.577;
    private static final double TANGENT_45_DEGREES = 1.0;
    private static final boolean VERBOSE = 0;
    private static final double DISTANCE_THRESHOLD = 10.0;
    private static final double BACKWARD_DISTANCE_THRASHOLD = 5.0;
    private com.sun.javafx.tk.quantum.SwipeGestureRecognizer$SwipeRecognitionState state;
    com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker tracker;
    private com.sun.javafx.tk.quantum.ViewScene scene;

    // ========== МЕТОДЫ ==========

    SwipeGestureRecognizer(com.sun.javafx.tk.quantum.ViewScene arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$SwipeRecognitionState.IDLE, com.sun.javafx.tk.quantum.SwipeGestureRecognizer.state, com.sun.javafx.tk.quantum.SwipeGestureRecognizer.tracker, com.sun.javafx.tk.quantum.SwipeGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyBeginTouchEvent(long arg0, int arg1, boolean arg2, int arg3) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.params
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer.tracker
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyNextTouchEvent(long arg0, int arg1, long arg2, int arg3, int arg4, int arg5, int arg6) {
        // Байткод инструкций: 43
        // Вызовы методов: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.pressed, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.progress, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.released, java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer.tracker, com.sun.javafx.tk.quantum.SwipeGestureRecognizer.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyEndTouchEvent(long arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private javafx.event.EventType calcSwipeType(com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker arg0) {
        // Байткод инструкций: 163
        // Строковые константы: "com.sun.javafx.gestures.swipe...."
        // Числовые константы: 10.0, 0.577, 1.5, 5.0
        // Вызовы методов: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.getDistanceX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.getDistanceY, java.lang.Math.abs, java.lang.Integer.getInteger, java.lang.Integer.intValue и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.lengthX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.lengthY, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.maxDeviationY, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.maxDeviationX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.lastXMovement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void handleSwipeType(javafx.event.EventType arg0, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$CenterComputer arg1, int arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.tk.quantum.ViewScene.getAccessControlContext, java.security.AccessController.doPrivileged
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer.scene
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.Void lambda$handleSwipeType$0(javafx.event.EventType arg0, int arg1, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$CenterComputer arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 58
        // Вызовы методов: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$CenterComputer.getX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$CenterComputer.getY, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$CenterComputer.getAbsX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$CenterComputer.getAbsY, com.sun.javafx.tk.TKSceneListener.swipeEvent и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer.scene, com.sun.javafx.tk.quantum.ViewScene.sceneListener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
