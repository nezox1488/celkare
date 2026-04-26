package com.ibm.icu.impl.coll;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/coll/SharedObject.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SharedObject implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private java.util.concurrent.atomic.AtomicInteger refCount;

    // ========== МЕТОДЫ ==========

    public SharedObject() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, java.util.concurrent.atomic.AtomicInteger.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.SharedObject.refCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.impl.coll.SharedObject clone() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.Object.clone, com.ibm.icu.util.ICUCloneNotSupportedException.<init>, java.util.concurrent.atomic.AtomicInteger.<init>
        // Доступ к полям: com.ibm.icu.impl.coll.SharedObject.refCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void addRef() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.incrementAndGet
        // Доступ к полям: com.ibm.icu.impl.coll.SharedObject.refCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void removeRef() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.decrementAndGet
        // Доступ к полям: com.ibm.icu.impl.coll.SharedObject.refCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final int getRefCount() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.atomic.AtomicInteger.get
        // Доступ к полям: com.ibm.icu.impl.coll.SharedObject.refCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public final void deleteIfZeroRefCount() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.ibm.icu.impl.coll.SharedObject.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
