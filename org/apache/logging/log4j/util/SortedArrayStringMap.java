package org.apache.logging.log4j.util;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/util/SortedArrayStringMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class SortedArrayStringMap implements org.apache.logging.log4j.util.IndexedStringMap {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_INITIAL_CAPACITY = 4;
    private static final long serialVersionUID = -5748905872274478116;
    private static final int HASHVAL = 31;
    private static final org.apache.logging.log4j.util.TriConsumer PUT_ALL;
    private static final java.lang.String[] EMPTY;
    private static final java.lang.String FROZEN = "Frozen collection cannot be modified";
    private transient java.lang.String[] keys;
    private transient java.lang.Object[] values;
    private transient int size;
    private int threshold;
    private boolean immutable;
    private transient boolean iterating;

    // ========== МЕТОДЫ ==========

    public SortedArrayStringMap() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SortedArrayStringMap(int arg0) {
        // Байткод инструкций: 29
        // Строковые константы: "Initial capacity must be at le..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.EMPTY, org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values, org.apache.logging.log4j.util.SortedArrayStringMap.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SortedArrayStringMap(org.apache.logging.log4j.util.ReadOnlyStringMap arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.util.SortedArrayStringMap.initFrom0, org.apache.logging.log4j.util.ReadOnlyStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.ceilingNextPowerOfTwo, org.apache.logging.log4j.util.SortedArrayStringMap.resize
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.EMPTY, org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values, org.apache.logging.log4j.util.SortedArrayStringMap.PUT_ALL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public SortedArrayStringMap(java.util.Map arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.Object.<init>, java.util.Map.size, org.apache.logging.log4j.util.SortedArrayStringMap.ceilingNextPowerOfTwo, org.apache.logging.log4j.util.SortedArrayStringMap.resize, java.util.Map.entrySet
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.EMPTY, org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void assertNotFrozen() {
        // Байткод инструкций: 10
        // Строковые константы: "Frozen collection cannot be mo..."
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.immutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void assertNoConcurrentModification() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.ConcurrentModificationException.<init>
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.iterating
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clear() {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.assertNotFrozen, org.apache.logging.log4j.util.SortedArrayStringMap.assertNoConcurrentModification, java.util.Arrays.fill
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.EMPTY, org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.indexOfKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Map toMap() {
        // Байткод инструкций: 36
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.size, java.util.HashMap.<init>, org.apache.logging.log4j.util.SortedArrayStringMap.getValueAt, org.apache.logging.log4j.util.SortedArrayStringMap.getKeyAt, java.lang.String.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void freeze() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.immutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isFrozen() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.immutable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getValue(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.indexOfKey
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int indexOfKey(java.lang.String arg0) {
        // Байткод инструкций: 35
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.nullKeyIndex, java.util.Arrays.binarySearch
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.EMPTY, org.apache.logging.log4j.util.SortedArrayStringMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private int nullKeyIndex() {
        // Байткод инструкций: 14
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void putValue(java.lang.String arg0, java.lang.Object arg1) {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.assertNotFrozen, org.apache.logging.log4j.util.SortedArrayStringMap.assertNoConcurrentModification, org.apache.logging.log4j.util.SortedArrayStringMap.inflateTable, org.apache.logging.log4j.util.SortedArrayStringMap.indexOfKey, org.apache.logging.log4j.util.SortedArrayStringMap.insertAt
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.EMPTY, org.apache.logging.log4j.util.SortedArrayStringMap.threshold, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void insertAt(int arg0, java.lang.String arg1, java.lang.Object arg2) {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.ensureCapacity, java.lang.System.arraycopy
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(org.apache.logging.log4j.util.ReadOnlyStringMap arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: org.apache.logging.log4j.util.ReadOnlyStringMap.isEmpty, org.apache.logging.log4j.util.SortedArrayStringMap.assertNotFrozen, org.apache.logging.log4j.util.SortedArrayStringMap.assertNoConcurrentModification, org.apache.logging.log4j.util.SortedArrayStringMap.initFrom0, org.apache.logging.log4j.util.SortedArrayStringMap.merge
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.PUT_ALL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initFrom0(org.apache.logging.log4j.util.SortedArrayStringMap arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.threshold, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void merge(org.apache.logging.log4j.util.SortedArrayStringMap arg0) {
        // Байткод инструкций: 189
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.ceilingNextPowerOfTwo, org.apache.logging.log4j.util.SortedArrayStringMap.size, java.lang.System.arraycopy, org.apache.logging.log4j.util.SortedArrayStringMap.indexOfKey, org.apache.logging.log4j.util.SortedArrayStringMap.insertAt и другие...
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values, org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void ensureCapacity() {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.resize
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resize(int arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.System.arraycopy
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values, org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void inflateTable(int arg0) {
        // Байткод инструкций: 12
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.threshold, org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void remove(java.lang.String arg0) {
        // Байткод инструкций: 70
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.indexOfKey, org.apache.logging.log4j.util.SortedArrayStringMap.assertNotFrozen, org.apache.logging.log4j.util.SortedArrayStringMap.assertNoConcurrentModification, java.lang.System.arraycopy и другие...
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.EMPTY, org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getKeyAt(int arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getValueAt(int arg0) {
        // Байткод инструкций: 15
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void forEach(org.apache.logging.log4j.util.BiConsumer arg0) {
        // Байткод инструкций: 38
        // Вызовы методов: org.apache.logging.log4j.util.BiConsumer.accept
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.iterating, org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forEach(org.apache.logging.log4j.util.TriConsumer arg0, java.lang.Object arg1) {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.logging.log4j.util.TriConsumer.accept
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.iterating, org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.size, java.util.Objects.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 31
        // Вызовы методов: org.apache.logging.log4j.util.SortedArrayStringMap.hashCode
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private static int hashCode(java.lang.Object[] arg0, int arg1) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Object.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 59
        // Строковые константы: ", ", "(this map)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 69
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, org.apache.logging.log4j.util.SortedArrayStringMap.ceilingNextPowerOfTwo, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeObject, java.rmi.MarshalledObject.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.EMPTY, org.apache.logging.log4j.util.SortedArrayStringMap.threshold, org.apache.logging.log4j.util.SortedArrayStringMap.size, org.apache.logging.log4j.util.SortedArrayStringMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int ceilingNextPowerOfTwo(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.Integer.numberOfLeadingZeros
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 110
        // Строковые константы: "Illegal capacity: ", "Illegal mappings count: "
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.EMPTY, org.apache.logging.log4j.util.SortedArrayStringMap.keys, org.apache.logging.log4j.util.SortedArrayStringMap.values, org.apache.logging.log4j.util.SortedArrayStringMap.threshold, org.apache.logging.log4j.util.SortedArrayStringMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void handleSerializationException(java.lang.Throwable arg0, int arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Строковые константы: "Ignoring {} for key[{}] ('{}')"
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.getLogger, java.lang.String.valueOf, java.lang.Integer.valueOf, org.apache.logging.log4j.status.StatusLogger.warn
        // Доступ к полям: org.apache.logging.log4j.util.SortedArrayStringMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
