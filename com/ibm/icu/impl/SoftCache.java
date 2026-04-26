package com.ibm.icu.impl;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/SoftCache.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class SoftCache extends com.ibm.icu.impl.CacheBase {

    // ========== ПОЛЯ ==========
    private java.util.concurrent.ConcurrentHashMap map;

    // ========== МЕТОДЫ ==========

    public SoftCache() {
        // Байткод инструкций: 8
        // Вызовы методов: com.ibm.icu.impl.CacheBase.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: com.ibm.icu.impl.SoftCache.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final java.lang.Object getInstance(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 80
        // Вызовы методов: java.util.concurrent.ConcurrentHashMap.get, com.ibm.icu.impl.CacheValue.isNull, com.ibm.icu.impl.CacheValue.get, com.ibm.icu.impl.SoftCache.createInstance, com.ibm.icu.impl.CacheValue.resetIfCleared и другие...
        // Доступ к полям: com.ibm.icu.impl.SoftCache.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
