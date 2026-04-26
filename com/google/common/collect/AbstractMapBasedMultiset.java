package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/AbstractMapBasedMultiset.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

abstract class AbstractMapBasedMultiset extends com.google.common.collect.AbstractMultiset implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private transient java.util.Map backingMap;
    private transient long size;
    private static final long serialVersionUID = -2250766705698539974;

    // ========== МЕТОДЫ ==========

    protected AbstractMapBasedMultiset(java.util.Map arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.common.collect.AbstractMultiset.<init>, com.google.common.base.Preconditions.checkNotNull, com.google.common.collect.AbstractMultiset.size
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap, com.google.common.collect.AbstractMapBasedMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void setBackingMap(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.AbstractMultiset.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    java.util.Iterator entryIterator() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, com.google.common.collect.AbstractMapBasedMultiset$1.<init>
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forEachEntry(java.util.function.ObjIntConsumer arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.base.Preconditions.checkNotNull, java.util.Map.forEach
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, com.google.common.collect.Count.set
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap, com.google.common.collect.AbstractMapBasedMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    int distinctElements() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.size
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.primitives.Ints.saturatedCast
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset$MapBasedMultisetIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int count(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.Maps.safeGet, com.google.common.collect.Count.get
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int add(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 72
        // Строковые константы: "occurrences cannot be negative...", "too many occurrences: %s"
        // Числовые константы: 2147483647
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.count, com.google.common.base.Preconditions.checkArgument, java.util.Map.get, com.google.common.collect.Count.<init>, java.util.Map.put и другие...
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap, com.google.common.collect.AbstractMapBasedMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 59
        // Строковые константы: "occurrences cannot be negative..."
        // Вызовы методов: com.google.common.collect.AbstractMapBasedMultiset.count, com.google.common.base.Preconditions.checkArgument, java.util.Map.get, com.google.common.collect.Count.get, java.util.Map.remove и другие...
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap, com.google.common.collect.AbstractMapBasedMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int setCount(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 51
        // Строковые константы: "count"
        // Вызовы методов: com.google.common.collect.CollectPreconditions.checkNonnegative, java.util.Map.remove, com.google.common.collect.AbstractMapBasedMultiset.getAndSet, java.util.Map.get, com.google.common.collect.Count.<init> и другие...
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap, com.google.common.collect.AbstractMapBasedMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int getAndSet(com.google.common.collect.Count arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: com.google.common.collect.Count.getAndSet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readObjectNoData() throws java.io.ObjectStreamException {
        // Байткод инструкций: 5
        // Строковые константы: "Stream data required"
        // Вызовы методов: java.io.InvalidObjectException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$forEachEntry$0(java.util.function.ObjIntConsumer arg0, java.lang.Object arg1, com.google.common.collect.Count arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.Count.get, java.util.function.ObjIntConsumer.accept
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.util.Map access$000(com.google.common.collect.AbstractMapBasedMultiset arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long access$100(com.google.common.collect.AbstractMapBasedMultiset arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$102(com.google.common.collect.AbstractMapBasedMultiset arg0, long arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    static long access$110(com.google.common.collect.AbstractMapBasedMultiset arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.google.common.collect.AbstractMapBasedMultiset.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
