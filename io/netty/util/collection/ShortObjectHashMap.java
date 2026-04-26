package io.netty.util.collection;

// Декомпилировано с демаппингом из: io/netty/util/collection/ShortObjectHashMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ShortObjectHashMap implements io.netty.util.collection.ShortObjectMap {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_CAPACITY = 8;
    public static final float DEFAULT_LOAD_FACTOR = 0.5;
    private static final java.lang.Object NULL_VALUE;
    private int maxSize;
    private final float loadFactor;
    private short[] keys;
    private java.lang.Object[] values;
    private int size;
    private int mask;
    private final java.util.Set keySet;
    private final java.util.Set entrySet;
    private final java.lang.Iterable entries;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public ShortObjectHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.5
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortObjectHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.5
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public ShortObjectHashMap(int arg0, float arg1) {
        // Байткод инструкций: 65
        // Строковые константы: "loadFactor must be > 0 and <= ..."
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.collection.ShortObjectHashMap$KeySet.<init>, io.netty.util.collection.ShortObjectHashMap$EntrySet.<init>, io.netty.util.collection.ShortObjectHashMap$1.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.keySet, io.netty.util.collection.ShortObjectHashMap.entrySet, io.netty.util.collection.ShortObjectHashMap.entries, io.netty.util.collection.ShortObjectHashMap.loadFactor, io.netty.util.collection.ShortObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object toExternal(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "null is not a legitimate inter..."
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.$assertionsDisabled, io.netty.util.collection.ShortObjectHashMap.NULL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object toInternal(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.NULL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(short arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.indexOf, io.netty.util.collection.ShortObjectHashMap.toExternal
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(short arg0, java.lang.Object arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "Unable to insert"
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.hashIndex, io.netty.util.collection.ShortObjectHashMap.toInternal, io.netty.util.collection.ShortObjectHashMap.growSize, io.netty.util.collection.ShortObjectHashMap.toExternal, io.netty.util.collection.ShortObjectHashMap.probeNext и другие...
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.values, io.netty.util.collection.ShortObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.put, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.values, io.netty.util.collection.ShortObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(short arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.indexOf, io.netty.util.collection.ShortObjectHashMap.removeAt, io.netty.util.collection.ShortObjectHashMap.toExternal
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.keys, io.netty.util.collection.ShortObjectHashMap.values, io.netty.util.collection.ShortObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(short arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.toInternal, java.lang.Object.equals
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Iterable entries() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.hashCode
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.size, io.netty.util.collection.ShortObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: io.netty.util.collection.ShortObjectMap.size, io.netty.util.collection.ShortObjectMap.get, java.lang.Object.equals и другие...
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.size, io.netty.util.collection.ShortObjectHashMap.values, io.netty.util.collection.ShortObjectHashMap.keys, io.netty.util.collection.ShortObjectHashMap.NULL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.objectToKey, io.netty.util.collection.ShortObjectHashMap.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.objectToKey, io.netty.util.collection.ShortObjectHashMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Short arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.objectToKey, io.netty.util.collection.ShortObjectHashMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.objectToKey, io.netty.util.collection.ShortObjectHashMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private short objectToKey(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Short.shortValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int indexOf(short arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.hashIndex, io.netty.util.collection.ShortObjectHashMap.probeNext
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.values, io.netty.util.collection.ShortObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int hashIndex(short arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.hashCode
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashCode(short arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int probeNext(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void growSize() {
        // Байткод инструкций: 39
        // Строковые константы: "Max capacity reached at size="
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>, io.netty.util.collection.ShortObjectHashMap.rehash
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.size, io.netty.util.collection.ShortObjectHashMap.maxSize, io.netty.util.collection.ShortObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeAt(int arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.probeNext, io.netty.util.collection.ShortObjectHashMap.hashIndex и другие...
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.size, io.netty.util.collection.ShortObjectHashMap.keys, io.netty.util.collection.ShortObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int calcMaxSize(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.loadFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void rehash(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.calcMaxSize, io.netty.util.collection.ShortObjectHashMap.hashIndex, io.netty.util.collection.ShortObjectHashMap.probeNext и другие...
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.keys, io.netty.util.collection.ShortObjectHashMap.values, io.netty.util.collection.ShortObjectHashMap.maxSize, io.netty.util.collection.ShortObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 74
        // Строковые константы: "{}", ", ", "(this Map)"
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.collection.ShortObjectHashMap.keyToString, io.netty.util.collection.ShortObjectHashMap.toExternal и другие...
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.size, io.netty.util.collection.ShortObjectHashMap.values, io.netty.util.collection.ShortObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String keyToString(short arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Short.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(io.netty.util.collection.ShortObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.Set access$500(io.netty.util.collection.ShortObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] access$600(io.netty.util.collection.ShortObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$700(io.netty.util.collection.ShortObjectHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.removeAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static short[] access$800(io.netty.util.collection.ShortObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.ShortObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$900(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.toExternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$1000(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.collection.ShortObjectHashMap.toInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
