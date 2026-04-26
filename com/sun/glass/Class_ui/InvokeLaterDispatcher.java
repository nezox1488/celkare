package com.sun.glass.ui;

// Декомпилировано с демаппингом из: com/sun/glass/ui/InvokeLaterDispatcher.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class InvokeLaterDispatcher extends java.lang.Thread {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.BlockingDeque deque;
    private final java.lang.Object LOCK;
    private boolean nestedEventLoopEntered;
    private volatile boolean leavingNestedEventLoop;
    private final com.sun.glass.ui.InvokeLaterDispatcher$InvokeLaterSubmitter invokeLaterSubmitter;

    // ========== МЕТОДЫ ==========

    public InvokeLaterDispatcher(com.sun.glass.ui.InvokeLaterDispatcher$InvokeLaterSubmitter arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "InvokeLaterDispatcher", "InvokeLaterLock"
        // Вызовы методов: java.lang.Thread.<init>, java.util.concurrent.LinkedBlockingDeque.<init>, java.lang.StringBuilder.<init>, com.sun.glass.ui.InvokeLaterDispatcher.setDaemon
        // Доступ к полям: com.sun.glass.ui.InvokeLaterDispatcher.deque, com.sun.glass.ui.InvokeLaterDispatcher.LOCK, com.sun.glass.ui.InvokeLaterDispatcher.nestedEventLoopEntered, com.sun.glass.ui.InvokeLaterDispatcher.leavingNestedEventLoop, com.sun.glass.ui.InvokeLaterDispatcher.invokeLaterSubmitter
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 97
        // Вызовы методов: java.util.concurrent.BlockingDeque.takeFirst, java.util.concurrent.BlockingDeque.addFirst, java.lang.Object.wait, com.sun.glass.ui.InvokeLaterDispatcher$Future.<init>, com.sun.glass.ui.InvokeLaterDispatcher$InvokeLaterSubmitter.submitForLaterInvocation и другие...
        // Доступ к полям: com.sun.glass.ui.InvokeLaterDispatcher.deque, com.sun.glass.ui.InvokeLaterDispatcher.leavingNestedEventLoop, com.sun.glass.ui.InvokeLaterDispatcher.LOCK, com.sun.glass.ui.InvokeLaterDispatcher.invokeLaterSubmitter, com.sun.glass.ui.InvokeLaterDispatcher.nestedEventLoopEntered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invokeAndWait(java.lang.Runnable arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: com.sun.glass.ui.InvokeLaterDispatcher$Future.<init>, com.sun.glass.ui.InvokeLaterDispatcher$InvokeLaterSubmitter.submitForLaterInvocation, com.sun.glass.ui.InvokeLaterDispatcher$Future.isDone, java.lang.Object.wait
        // Доступ к полям: com.sun.glass.ui.InvokeLaterDispatcher.invokeLaterSubmitter, com.sun.glass.ui.InvokeLaterDispatcher.LOCK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void invokeLater(java.lang.Runnable arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.BlockingDeque.addLast
        // Доступ к полям: com.sun.glass.ui.InvokeLaterDispatcher.deque
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyEnteringNestedEventLoop() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.notifyAll
        // Доступ к полям: com.sun.glass.ui.InvokeLaterDispatcher.LOCK, com.sun.glass.ui.InvokeLaterDispatcher.nestedEventLoopEntered
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyLeavingNestedEventLoop() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.notifyAll
        // Доступ к полям: com.sun.glass.ui.InvokeLaterDispatcher.LOCK, com.sun.glass.ui.InvokeLaterDispatcher.leavingNestedEventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void notifyLeftNestedEventLoop() {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.notifyAll
        // Доступ к полям: com.sun.glass.ui.InvokeLaterDispatcher.LOCK, com.sun.glass.ui.InvokeLaterDispatcher.leavingNestedEventLoop
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
