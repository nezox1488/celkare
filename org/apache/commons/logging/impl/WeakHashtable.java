package org.apache.commons.logging.impl;

// Декомпилировано с демаппингом из: org/apache/commons/logging/impl/WeakHashtable.class
// Версия Java: 196653
// Обфусцированные имена заменены на читаемые

public final class WeakHashtable extends java.util.Hashtable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -1546036869799732453;
    private static final int MAX_CHANGES_BEFORE_PURGE = 100;
    private static final int PARTIAL_PURGE_COUNT = 10;
    private final java.lang.ref.ReferenceQueue queue;
    private int changeCount;

    // ========== МЕТОДЫ ==========

    public WeakHashtable() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.Hashtable.<init>, java.lang.ref.ReferenceQueue.<init>
        // Доступ к полям: org.apache.commons.logging.impl.WeakHashtable.queue, org.apache.commons.logging.impl.WeakHashtable.changeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable$Referenced.<init>, java.util.Hashtable.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Enumeration elements() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable.purge, java.util.Hashtable.elements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable.purge, java.util.Hashtable.entrySet, java.util.HashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable$Referenced.<init>, java.util.Hashtable.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Enumeration keys() {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable.purge, java.util.Hashtable.keys, org.apache.commons.logging.impl.WeakHashtable$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable.purge, java.util.Hashtable.keySet, java.util.HashSet.<init>, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 53
        // Строковые константы: "Null keys are not allowed", "Null values are not allowed"
        // Вызовы методов: java.lang.NullPointerException.<init>, org.apache.commons.logging.impl.WeakHashtable.purge, org.apache.commons.logging.impl.WeakHashtable.purgeOne, org.apache.commons.logging.impl.WeakHashtable$Referenced.<init>, java.util.Hashtable.put и другие...
        // Доступ к полям: org.apache.commons.logging.impl.WeakHashtable.changeCount, org.apache.commons.logging.impl.WeakHashtable.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Collection values() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable.purge, java.util.Hashtable.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable.purge, org.apache.commons.logging.impl.WeakHashtable.purgeOne, org.apache.commons.logging.impl.WeakHashtable$Referenced.<init>, java.util.Hashtable.remove
        // Доступ к полям: org.apache.commons.logging.impl.WeakHashtable.changeCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable.purge, java.util.Hashtable.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable.purge, java.util.Hashtable.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable.purge, java.util.Hashtable.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void rehash() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.commons.logging.impl.WeakHashtable.purge, java.util.Hashtable.rehash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void purge() {
        // Байткод инструкций: 55
        // Вызовы методов: java.util.ArrayList.<init>, java.lang.ref.ReferenceQueue.poll, org.apache.commons.logging.impl.WeakHashtable$WeakKey.access$400, java.util.List.add, java.util.List.size и другие...
        // Доступ к полям: org.apache.commons.logging.impl.WeakHashtable.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void purgeOne() {
        // Байткод инструкций: 32
        // Вызовы методов: java.lang.ref.ReferenceQueue.poll, org.apache.commons.logging.impl.WeakHashtable$WeakKey.access$400, java.util.Hashtable.remove
        // Доступ к полям: org.apache.commons.logging.impl.WeakHashtable.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
