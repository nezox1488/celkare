package com.viaversion.viaversion.libs.fastutil.ints;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/ints/Int2IntArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2IntArrayMap extends com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient int[] key;
    private transient int[] value;
    private int size;
    private transient com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap$FastEntrySet entries;
    private transient com.viaversion.viaversion.libs.fastutil.ints.IntSet keys;
    private transient com.viaversion.viaversion.libs.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Int2IntArrayMap(int[] arg0, int[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Keys and values have different...", ", ", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntArrayMap() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntArrayMap(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntArrayMap(com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.<init>, com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap.int2IntEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntArrayMap(java.util.Map arg0) {
        // Байткод инструкций: 41
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2IntArrayMap(int[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Keys and values have different...", ", ", ")" и еще 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.AbstractInt2IntMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap$FastEntrySet int2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap$EntrySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int findKey(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int get(int arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int put(int arg0, int arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.findKey и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int remove(int arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.findKey, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.defRetValue, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap$KeySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap$ValuesCollection.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap clone() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.entries, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.keys, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet int2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.int2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int[] access$100(com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] access$200(com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.ints.Int2IntArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
