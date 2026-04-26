package com.sun.util.reentrant;

// Декомпилировано с демаппингом из: com/sun/util/reentrant/ReentrantContextProvider.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public abstract class ReentrantContextProvider {

    // ========== ПОЛЯ ==========
    static final byte USAGE_TL_INACTIVE = 0;
    static final byte USAGE_TL_IN_USE = 1;
    static final byte USAGE_CLQ = 2;
    public static final int REF_HARD = 0;
    public static final int REF_SOFT = 1;
    public static final int REF_WEAK = 2;
    private final int refType;

    // ========== МЕТОДЫ ==========

    protected ReentrantContextProvider(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.util.reentrant.ReentrantContextProvider.refType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract com.sun.util.reentrant.ReentrantContext newContext();

    public abstract com.sun.util.reentrant.ReentrantContext acquire();

    public abstract void release(com.sun.util.reentrant.ReentrantContext arg0);

    protected final java.lang.ref.Reference getOrCreateReference(com.sun.util.reentrant.ReentrantContext arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.util.reentrant.ReentrantContextProvider$HardReference.<init>, java.lang.ref.SoftReference.<init>, java.lang.ref.WeakReference.<init>
        // Доступ к полям: com.sun.util.reentrant.ReentrantContext.reference, com.sun.util.reentrant.ReentrantContextProvider.refType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
