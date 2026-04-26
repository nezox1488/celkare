package com.sun.javafx.application;

// Декомпилировано с демаппингом из: com/sun/javafx/application/LauncherImpl$1.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

class LauncherImpl$1 implements com.sun.javafx.application.PlatformImpl$FinishListener {

    // ========== ПОЛЯ ==========
    final java.util.concurrent.atomic.AtomicBoolean val$startCalled;
    final java.util.concurrent.CountDownLatch val$shutdownLatch;
    final java.util.concurrent.atomic.AtomicBoolean val$pStartCalled;
    final java.util.concurrent.CountDownLatch val$pShutdownLatch;
    final java.util.concurrent.atomic.AtomicBoolean val$exitCalled;

    // ========== МЕТОДЫ ==========

    LauncherImpl$1(java.util.concurrent.atomic.AtomicBoolean arg0, java.util.concurrent.CountDownLatch arg1, java.util.concurrent.atomic.AtomicBoolean arg2, java.util.concurrent.CountDownLatch arg3, java.util.concurrent.atomic.AtomicBoolean arg4) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.application.LauncherImpl$1.val$startCalled, com.sun.javafx.application.LauncherImpl$1.val$shutdownLatch, com.sun.javafx.application.LauncherImpl$1.val$pStartCalled, com.sun.javafx.application.LauncherImpl$1.val$pShutdownLatch, com.sun.javafx.application.LauncherImpl$1.val$exitCalled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void idle(boolean arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.get, java.util.concurrent.CountDownLatch.countDown
        // Доступ к полям: com.sun.javafx.application.LauncherImpl$1.val$startCalled, com.sun.javafx.application.LauncherImpl$1.val$shutdownLatch, com.sun.javafx.application.LauncherImpl$1.val$pStartCalled, com.sun.javafx.application.LauncherImpl$1.val$pShutdownLatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void exitCalled() {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.concurrent.atomic.AtomicBoolean.set, java.util.concurrent.CountDownLatch.countDown
        // Доступ к полям: com.sun.javafx.application.LauncherImpl$1.val$exitCalled, com.sun.javafx.application.LauncherImpl$1.val$shutdownLatch
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
