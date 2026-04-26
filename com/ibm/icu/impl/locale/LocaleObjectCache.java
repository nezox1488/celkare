package com.ibm.icu.impl.locale;

// Декомпилировано с демаппингом из: com/ibm/icu/impl/locale/LocaleObjectCache.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class LocaleObjectCache {

    // ========== ПОЛЯ ==========
    private java.util.concurrent.ConcurrentHashMap _map;
    private java.lang.ref.ReferenceQueue _queue;

    // ========== МЕТОДЫ ==========

    public LocaleObjectCache() {
        // Байткод инструкций: 6
        // Числовые константы: 0.75
        // Вызовы методов: com.ibm.icu.impl.locale.LocaleObjectCache.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LocaleObjectCache(int arg0, float arg1, int arg2) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.lang.ref.ReferenceQueue.<init>, java.util.concurrent.ConcurrentHashMap.<init>
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleObjectCache._queue, com.ibm.icu.impl.locale.LocaleObjectCache._map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: com.ibm.icu.impl.locale.LocaleObjectCache.cleanStaleEntries, java.util.concurrent.ConcurrentHashMap.get, com.ibm.icu.impl.locale.LocaleObjectCache$CacheEntry.get, com.ibm.icu.impl.locale.LocaleObjectCache.normalizeKey, com.ibm.icu.impl.locale.LocaleObjectCache.createObject и другие...
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleObjectCache._map, com.ibm.icu.impl.locale.LocaleObjectCache._queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void cleanStaleEntries() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, com.ibm.icu.impl.locale.LocaleObjectCache$CacheEntry.getKey, java.util.concurrent.ConcurrentHashMap.remove
        // Доступ к полям: com.ibm.icu.impl.locale.LocaleObjectCache._queue, com.ibm.icu.impl.locale.LocaleObjectCache._map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.lang.Object createObject(java.lang.Object arg0);

    protected java.lang.Object normalizeKey(java.lang.Object arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
