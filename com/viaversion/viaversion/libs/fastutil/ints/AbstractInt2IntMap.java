package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/AbstractInt2IntMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class AbstractInt2IntMap extends com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntFunction implements com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap, java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -4940583368468432370;

    // ========== МЕТОДЫ ==========

    protected AbstractInt2IntMap() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntFunction.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.int2IntEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.hasNext, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap$Entry.getIntKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.int2IntEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.hasNext, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap$Entry.getIntValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final int mergeInt(int arg0, int arg1, com.viaversion.viaversion.libs.fastutil.ints.IntBinaryOperator arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.mergeInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntMaps.fastIterator, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.hasNext, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap$Entry.getIntKey, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap$Entry.getIntValue и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 23
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMaps.fastIterator, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next, java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 29
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.size, com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.int2IntEntrySet, java.util.Map.entrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.containsAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 60
        // Строковые константы: "{", ", ", "=>" и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMaps.fastIterator, com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.size, java.lang.StringBuilder.append, com.viaversion.viaversion.libs.fastutil.objects.ObjectIterator.next и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
