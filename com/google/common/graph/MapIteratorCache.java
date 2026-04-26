package com.google.common.graph;

// Декомпилировано с демаппингом из: com/google/common/graph/MapIteratorCache.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

class MapIteratorCache {

    // ========== ПОЛЯ ==========
    private final java.util.Map backingMap;
    private transient java.util.Map$Entry entrySetCache;

    // ========== МЕТОДЫ ==========

    MapIteratorCache(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, com.google.common.base.Preconditions.checkNotNull
        // Доступ к полям: com.google.common.graph.MapIteratorCache.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: com.google.common.graph.MapIteratorCache.clearCache, java.util.Map.put
        // Доступ к полям: com.google.common.graph.MapIteratorCache.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: com.google.common.graph.MapIteratorCache.clearCache, java.util.Map.remove
        // Доступ к полям: com.google.common.graph.MapIteratorCache.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.graph.MapIteratorCache.clearCache, java.util.Map.clear
        // Доступ к полям: com.google.common.graph.MapIteratorCache.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: com.google.common.graph.MapIteratorCache.getIfCached, com.google.common.graph.MapIteratorCache.getWithoutCaching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.Object getWithoutCaching(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.Map.get
        // Доступ к полям: com.google.common.graph.MapIteratorCache.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.common.graph.MapIteratorCache.getIfCached, java.util.Map.containsKey
        // Доступ к полям: com.google.common.graph.MapIteratorCache.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final java.util.Set unmodifiableKeySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.graph.MapIteratorCache$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object getIfCached(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.Map$Entry.getKey, java.util.Map$Entry.getValue
        // Доступ к полям: com.google.common.graph.MapIteratorCache.entrySetCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void clearCache() {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.graph.MapIteratorCache.entrySetCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Map access$000(com.google.common.graph.MapIteratorCache arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.graph.MapIteratorCache.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.util.Map$Entry access$102(com.google.common.graph.MapIteratorCache arg0, java.util.Map$Entry arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.graph.MapIteratorCache.entrySetCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
