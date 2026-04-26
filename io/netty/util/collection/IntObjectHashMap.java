package io.netty.util.collection;

// Декомпилировано с демаппингом из: io/netty/util/collection/IntObjectHashMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class IntObjectHashMap implements io.netty.util.collection.IntObjectMap {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_CAPACITY = 8;
    public static final float DEFAULT_LOAD_FACTOR = 0.5;
    private static final java.lang.Object NULL_VALUE;
    private int maxSize;
    private final float loadFactor;
    private int[] keys;
    private java.lang.Object[] values;
    private int size;
    private int mask;
    private final java.util.Set keySet;
    private final java.util.Set entrySet;
    private final java.lang.Iterable entries;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public IntObjectHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.5
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntObjectHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.5
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntObjectHashMap(int arg0, float arg1) {
        // Байткод инструкций: 65
        // Строковые константы: "loadFactor must be > 0 and <= ..."
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.collection.IntObjectHashMap$KeySet.<init>, io.netty.util.collection.IntObjectHashMap$EntrySet.<init>, io.netty.util.collection.IntObjectHashMap$1.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.keySet, io.netty.util.collection.IntObjectHashMap.entrySet, io.netty.util.collection.IntObjectHashMap.entries, io.netty.util.collection.IntObjectHashMap.loadFactor, io.netty.util.collection.IntObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object toExternal(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "null is not a legitimate inter..."
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.$assertionsDisabled, io.netty.util.collection.IntObjectHashMap.NULL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object toInternal(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.NULL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.indexOf, io.netty.util.collection.IntObjectHashMap.toExternal
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "Unable to insert"
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.hashIndex, io.netty.util.collection.IntObjectHashMap.toInternal, io.netty.util.collection.IntObjectHashMap.growSize, io.netty.util.collection.IntObjectHashMap.toExternal, io.netty.util.collection.IntObjectHashMap.probeNext и другие...
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.values, io.netty.util.collection.IntObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.put, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.values, io.netty.util.collection.IntObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.indexOf, io.netty.util.collection.IntObjectHashMap.removeAt, io.netty.util.collection.IntObjectHashMap.toExternal
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.keys, io.netty.util.collection.IntObjectHashMap.values, io.netty.util.collection.IntObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.toInternal, java.lang.Object.equals
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Iterable entries() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.hashCode
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.size, io.netty.util.collection.IntObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: io.netty.util.collection.IntObjectMap.size, io.netty.util.collection.IntObjectMap.get, java.lang.Object.equals и другие...
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.size, io.netty.util.collection.IntObjectHashMap.values, io.netty.util.collection.IntObjectHashMap.keys, io.netty.util.collection.IntObjectHashMap.NULL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.objectToKey, io.netty.util.collection.IntObjectHashMap.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.objectToKey, io.netty.util.collection.IntObjectHashMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Integer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.objectToKey, io.netty.util.collection.IntObjectHashMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.objectToKey, io.netty.util.collection.IntObjectHashMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int objectToKey(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Integer.intValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int indexOf(int arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.hashIndex, io.netty.util.collection.IntObjectHashMap.probeNext
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.values, io.netty.util.collection.IntObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int hashIndex(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.hashCode
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashCode(int arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int probeNext(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void growSize() {
        // Байткод инструкций: 39
        // Строковые константы: "Max capacity reached at size="
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>, io.netty.util.collection.IntObjectHashMap.rehash
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.size, io.netty.util.collection.IntObjectHashMap.maxSize, io.netty.util.collection.IntObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeAt(int arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.probeNext, io.netty.util.collection.IntObjectHashMap.hashIndex и другие...
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.size, io.netty.util.collection.IntObjectHashMap.keys, io.netty.util.collection.IntObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int calcMaxSize(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.loadFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void rehash(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.calcMaxSize, io.netty.util.collection.IntObjectHashMap.hashIndex, io.netty.util.collection.IntObjectHashMap.probeNext и другие...
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.keys, io.netty.util.collection.IntObjectHashMap.values, io.netty.util.collection.IntObjectHashMap.maxSize, io.netty.util.collection.IntObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 74
        // Строковые константы: "{}", ", ", "(this Map)"
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.collection.IntObjectHashMap.keyToString, io.netty.util.collection.IntObjectHashMap.toExternal и другие...
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.size, io.netty.util.collection.IntObjectHashMap.values, io.netty.util.collection.IntObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String keyToString(int arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Integer.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(io.netty.util.collection.IntObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.Set access$500(io.netty.util.collection.IntObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] access$600(io.netty.util.collection.IntObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$700(io.netty.util.collection.IntObjectHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.removeAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static int[] access$800(io.netty.util.collection.IntObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.IntObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$900(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.toExternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$1000(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.collection.IntObjectHashMap.toInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
