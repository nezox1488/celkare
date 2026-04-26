package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/EventLoop.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class EventLoop {

    // ========== ПОЛЯ ==========
    private static final java.util.Deque stack;
    private com.sun.glass.ui.EventLoop$State state;
    private java.lang.Object returnValue;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    EventLoop() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Object.<init>, com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.EventLoop$State.IDLE, com.sun.glass.ui.EventLoop.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.glass.ui.EventLoop$State getState() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread
        // Доступ к полям: com.sun.glass.ui.EventLoop.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object enter() {
        // Байткод инструкций: 111
        // Строковые константы: "The event loop object isn't id...", "Internal inconsistency - wrong...", "Internal inconsistency - corru..." и еще 1
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.EventLoop$State.equals, java.lang.IllegalStateException.<init>, java.util.Deque.push, com.sun.glass.ui.Application.enterNestedEventLoop и другие...
        // Доступ к полям: com.sun.glass.ui.EventLoop.state, com.sun.glass.ui.EventLoop$State.IDLE, com.sun.glass.ui.EventLoop$State.ACTIVE, com.sun.glass.ui.EventLoop.stack, com.sun.glass.ui.EventLoop.$assertionsDisabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void leave(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Строковые константы: "The event loop object isn't ac..."
        // Вызовы методов: com.sun.glass.ui.Application.checkEventThread, com.sun.glass.ui.EventLoop$State.equals, java.lang.IllegalStateException.<init>, java.util.Deque.peek, com.sun.glass.ui.Application.leaveNestedEventLoop
        // Доступ к полям: com.sun.glass.ui.EventLoop.state, com.sun.glass.ui.EventLoop$State.ACTIVE, com.sun.glass.ui.EventLoop$State.LEAVING, com.sun.glass.ui.EventLoop.returnValue, com.sun.glass.ui.EventLoop.stack
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$enter$0() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Deque.peek, com.sun.glass.ui.EventLoop$State.equals, com.sun.glass.ui.Application.leaveNestedEventLoop
        // Доступ к полям: com.sun.glass.ui.EventLoop.stack, com.sun.glass.ui.EventLoop.state, com.sun.glass.ui.EventLoop$State.LEAVING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
