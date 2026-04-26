package com.google.gson.internal;

// Декомпилировано с демаппингом из: com/google/gson/internal/LinkedTreeMap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public final class LinkedTreeMap extends java.util.AbstractMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final java.util.Comparator NATURAL_ORDER;
    java.util.Comparator comparator;
    com.google.gson.internal.LinkedTreeMap$Node root;
    int size;
    int modCount;
    final com.google.gson.internal.LinkedTreeMap$Node header;
    private com.google.gson.internal.LinkedTreeMap$EntrySet entrySet;
    private com.google.gson.internal.LinkedTreeMap$KeySet keySet;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public LinkedTreeMap() {
        // Байткод инструкций: 4
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap.<init>
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap.NATURAL_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LinkedTreeMap(java.util.Comparator arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.AbstractMap.<init>, com.google.gson.internal.LinkedTreeMap$Node.<init>
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap.size, com.google.gson.internal.LinkedTreeMap.modCount, com.google.gson.internal.LinkedTreeMap.header, com.google.gson.internal.LinkedTreeMap.NATURAL_ORDER, com.google.gson.internal.LinkedTreeMap.comparator
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap.findByObject
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap.findByObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 21
        // Строковые константы: "key == null"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.google.gson.internal.LinkedTreeMap.find
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap.root, com.google.gson.internal.LinkedTreeMap.size, com.google.gson.internal.LinkedTreeMap.modCount, com.google.gson.internal.LinkedTreeMap.header, com.google.gson.internal.LinkedTreeMap$Node.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap.removeInternalByKey
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.gson.internal.LinkedTreeMap$Node find(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 143
        // Строковые константы: " is not Comparable"
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare, java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName и другие...
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap.comparator, com.google.gson.internal.LinkedTreeMap.root, com.google.gson.internal.LinkedTreeMap.NATURAL_ORDER, com.google.gson.internal.LinkedTreeMap$Node.key, com.google.gson.internal.LinkedTreeMap$Node.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.gson.internal.LinkedTreeMap$Node findByObject(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap.find
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.google.gson.internal.LinkedTreeMap$Node findByEntry(java.util.Map$Entry arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Map$Entry.getKey, com.google.gson.internal.LinkedTreeMap.findByObject, java.util.Map$Entry.getValue, com.google.gson.internal.LinkedTreeMap.equal
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.value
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

    void removeInternal(com.google.gson.internal.LinkedTreeMap$Node arg0, boolean arg1) {
        // Байткод инструкций: 140
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap$Node.last, com.google.gson.internal.LinkedTreeMap$Node.first, com.google.gson.internal.LinkedTreeMap.removeInternal, java.lang.Math.max, com.google.gson.internal.LinkedTreeMap.replaceInParent и другие...
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.prev, com.google.gson.internal.LinkedTreeMap$Node.next, com.google.gson.internal.LinkedTreeMap$Node.left, com.google.gson.internal.LinkedTreeMap$Node.right, com.google.gson.internal.LinkedTreeMap$Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.google.gson.internal.LinkedTreeMap$Node removeInternalByKey(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap.findByObject, com.google.gson.internal.LinkedTreeMap.removeInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void replaceInParent(com.google.gson.internal.LinkedTreeMap$Node arg0, com.google.gson.internal.LinkedTreeMap$Node arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.parent, com.google.gson.internal.LinkedTreeMap$Node.left, com.google.gson.internal.LinkedTreeMap.$assertionsDisabled, com.google.gson.internal.LinkedTreeMap$Node.right, com.google.gson.internal.LinkedTreeMap.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rebalance(com.google.gson.internal.LinkedTreeMap$Node arg0, boolean arg1) {
        // Байткод инструкций: 208
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap.rotateLeft, java.lang.AssertionError.<init>, com.google.gson.internal.LinkedTreeMap.rotateRight, java.lang.Math.max и другие...
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.left, com.google.gson.internal.LinkedTreeMap$Node.right, com.google.gson.internal.LinkedTreeMap$Node.height, com.google.gson.internal.LinkedTreeMap.$assertionsDisabled, com.google.gson.internal.LinkedTreeMap$Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotateLeft(com.google.gson.internal.LinkedTreeMap$Node arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap.replaceInParent, java.lang.Math.max и другие...
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.left, com.google.gson.internal.LinkedTreeMap$Node.right, com.google.gson.internal.LinkedTreeMap$Node.parent, com.google.gson.internal.LinkedTreeMap$Node.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotateRight(com.google.gson.internal.LinkedTreeMap$Node arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap.replaceInParent, java.lang.Math.max и другие...
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap$Node.left, com.google.gson.internal.LinkedTreeMap$Node.right, com.google.gson.internal.LinkedTreeMap$Node.parent, com.google.gson.internal.LinkedTreeMap$Node.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap$EntrySet.<init>
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.google.gson.internal.LinkedTreeMap$KeySet.<init>
        // Доступ к полям: com.google.gson.internal.LinkedTreeMap.keySet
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
