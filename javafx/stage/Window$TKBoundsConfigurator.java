package javafx.stage;

// Декомпилировано с демаппингом из: javafx/stage/Window$TKBoundsConfigurator.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class Window$TKBoundsConfigurator implements com.sun.javafx.tk.TKPulseListener {

    // ========== ПОЛЯ ==========
    private double renderScaleX;
    private double renderScaleY;
    private double x;
    private double y;
    private float xGravity;
    private float yGravity;
    private double windowWidth;
    private double windowHeight;
    private double clientWidth;
    private double clientHeight;
    private boolean dirty;
    final javafx.stage.Window this$0;

    // ========== МЕТОДЫ ==========

    public Window$TKBoundsConfigurator(javafx.stage.Window arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, javafx.stage.Window$TKBoundsConfigurator.reset
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.this$0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRenderScaleX(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.setDirty
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.renderScaleX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setRenderScaleY(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.setDirty
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.renderScaleY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setX(double arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.setDirty
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.x, javafx.stage.Window$TKBoundsConfigurator.xGravity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setY(double arg0, float arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.setDirty
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.y, javafx.stage.Window$TKBoundsConfigurator.yGravity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWindowWidth(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.setDirty
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.windowWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setWindowHeight(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.setDirty
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.windowHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setClientWidth(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.setDirty
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.clientWidth
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setClientHeight(double arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.setDirty
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.clientHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setLocation(double arg0, double arg1, float arg2, float arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.setDirty
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.x, javafx.stage.Window$TKBoundsConfigurator.y, javafx.stage.Window$TKBoundsConfigurator.xGravity, javafx.stage.Window$TKBoundsConfigurator.yGravity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSize(double arg0, double arg1, double arg2, double arg3) {
        // Байткод инструкций: 15
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.setDirty
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.windowWidth, javafx.stage.Window$TKBoundsConfigurator.windowHeight, javafx.stage.Window$TKBoundsConfigurator.clientWidth, javafx.stage.Window$TKBoundsConfigurator.clientHeight
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void apply() {
        // Байткод инструкций: 101
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.reset, java.lang.Double.isNaN, com.sun.javafx.tk.TKStage.setBounds и другие...
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.dirty, javafx.stage.Window$TKBoundsConfigurator.this$0, javafx.stage.Window.peer, javafx.stage.Window$TKBoundsConfigurator.x, javafx.stage.Window$TKBoundsConfigurator.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void pulse() {
        // Байткод инструкций: 3
        // Вызовы методов: javafx.stage.Window$TKBoundsConfigurator.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reset() {
        // Байткод инструкций: 34
        // Числовые константы: NaN, NaN, -1.0, -1.0, -1.0 и еще 1
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.renderScaleX, javafx.stage.Window$TKBoundsConfigurator.renderScaleY, javafx.stage.Window$TKBoundsConfigurator.x, javafx.stage.Window$TKBoundsConfigurator.y, javafx.stage.Window$TKBoundsConfigurator.xGravity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void setDirty() {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.javafx.tk.Toolkit.getToolkit, com.sun.javafx.tk.Toolkit.requestNextPulse
        // Доступ к полям: javafx.stage.Window$TKBoundsConfigurator.dirty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
