package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/LinkedHashTreeMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class LinkedHashTreeMap extends java.util.AbstractMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final java.util.Comparator NATURAL_ORDER;
    java.util.Comparator comparator;
    com.google.gson.internal.LinkedHashTreeMap$Node[] table;
    final com.google.gson.internal.LinkedHashTreeMap$Node header;
    int size;
    int modCount;
    int threshold;
    private com.google.gson.internal.LinkedHashTreeMap$EntrySet entrySet;
    private com.google.gson.internal.LinkedHashTreeMap$KeySet keySet;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public LinkedHashTreeMap() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap.<init>
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap.NATURAL_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LinkedHashTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 40
        // Вызовы методов: java.util.AbstractMap.<init>, com.google.gson.internal.LinkedHashTreeMap$Node.<init>
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap.size, com.google.gson.internal.LinkedHashTreeMap.modCount, com.google.gson.internal.LinkedHashTreeMap.NATURAL_ORDER, com.google.gson.internal.LinkedHashTreeMap.comparator, com.google.gson.internal.LinkedHashTreeMap.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap.findByObject
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap.findByObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "key == null"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.google.gson.internal.LinkedHashTreeMap.find
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 43
        // Вызовы методов: java.util.Arrays.fill
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap.table, com.google.gson.internal.LinkedHashTreeMap.size, com.google.gson.internal.LinkedHashTreeMap.modCount, com.google.gson.internal.LinkedHashTreeMap.header, com.google.gson.internal.LinkedHashTreeMap$Node.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap.removeInternalByKey
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.gson.internal.LinkedHashTreeMap$Node find(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 168
        // Строковые константы: " is not Comparable"
        // Вызовы методов: java.lang.Object.hashCode, com.google.gson.internal.LinkedHashTreeMap.secondaryHash, java.lang.Comparable.compareTo, java.util.Comparator.compare, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap.comparator, com.google.gson.internal.LinkedHashTreeMap.table, com.google.gson.internal.LinkedHashTreeMap.NATURAL_ORDER, com.google.gson.internal.LinkedHashTreeMap$Node.key, com.google.gson.internal.LinkedHashTreeMap$Node.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.gson.internal.LinkedHashTreeMap$Node findByObject(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap.find
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.gson.internal.LinkedHashTreeMap$Node findByEntry(java.util.Map$Entry arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Map$Entry.getKey, com.google.gson.internal.LinkedHashTreeMap.findByObject, java.util.Map$Entry.getValue, com.google.gson.internal.LinkedHashTreeMap.equal
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean equal(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int secondaryHash(int arg0) {
        // Байткод инструкций: 20
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    void removeInternal(com.google.gson.internal.LinkedHashTreeMap$Node arg0, boolean arg1) {
        // Байткод инструкций: 146
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap$Node.last, com.google.gson.internal.LinkedHashTreeMap$Node.first, com.google.gson.internal.LinkedHashTreeMap.removeInternal, java.lang.Math.max, com.google.gson.internal.LinkedHashTreeMap.replaceInParent и другие...
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.prev, com.google.gson.internal.LinkedHashTreeMap$Node.next, com.google.gson.internal.LinkedHashTreeMap$Node.left, com.google.gson.internal.LinkedHashTreeMap$Node.right, com.google.gson.internal.LinkedHashTreeMap$Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.gson.internal.LinkedHashTreeMap$Node removeInternalByKey(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap.findByObject, com.google.gson.internal.LinkedHashTreeMap.removeInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void replaceInParent(com.google.gson.internal.LinkedHashTreeMap$Node arg0, com.google.gson.internal.LinkedHashTreeMap$Node arg1) {
        // Байткод инструкций: 55
        // Вызовы методов: java.lang.AssertionError.<init> и другие...
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.parent, com.google.gson.internal.LinkedHashTreeMap$Node.left, com.google.gson.internal.LinkedHashTreeMap.$assertionsDisabled, com.google.gson.internal.LinkedHashTreeMap$Node.right, com.google.gson.internal.LinkedHashTreeMap$Node.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rebalance(com.google.gson.internal.LinkedHashTreeMap$Node arg0, boolean arg1) {
        // Байткод инструкций: 208
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap.rotateLeft, java.lang.AssertionError.<init>, com.google.gson.internal.LinkedHashTreeMap.rotateRight, java.lang.Math.max и другие...
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.left, com.google.gson.internal.LinkedHashTreeMap$Node.right, com.google.gson.internal.LinkedHashTreeMap$Node.height, com.google.gson.internal.LinkedHashTreeMap.$assertionsDisabled, com.google.gson.internal.LinkedHashTreeMap$Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotateLeft(com.google.gson.internal.LinkedHashTreeMap$Node arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap.replaceInParent, java.lang.Math.max и другие...
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.left, com.google.gson.internal.LinkedHashTreeMap$Node.right, com.google.gson.internal.LinkedHashTreeMap$Node.parent, com.google.gson.internal.LinkedHashTreeMap$Node.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotateRight(com.google.gson.internal.LinkedHashTreeMap$Node arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap.replaceInParent, java.lang.Math.max и другие...
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.left, com.google.gson.internal.LinkedHashTreeMap$Node.right, com.google.gson.internal.LinkedHashTreeMap$Node.parent, com.google.gson.internal.LinkedHashTreeMap$Node.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap$EntrySet.<init>
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap$KeySet.<init>
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void doubleCapacity() {
        // Байткод инструкций: 19
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap.doubleCapacity
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap.table, com.google.gson.internal.LinkedHashTreeMap.threshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static com.google.gson.internal.LinkedHashTreeMap$Node[] doubleCapacity(com.google.gson.internal.LinkedHashTreeMap$Node[] arg0) {
        // Байткод инструкций: 118
        // Вызовы методов: com.google.gson.internal.LinkedHashTreeMap$AvlIterator.<init>, com.google.gson.internal.LinkedHashTreeMap$AvlBuilder.<init>, com.google.gson.internal.LinkedHashTreeMap$AvlIterator.reset, com.google.gson.internal.LinkedHashTreeMap$AvlIterator.next, com.google.gson.internal.LinkedHashTreeMap$AvlBuilder.reset и другие...
        // Доступ к полям: com.google.gson.internal.LinkedHashTreeMap$Node.hash
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.LinkedHashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
