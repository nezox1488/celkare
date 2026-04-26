package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/SwipeGestureRecognizer$TouchPointTracker.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class SwipeGestureRecognizer$TouchPointTracker {

    // ========== ПОЛЯ ==========
    long beginTime;
    long endTime;
    double beginX;
    double beginY;
    double endX;
    double endY;
    double beginAbsX;
    double beginAbsY;
    double endAbsX;
    double endAbsY;
    double lengthX;
    double lengthY;
    double maxDeviationX;
    double maxDeviationY;
    double lastXMovement;
    double lastYMovement;
    double lastX;
    double lastY;

    // ========== МЕТОДЫ ==========

    private SwipeGestureRecognizer$TouchPointTracker() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void start(long arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 24
        // Числовые константы: 1000000
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.beginX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.beginY, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.beginAbsX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.beginAbsY, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.lastX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void end(long arg0, double arg1, double arg2, double arg3, double arg4) {
        // Байткод инструкций: 23
        // Числовые константы: 1000000
        // Вызовы методов: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.progress
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.endX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.endY, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.endAbsX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.endAbsY, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.endTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void progress(long arg0, double arg1, double arg2) {
        // Байткод инструкций: 99
        // Вызовы методов: java.lang.Math.abs, java.lang.Math.signum и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.lastX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.lastY, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.lengthX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.lengthY, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.beginAbsX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double getDistanceX() {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.endX, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.beginX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getDistanceY() {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.endY, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.beginY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public long getDuration() {
        // Байткод инструкций: 6
        // Доступ к полям: com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.endTime, com.sun.javafx.tk.quantum.SwipeGestureRecognizer$TouchPointTracker.beginTime
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
