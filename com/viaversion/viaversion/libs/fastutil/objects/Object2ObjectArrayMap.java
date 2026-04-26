package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/Object2ObjectArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2ObjectArrayMap extends com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2ObjectMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient java.lang.Object[] key;
    private transient java.lang.Object[] value;
    private int size;
    private transient com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap$FastEntrySet entries;
    private transient com.viaversion.viaversion.libs.fastutil.objects.ObjectSet keys;
    private transient com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection values;

    // ========== МЕТОДЫ ==========

    public Object2ObjectArrayMap(java.lang.Object[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Keys and values have different...", ", ", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2ObjectMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectArrayMap() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2ObjectMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectArrayMap(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2ObjectMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectArrayMap(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap.object2ObjectEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectArrayMap(java.util.Map arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2ObjectArrayMap(java.lang.Object[] arg0, java.lang.Object[] arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Keys and values have different...", ", ", ")" и еще 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2ObjectMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectMap$FastEntrySet object2ObjectEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap$EntrySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int findKey(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 23
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(java.lang.Object arg0, java.lang.Object arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.findKey и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(java.lang.Object arg0) {
        // Байткод инструкций: 63
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.findKey, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap$KeySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap$ValuesCollection.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap clone() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.entries, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.keys, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet object2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.object2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.Object[] access$100(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] access$200(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2ObjectArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
