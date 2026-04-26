package javafx.animation;

// Декомпилировано с демаппингом из: javafx/animation/AnimationTimer.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class AnimationTimer {

    // ========== ПОЛЯ ==========
    private final com.sun.scenario.animation.AbstractPrimaryTimer timer;
    private final javafx.animation.AnimationTimer$AnimationTimerReceiver timerReceiver;
    private boolean active;
    private java.security.AccessControlContext accessCtrlCtx;

    // ========== МЕТОДЫ ==========

    public AnimationTimer() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, javafx.animation.AnimationTimer$AnimationTimerReceiver.<init>, com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.getPrimaryTimer
        // Доступ к полям: javafx.animation.AnimationTimer.timerReceiver, javafx.animation.AnimationTimer.accessCtrlCtx, javafx.animation.AnimationTimer.timer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    AnimationTimer(com.sun.scenario.animation.AbstractPrimaryTimer arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, javafx.animation.AnimationTimer$AnimationTimerReceiver.<init>
        // Доступ к полям: javafx.animation.AnimationTimer.timerReceiver, javafx.animation.AnimationTimer.accessCtrlCtx, javafx.animation.AnimationTimer.timer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void handle(long arg0);

    public void start() {
        // Байткод инструкций: 16
        // Вызовы методов: java.security.AccessController.getContext, com.sun.scenario.animation.AbstractPrimaryTimer.addAnimationTimer
        // Доступ к полям: javafx.animation.AnimationTimer.active, javafx.animation.AnimationTimer.accessCtrlCtx, javafx.animation.AnimationTimer.timer, javafx.animation.AnimationTimer.timerReceiver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop() {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.scenario.animation.AbstractPrimaryTimer.removeAnimationTimer
        // Доступ к полям: javafx.animation.AnimationTimer.active, javafx.animation.AnimationTimer.timer, javafx.animation.AnimationTimer.timerReceiver
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
