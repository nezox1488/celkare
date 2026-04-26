package com.google.common.base;

// Декомпилировано с демаппингом из: com/google/common/base/FinalizableReferenceQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class FinalizableReferenceQueue implements java.io.Closeable {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;
    private static final java.lang.String FINALIZER_CLASS_NAME = "com.google.common.base.internal.Finalizer";
    private static final java.lang.reflect.Method startFinalizer;
    final java.lang.ref.ReferenceQueue queue;
    final java.lang.ref.PhantomReference frqRef;
    final boolean threadStarted;

    // ========== МЕТОДЫ ==========

    public FinalizableReferenceQueue() {
        // Байткод инструкций: 61
        // Строковые константы: "Failed to start reference fina..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.ReferenceQueue.<init>, java.lang.ref.PhantomReference.<init>, java.lang.reflect.Method.invoke, java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.google.common.base.FinalizableReferenceQueue.queue, com.google.common.base.FinalizableReferenceQueue.frqRef, com.google.common.base.FinalizableReferenceQueue.startFinalizer, com.google.common.base.FinalizableReferenceQueue.logger, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.ref.PhantomReference.enqueue, com.google.common.base.FinalizableReferenceQueue.cleanUp
        // Доступ к полям: com.google.common.base.FinalizableReferenceQueue.frqRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void cleanUp() {
        // Байткод инструкций: 29
        // Строковые константы: "Error cleaning up after refere..."
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, java.lang.ref.Reference.clear, com.google.common.base.FinalizableReference.finalizeReferent, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.base.FinalizableReferenceQueue.threadStarted, com.google.common.base.FinalizableReferenceQueue.queue, com.google.common.base.FinalizableReferenceQueue.logger, java.util.logging.Level.SEVERE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Class loadFinalizer(com.google.common.base.FinalizableReferenceQueue$FinalizerLoader[] arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: com.google.common.base.FinalizableReferenceQueue$FinalizerLoader.loadFinalizer, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.reflect.Method getStartFinalizer(java.lang.Class arg0) {
        // Байткод инструкций: 27
        // Строковые константы: "startFinalizer"
        // Вызовы методов: java.lang.Class.getMethod, java.lang.AssertionError.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.logging.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: com.google.common.base.FinalizableReferenceQueue.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
