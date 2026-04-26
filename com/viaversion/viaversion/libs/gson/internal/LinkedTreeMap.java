package com.viaversion.viaversion.libs.gson.internal;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/gson/internal/LinkedTreeMap.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LinkedTreeMap extends java.util.AbstractMap implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private static final java.util.Comparator NATURAL_ORDER;
    private final java.util.Comparator comparator;
    private final boolean allowNullValues;
    com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node root;
    int size;
    int modCount;
    final com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node header;
    private com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$EntrySet entrySet;
    private com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$KeySet keySet;
    static final boolean $assertionsDisabled;

    // ========== МЕТОДЫ ==========

    public LinkedTreeMap() {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.NATURAL_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LinkedTreeMap(boolean arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.NATURAL_ORDER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LinkedTreeMap(java.util.Comparator arg0, boolean arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: java.util.AbstractMap.<init>, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.size, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.modCount, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.NATURAL_ORDER, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.comparator, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.allowNullValues
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.findByObject
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.findByObject
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 32
        // Строковые константы: "key == null", "value == null"
        // Вызовы методов: java.lang.NullPointerException.<init>, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.find
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.allowNullValues, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 22
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.root, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.size, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.modCount, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.header, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.prev
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.removeInternalByKey
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node find(java.lang.Object arg0, boolean arg1) {
        // Байткод инструкций: 147
        // Строковые константы: " is not Comparable"
        // Вызовы методов: java.lang.Comparable.compareTo, java.util.Comparator.compare, java.lang.StringBuilder.<init>, java.lang.Object.getClass, java.lang.Class.getName и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.comparator, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.root, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.NATURAL_ORDER, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.key, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.left
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node findByObject(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.find
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node findByEntry(java.util.Map$Entry arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.Map$Entry.getKey, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.findByObject, java.util.Map$Entry.getValue, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.equal
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.value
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

    void removeInternal(com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node arg0, boolean arg1) {
        // Байткод инструкций: 140
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.last, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.first, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.removeInternal, java.lang.Math.max, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.replaceInParent и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.prev, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.next, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.left, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.right, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node removeInternalByKey(java.lang.Object arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.findByObject, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.removeInternal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void replaceInParent(com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node arg0, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: java.lang.AssertionError.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.parent, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.left, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.$assertionsDisabled, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.right, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.root
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rebalance(com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node arg0, boolean arg1) {
        // Байткод инструкций: 208
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.rotateLeft, java.lang.AssertionError.<init>, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.rotateRight, java.lang.Math.max и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.left, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.right, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.height, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.$assertionsDisabled, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.parent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotateLeft(com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.replaceInParent, java.lang.Math.max и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.left, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.right, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.parent, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void rotateRight(com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node arg0) {
        // Байткод инструкций: 68
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.replaceInParent, java.lang.Math.max и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.left, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.right, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.parent, com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$Node.height
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Set entrySet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$EntrySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.entrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 17
        // Вызовы методов: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap$KeySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.gson.internal.LinkedTreeMap.keySet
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

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 5
        // Строковые константы: "Deserialization is unsupported"
        // Вызовы методов: java.io.InvalidObjectException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
