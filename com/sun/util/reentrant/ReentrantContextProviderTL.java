package com.sun.util.reentrant;

// Декомпилировано с демаппингом из: com/sun/util/reentrant/ReentrantContextProviderTL.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class ReentrantContextProviderTL extends com.sun.util.reentrant.ReentrantContextProvider {

    // ========== ПОЛЯ ==========
    private final java.lang.ThreadLocal ctxTL;
    private final com.sun.util.reentrant.ReentrantContextProviderCLQ ctxProviderCLQ;

    // ========== МЕТОДЫ ==========

    public ReentrantContextProviderTL(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.util.reentrant.ReentrantContextProviderTL.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ReentrantContextProviderTL(int arg0, int arg1) {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.util.reentrant.ReentrantContextProvider.<init>, java.lang.ThreadLocal.<init>, com.sun.util.reentrant.ReentrantContextProviderTL$1.<init>
        // Доступ к полям: com.sun.util.reentrant.ReentrantContextProviderTL.ctxTL, com.sun.util.reentrant.ReentrantContextProviderTL.ctxProviderCLQ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final com.sun.util.reentrant.ReentrantContext acquire() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.ref.Reference.get, com.sun.util.reentrant.ReentrantContextProviderTL.newContext, com.sun.util.reentrant.ReentrantContextProviderTL.getOrCreateReference, java.lang.ThreadLocal.set
        // Доступ к полям: com.sun.util.reentrant.ReentrantContextProviderTL.ctxTL, com.sun.util.reentrant.ReentrantContext.usage, com.sun.util.reentrant.ReentrantContextProviderTL.ctxProviderCLQ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void release(com.sun.util.reentrant.ReentrantContext arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.util.reentrant.ReentrantContextProviderCLQ.release
        // Доступ к полям: com.sun.util.reentrant.ReentrantContext.usage, com.sun.util.reentrant.ReentrantContextProviderTL.ctxProviderCLQ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
