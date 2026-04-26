package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/Int2ObjectArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2ObjectArrayMap extends com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2ObjectMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient int[] key;
    private transient java.lang.Object[] value;
    private int size;
    private transient com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap$FastEntrySet entries;
    private transient com.viaversion.viaversion.libs.fastutil.ints.IntSet keys;
    private transient com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection values;

    // ========== МЕТОДЫ ==========

    public Int2ObjectArrayMap(int[] arg0, java.lang.Object[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Keys and values have different...", ", ", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2ObjectMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectArrayMap() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2ObjectMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectArrayMap(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2ObjectMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectArrayMap(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap.int2ObjectEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectArrayMap(java.util.Map arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2ObjectArrayMap(int[] arg0, java.lang.Object[] arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Keys and values have different...", ", ", ")" и еще 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2ObjectMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectMap$FastEntrySet int2ObjectEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap$EntrySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int findKey(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Object get(int arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(java.lang.Object arg0) {
        // Байткод инструкций: 19
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object put(int arg0, java.lang.Object arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.findKey и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object remove(int arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.findKey, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.defRetValue, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap$KeySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectCollection values() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap$ValuesCollection.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap clone() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone, [Ljava.lang.Object;.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.entries, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.keys, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeObject
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readObject
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet int2ObjectEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.int2ObjectEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int[] access$100(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.Object[] access$200(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2ObjectArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
