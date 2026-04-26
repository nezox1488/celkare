package com.sun.util.reentrant;

// Декомпилировано с демаппингом из: com/sun/util/reentrant/ReentrantContextProviderCLQ.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class ReentrantContextProviderCLQ extends com.sun.util.reentrant.ReentrantContextProvider {

    // ========== ПОЛЯ ==========
    private final java.util.concurrent.ConcurrentLinkedQueue ctxQueue;

    // ========== МЕТОДЫ ==========

    public ReentrantContextProviderCLQ(int arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.sun.util.reentrant.ReentrantContextProvider.<init>, java.util.concurrent.ConcurrentLinkedQueue.<init>
        // Доступ к полям: com.sun.util.reentrant.ReentrantContextProviderCLQ.ctxQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.util.reentrant.ReentrantContext acquire() {
        // Байткод инструкций: 31
        // Вызовы методов: java.util.concurrent.ConcurrentLinkedQueue.poll, java.lang.ref.Reference.get, com.sun.util.reentrant.ReentrantContextProviderCLQ.newContext
        // Доступ к полям: com.sun.util.reentrant.ReentrantContextProviderCLQ.ctxQueue, com.sun.util.reentrant.ReentrantContext.usage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void release(com.sun.util.reentrant.ReentrantContext arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.sun.util.reentrant.ReentrantContextProviderCLQ.getOrCreateReference, java.util.concurrent.ConcurrentLinkedQueue.offer
        // Доступ к полям: com.sun.util.reentrant.ReentrantContext.usage, com.sun.util.reentrant.ReentrantContextProviderCLQ.ctxQueue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
