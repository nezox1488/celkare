package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/SimpleCache.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SimpleCache implements com.ibm.icu.impl.ICUCache {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_CAPACITY = 16;
    private volatile java.lang.ref.Reference cacheRef;
    private int type;
    private int capacity;

    // ========== МЕТОДЫ ==========

    public SimpleCache() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.SimpleCache.cacheRef, com.ibm.icu.impl.SimpleCache.type, com.ibm.icu.impl.SimpleCache.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleCache(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.impl.SimpleCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SimpleCache(int arg0, int arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.impl.SimpleCache.cacheRef, com.ibm.icu.impl.SimpleCache.type, com.ibm.icu.impl.SimpleCache.capacity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.ref.Reference.get, java.util.Map.get
        // Доступ к полям: com.ibm.icu.impl.SimpleCache.cacheRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: java.lang.ref.Reference.get, java.util.HashMap.<init>, java.util.Collections.synchronizedMap, java.lang.ref.WeakReference.<init>, java.lang.ref.SoftReference.<init>
        // Доступ к полям: com.ibm.icu.impl.SimpleCache.cacheRef, com.ibm.icu.impl.SimpleCache.capacity, com.ibm.icu.impl.SimpleCache.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: com.ibm.icu.impl.SimpleCache.cacheRef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
