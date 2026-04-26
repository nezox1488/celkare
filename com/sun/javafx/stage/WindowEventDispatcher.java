package com.sun.javafx.stage;

// Декомпилировано с демаппингом из: com/sun/javafx/stage/WindowEventDispatcher.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class WindowEventDispatcher extends com.sun.javafx.event.CompositeEventDispatcher {

    // ========== ПОЛЯ ==========
    private final com.sun.javafx.event.EventRedirector eventRedirector;
    private final com.sun.javafx.stage.WindowCloseRequestHandler windowCloseRequestHandler;
    private final com.sun.javafx.event.EventHandlerManager eventHandlerManager;

    // ========== МЕТОДЫ ==========

    public WindowEventDispatcher(javafx.stage.Window arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.event.EventRedirector.<init>, com.sun.javafx.stage.WindowCloseRequestHandler.<init>, com.sun.javafx.event.EventHandlerManager.<init>, com.sun.javafx.stage.WindowEventDispatcher.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public WindowEventDispatcher(com.sun.javafx.event.EventRedirector arg0, com.sun.javafx.stage.WindowCloseRequestHandler arg1, com.sun.javafx.event.EventHandlerManager arg2) {
        // Байткод инструкций: 18
        // Вызовы методов: com.sun.javafx.event.CompositeEventDispatcher.<init>, com.sun.javafx.event.EventRedirector.insertNextDispatcher, com.sun.javafx.stage.WindowCloseRequestHandler.insertNextDispatcher
        // Доступ к полям: com.sun.javafx.stage.WindowEventDispatcher.eventRedirector, com.sun.javafx.stage.WindowEventDispatcher.windowCloseRequestHandler, com.sun.javafx.stage.WindowEventDispatcher.eventHandlerManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.javafx.event.EventRedirector getEventRedirector() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.stage.WindowEventDispatcher.eventRedirector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.stage.WindowCloseRequestHandler getWindowCloseRequestHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.stage.WindowEventDispatcher.windowCloseRequestHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final com.sun.javafx.event.EventHandlerManager getEventHandlerManager() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.stage.WindowEventDispatcher.eventHandlerManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.event.BasicEventDispatcher getFirstDispatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.stage.WindowEventDispatcher.eventRedirector
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.javafx.event.BasicEventDispatcher getLastDispatcher() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.stage.WindowEventDispatcher.eventHandlerManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
