package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/EvictingQueue.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public final class EvictingQueue extends com.google.common.collect.ForwardingQueue implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private final java.util.Queue delegate;
    final int maxSize;
    private static final long serialVersionUID = 0;

    // ========== МЕТОДЫ ==========

    private EvictingQueue(int arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "maxSize (%s) must >= 0"
        // Вызовы методов: com.google.common.collect.ForwardingQueue.<init>, com.google.common.base.Preconditions.checkArgument, java.util.ArrayDeque.<init>
        // Доступ к полям: com.google.common.collect.EvictingQueue.delegate, com.google.common.collect.EvictingQueue.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.google.common.collect.EvictingQueue create(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.EvictingQueue.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int remainingCapacity() {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.EvictingQueue.size
        // Доступ к полям: com.google.common.collect.EvictingQueue.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.util.Queue delegate() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.EvictingQueue.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean offer(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.EvictingQueue.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean add(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.EvictingQueue.size, java.util.Queue.remove, java.util.Queue.add
        // Доступ к полям: com.google.common.collect.EvictingQueue.maxSize, com.google.common.collect.EvictingQueue.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean addAll(java.util.Collection arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Collection.size, com.google.common.collect.EvictingQueue.clear, com.google.common.collect.Iterables.skip, com.google.common.collect.Iterables.addAll, com.google.common.collect.EvictingQueue.standardAddAll
        // Доступ к полям: com.google.common.collect.EvictingQueue.maxSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean contains(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.EvictingQueue.delegate, com.google.common.base.Preconditions.checkNotNull, java.util.Queue.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.EvictingQueue.delegate, com.google.common.base.Preconditions.checkNotNull, java.util.Queue.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected java.util.Collection delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.EvictingQueue.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.EvictingQueue.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
