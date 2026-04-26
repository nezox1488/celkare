package com.google.common.collect;

// Декомпилировано с демаппингом из: com/google/common/collect/ForwardingMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ForwardingMap extends com.google.common.collect.ForwardingObject implements java.util.Map {

    // ========== МЕТОДЫ ==========

    protected ForwardingMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingObject.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected abstract java.util.Map delegate();

    public int size() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.isEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.containsValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate, java.util.Map.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected void standardPutAll(java.util.Map arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.putAllImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object standardRemove(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: com.google.common.collect.ForwardingMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void standardClear() {
        // Байткод инструкций: 5
        // Вызовы методов: com.google.common.collect.ForwardingMap.entrySet, java.util.Set.iterator, com.google.common.collect.Iterators.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected boolean standardContainsKey(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.containsKeyImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardContainsValue(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.containsValueImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardIsEmpty() {
        // Байткод инструкций: 11
        // Вызовы методов: com.google.common.collect.ForwardingMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected boolean standardEquals(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.Maps.equalsImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    protected int standardHashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.common.collect.ForwardingMap.entrySet, com.google.common.collect.Sets.hashCodeImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.String standardToString() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.Maps.toStringImpl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object delegate() {
        // Байткод инструкций: 3
        // Вызовы методов: com.google.common.collect.ForwardingMap.delegate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
