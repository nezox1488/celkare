package io.netty.util.collection;

// Декомпилировано с демаппингом из: io/netty/util/collection/CharObjectHashMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class CharObjectHashMap implements io.netty.util.collection.CharObjectMap {

    // ========== ПОЛЯ ==========
    public static final int DEFAULT_CAPACITY = 8;
    public static final float DEFAULT_LOAD_FACTOR = 0.5;
    private static final java.lang.Object NULL_VALUE;
    private int maxSize;
    private final float loadFactor;
    private char[] keys;
    private java.lang.Object[] values;
    private int size;
    private int mask;
    private final java.util.Set keySet;
    private final java.util.Set entrySet;
    private final java.lang.Iterable entries;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public CharObjectHashMap() {
        // Байткод инструкций: 5
        // Числовые константы: 0.5
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharObjectHashMap(int arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 0.5
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public CharObjectHashMap(int arg0, float arg1) {
        // Байткод инструкций: 65
        // Строковые константы: "loadFactor must be > 0 and <= ..."
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.collection.CharObjectHashMap$KeySet.<init>, io.netty.util.collection.CharObjectHashMap$EntrySet.<init>, io.netty.util.collection.CharObjectHashMap$1.<init>, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.keySet, io.netty.util.collection.CharObjectHashMap.entrySet, io.netty.util.collection.CharObjectHashMap.entries, io.netty.util.collection.CharObjectHashMap.loadFactor, io.netty.util.collection.CharObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.Object toExternal(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Строковые константы: "null is not a legitimate inter..."
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.$assertionsDisabled, io.netty.util.collection.CharObjectHashMap.NULL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.Object toInternal(java.lang.Object arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.NULL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object get(char arg0) {
        // Байткод инструкций: 17
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.indexOf, io.netty.util.collection.CharObjectHashMap.toExternal
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(char arg0, java.lang.Object arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "Unable to insert"
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.hashIndex, io.netty.util.collection.CharObjectHashMap.toInternal, io.netty.util.collection.CharObjectHashMap.growSize, io.netty.util.collection.CharObjectHashMap.toExternal, io.netty.util.collection.CharObjectHashMap.probeNext и другие...
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.values, io.netty.util.collection.CharObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 58
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.put, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.values, io.netty.util.collection.CharObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(char arg0) {
        // Байткод инструкций: 22
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.indexOf, io.netty.util.collection.CharObjectHashMap.removeAt, io.netty.util.collection.CharObjectHashMap.toExternal
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void clear() {
        // Байткод инструкций: 12
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.keys, io.netty.util.collection.CharObjectHashMap.values, io.netty.util.collection.CharObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.indexOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.toInternal, java.lang.Object.equals
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Iterable entries() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 29
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.hashCode
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.size, io.netty.util.collection.CharObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 67
        // Вызовы методов: io.netty.util.collection.CharObjectMap.size, io.netty.util.collection.CharObjectMap.get, java.lang.Object.equals и другие...
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.size, io.netty.util.collection.CharObjectHashMap.values, io.netty.util.collection.CharObjectHashMap.keys, io.netty.util.collection.CharObjectHashMap.NULL_VALUE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.objectToKey, io.netty.util.collection.CharObjectHashMap.containsKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.objectToKey, io.netty.util.collection.CharObjectHashMap.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Character arg0, java.lang.Object arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.objectToKey, io.netty.util.collection.CharObjectHashMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.objectToKey, io.netty.util.collection.CharObjectHashMap.remove
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private char objectToKey(java.lang.Object arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Character.charValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    private int indexOf(char arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.hashIndex, io.netty.util.collection.CharObjectHashMap.probeNext
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.values, io.netty.util.collection.CharObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int hashIndex(char arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.hashCode
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashCode(char arg0) {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int probeNext(int arg0) {
        // Байткод инструкций: 7
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void growSize() {
        // Байткод инструкций: 39
        // Строковые константы: "Max capacity reached at size="
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>, io.netty.util.collection.CharObjectHashMap.rehash
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.size, io.netty.util.collection.CharObjectHashMap.maxSize, io.netty.util.collection.CharObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean removeAt(int arg0) {
        // Байткод инструкций: 99
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.probeNext, io.netty.util.collection.CharObjectHashMap.hashIndex и другие...
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.size, io.netty.util.collection.CharObjectHashMap.keys, io.netty.util.collection.CharObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int calcMaxSize(int arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Math.min
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.loadFactor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void rehash(int arg0) {
        // Байткод инструкций: 76
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.calcMaxSize, io.netty.util.collection.CharObjectHashMap.hashIndex, io.netty.util.collection.CharObjectHashMap.probeNext и другие...
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.keys, io.netty.util.collection.CharObjectHashMap.values, io.netty.util.collection.CharObjectHashMap.maxSize, io.netty.util.collection.CharObjectHashMap.mask
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 74
        // Строковые константы: "{}", ", ", "(this Map)"
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.isEmpty, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, io.netty.util.collection.CharObjectHashMap.keyToString, io.netty.util.collection.CharObjectHashMap.toExternal и другие...
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.size, io.netty.util.collection.CharObjectHashMap.values, io.netty.util.collection.CharObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String keyToString(char arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Character.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$300(io.netty.util.collection.CharObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.util.Set access$500(io.netty.util.collection.CharObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] access$600(io.netty.util.collection.CharObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean access$700(io.netty.util.collection.CharObjectHashMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.removeAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static char[] access$800(io.netty.util.collection.CharObjectHashMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.util.collection.CharObjectHashMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$900(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.toExternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object access$1000(java.lang.Object arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.util.collection.CharObjectHashMap.toInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
