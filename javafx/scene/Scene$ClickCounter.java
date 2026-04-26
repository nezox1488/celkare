package javafx.scene;

// Декомпилировано с демаппингом из: javafx/scene/Scene$ClickCounter.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class Scene$ClickCounter {

    // ========== ПОЛЯ ==========
    com.sun.javafx.tk.Toolkit toolkit;
    private int count;
    private boolean out;
    private boolean still;
    private javafx.animation.Timeline timeout;
    private double pressedX;
    private double pressedY;

    // ========== МЕТОДЫ ==========

    Scene$ClickCounter() {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>, com.sun.javafx.tk.Toolkit.getToolkit
        // Доступ к полям: javafx.scene.Scene$ClickCounter.toolkit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void inc() {
        // Байткод инструкций: 7
        // Доступ к полям: javafx.scene.Scene$ClickCounter.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int get() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Scene$ClickCounter.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private boolean isStill() {
        // Байткод инструкций: 3
        // Доступ к полям: javafx.scene.Scene$ClickCounter.still
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Scene$ClickCounter.stopTimeout
        // Доступ к полям: javafx.scene.Scene$ClickCounter.count
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void out() {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.scene.Scene$ClickCounter.stopTimeout
        // Доступ к полям: javafx.scene.Scene$ClickCounter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void applyOut() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.scene.Scene$ClickCounter.clear
        // Доступ к полям: javafx.scene.Scene$ClickCounter.out
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void moved(double arg0, double arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Math.abs, com.sun.javafx.tk.Toolkit.getMultiClickMaxX, com.sun.javafx.tk.Toolkit.getMultiClickMaxY, javafx.scene.Scene$ClickCounter.out
        // Доступ к полям: javafx.scene.Scene$ClickCounter.pressedX, javafx.scene.Scene$ClickCounter.toolkit, javafx.scene.Scene$ClickCounter.pressedY, javafx.scene.Scene$ClickCounter.still
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void start(double arg0, double arg1) {
        // Байткод инструкций: 47
        // Вызовы методов: javafx.animation.Timeline.stop, javafx.animation.Timeline.<init>, javafx.animation.Timeline.getKeyFrames, com.sun.javafx.tk.Toolkit.getMultiClickTime, javafx.util.Duration.<init>
        // Доступ к полям: javafx.scene.Scene$ClickCounter.pressedX, javafx.scene.Scene$ClickCounter.pressedY, javafx.scene.Scene$ClickCounter.out, javafx.scene.Scene$ClickCounter.timeout, javafx.scene.Scene$ClickCounter.toolkit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void stopTimeout() {
        // Байткод инструкций: 11
        // Вызовы методов: javafx.animation.Timeline.stop
        // Доступ к полям: javafx.scene.Scene$ClickCounter.timeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void lambda$start$0(javafx.event.ActionEvent arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: javafx.scene.Scene$ClickCounter.out, javafx.scene.Scene$ClickCounter.timeout
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
