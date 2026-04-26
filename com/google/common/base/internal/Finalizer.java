package com.google.common.base.internal;

// Декомпилировано с демаппингом из: com/google/common/base/internal/Finalizer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Finalizer implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private static final java.util.logging.Logger logger;
    private static final java.lang.String FINALIZABLE_REFERENCE = "com.google.common.base.FinalizableReference";
    private final java.lang.ref.WeakReference finalizableReferenceClassReference;
    private final java.lang.ref.PhantomReference frqReference;
    private final java.lang.ref.ReferenceQueue queue;
    private static final java.lang.reflect.Field inheritableThreadLocals;

    // ========== МЕТОДЫ ==========

    public static void startFinalizer(java.lang.Class arg0, java.lang.ref.ReferenceQueue arg1, java.lang.ref.PhantomReference arg2) {
        // Байткод инструкций: 50
        // Строковые константы: "com.google.common.base.Finaliz...", "Expected com.google.common.bas...", "Failed to clear thread local v..."
        // Вызовы методов: java.lang.Class.getName, java.lang.String.equals, java.lang.IllegalArgumentException.<init>, com.google.common.base.internal.Finalizer.<init>, java.lang.Thread.<init>
        // Доступ к полям: com.google.common.base.internal.Finalizer.inheritableThreadLocals, com.google.common.base.internal.Finalizer.logger, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private Finalizer(java.lang.Class arg0, java.lang.ref.ReferenceQueue arg1, java.lang.ref.PhantomReference arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.WeakReference.<init>
        // Доступ к полям: com.google.common.base.internal.Finalizer.queue, com.google.common.base.internal.Finalizer.finalizableReferenceClassReference, com.google.common.base.internal.Finalizer.frqReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void run() {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.ref.ReferenceQueue.remove, com.google.common.base.internal.Finalizer.cleanUp
        // Доступ к полям: com.google.common.base.internal.Finalizer.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean cleanUp(java.lang.ref.Reference arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "Error cleaning up after refere..."
        // Вызовы методов: com.google.common.base.internal.Finalizer.getFinalizeReferentMethod, java.lang.ref.Reference.clear, java.lang.reflect.Method.invoke, java.util.logging.Logger.log, java.lang.ref.ReferenceQueue.poll
        // Доступ к полям: com.google.common.base.internal.Finalizer.frqReference, com.google.common.base.internal.Finalizer.logger, java.util.logging.Level.SEVERE, com.google.common.base.internal.Finalizer.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.reflect.Method getFinalizeReferentMethod() {
        // Байткод инструкций: 24
        // Строковые константы: "finalizeReferent"
        // Вызовы методов: java.lang.ref.WeakReference.get, java.lang.Class.getMethod, java.lang.AssertionError.<init>
        // Доступ к полям: com.google.common.base.internal.Finalizer.finalizableReferenceClassReference
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.reflect.Field getInheritableThreadLocalsField() {
        // Байткод инструкций: 19
        // Строковые константы: "inheritableThreadLocals", "Couldn't access Thread.inherit..."
        // Вызовы методов: java.lang.Class.getDeclaredField, java.lang.reflect.Field.setAccessible, java.util.logging.Logger.log
        // Доступ к полям: com.google.common.base.internal.Finalizer.logger, java.util.logging.Level.INFO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
