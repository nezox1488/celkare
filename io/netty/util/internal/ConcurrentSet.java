package io.netty.util.internal;

// Декомпилировано с демаппингом из: io/netty/util/internal/ConcurrentSet.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class ConcurrentSet extends java.util.AbstractSet implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -6761513279741915432;
    private final java.util.concurrent.ConcurrentMap map;

    // ========== МЕТОДЫ ==========

    public ConcurrentSet() {
        // Байткод инструкций: 6
        // Вызовы методов: java.util.AbstractSet.<init>, io.netty.util.internal.PlatformDependent.newConcurrentHashMap
        // Доступ к полям: io.netty.util.internal.ConcurrentSet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.size
        // Доступ к полям: io.netty.util.internal.ConcurrentSet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentMap.containsKey
        // Доступ к полям: io.netty.util.internal.ConcurrentSet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.concurrent.ConcurrentMap.putIfAbsent
        // Доступ к полям: io.netty.util.internal.ConcurrentSet.map, java.lang.Boolean.TRUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.concurrent.ConcurrentMap.remove
        // Доступ к полям: io.netty.util.internal.ConcurrentSet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.concurrent.ConcurrentMap.clear
        // Доступ к полям: io.netty.util.internal.ConcurrentSet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.concurrent.ConcurrentMap.keySet, java.util.Set.iterator
        // Доступ к полям: io.netty.util.internal.ConcurrentSet.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
