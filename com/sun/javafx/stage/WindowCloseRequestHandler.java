package com.sun.javafx.stage;

// Декомпилировано с демаппингом из: com/sun/javafx/stage/WindowCloseRequestHandler.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class WindowCloseRequestHandler extends com.sun.javafx.event.BasicEventDispatcher {

    // ========== ПОЛЯ ==========
    private final javafx.stage.Window window;

    // ========== МЕТОДЫ ==========

    public WindowCloseRequestHandler(javafx.stage.Window arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.event.BasicEventDispatcher.<init>
        // Доступ к полям: com.sun.javafx.stage.WindowCloseRequestHandler.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.Event dispatchBubblingEvent(javafx.event.Event arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: javafx.event.Event.getEventType, javafx.stage.Window.hide, javafx.event.Event.consume
        // Доступ к полям: javafx.stage.WindowEvent.WINDOW_CLOSE_REQUEST, com.sun.javafx.stage.WindowCloseRequestHandler.window
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
