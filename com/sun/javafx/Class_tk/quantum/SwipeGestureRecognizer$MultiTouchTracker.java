package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/SwipeGestureRecognizer$MultiTouchTracker.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class SwipeGestureRecognizer$MultiTouchTracker {

    // ========== ПОЛЯ ==========
    com.sun.javafx.tk.quantum.SwipeGestureRecognizer$SwipeRecognitionState state;
    java.util.Map trackers;
    com.sun.javafx.tk.quantum.SwipeGestureRecognizer$CenterComputer field147;
    int modifiers;
    boolean direct;
    private int touchCount;
    private int currentTouchCount;
    private javafx.event.EventType type;
    final com.sun.javafx.tk.quantum.SwipeGestureRecognizer this$0;

    // ========== МЕТОДЫ ==========

    private SwipeGestureRecognizer$MultiTouchTracker(com.sun.javafx.tk.quantum.SwipeGestureRecognizer arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$CenterComputer.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.this$0, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$SwipeRecognitionState.IDLE, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.state, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.trackers, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.cc
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void params(int arg0, boolean arg1) {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.modifiers, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.direct
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pressed(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 50
        // Вызовы методов: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$SwipeRecognitionState.ordinal, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.<init>, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.start, java.lang.Long.valueOf, java.util.Map.put
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.currentTouchCount, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$1.$SwitchMap$com$sun$javafx$tk$quantum$SwipeGestureRecognizer$SwipeRecognitionState, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.state, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$SwipeRecognitionState.ADDING, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.trackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void released(long arg0, long arg1, int arg2, int arg3, int arg4, int arg5) {
        // Байткод инструкций: 137
        // Строковые константы: "Error in swipe gesture recogni...", "Error in swipe gesture recogni..."
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.get, java.lang.RuntimeException.<init>, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.end, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$CenterComputer.add и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.state, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$SwipeRecognitionState.FAILURE, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.trackers, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.cc, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.beginX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void progress(long arg0, long arg1, int arg2, int arg3) {
        // Байткод инструкций: 32
        // Строковые константы: "Error in swipe gesture recogni..."
        // Вызовы методов: java.lang.Long.valueOf, java.util.Map.get, java.lang.RuntimeException.<init>, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.progress
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.state, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$SwipeRecognitionState.FAILURE, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.trackers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void reset() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Map.clear, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$CenterComputer.reset
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.trackers, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.cc, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$SwipeRecognitionState.IDLE, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$MultiTouchTracker.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
