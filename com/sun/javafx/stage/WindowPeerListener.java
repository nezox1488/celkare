package com.sun.javafx.stage;

// Декомпилировано с демаппингом из: com/sun/javafx/stage/WindowPeerListener.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class WindowPeerListener implements com.sun.javafx.tk.TKStageListener {

    // ========== ПОЛЯ ==========
    private final javafx.stage.Window window;

    // ========== МЕТОДЫ ==========

    public WindowPeerListener(javafx.stage.Window arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.stage.WindowPeerListener.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedLocation(float arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.stage.WindowHelper.notifyLocationChanged
        // Доступ к полям: com.sun.javafx.stage.WindowPeerListener.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedSize(float arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.stage.WindowHelper.notifySizeChanged
        // Доступ к полям: com.sun.javafx.stage.WindowPeerListener.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedScale(float arg0, float arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.stage.WindowHelper.notifyScaleChanged
        // Доступ к полям: com.sun.javafx.stage.WindowPeerListener.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedFocused(boolean arg0, com.sun.javafx.tk.FocusCause arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.javafx.stage.WindowHelper.setFocused
        // Доступ к полям: com.sun.javafx.stage.WindowPeerListener.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedIconified(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedMaximized(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedResizable(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedFullscreen(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedAlwaysOnTop(boolean arg0) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void changedScreen(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.stage.WindowHelper.getWindowAccessor, com.sun.javafx.stage.WindowHelper$WindowAccessor.notifyScreenChanged
        // Доступ к полям: com.sun.javafx.stage.WindowPeerListener.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closing() {
        // Байткод инструкций: 10
        // Вызовы методов: javafx.stage.WindowEvent.<init>, javafx.event.Event.fireEvent
        // Доступ к полям: com.sun.javafx.stage.WindowPeerListener.window, javafx.stage.WindowEvent.WINDOW_CLOSE_REQUEST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void closed() {
        // Байткод инструкций: 9
        // Вызовы методов: javafx.stage.Window.isShowing, javafx.stage.Window.hide
        // Доступ к полям: com.sun.javafx.stage.WindowPeerListener.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void focusUngrab() {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.javafx.stage.FocusUngrabEvent.<init>, javafx.event.Event.fireEvent
        // Доступ к полям: com.sun.javafx.stage.WindowPeerListener.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
