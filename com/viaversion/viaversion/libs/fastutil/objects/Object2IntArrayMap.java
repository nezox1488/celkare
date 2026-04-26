package com.viaversion.viaversion.libs.fastutil.objects;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/libs/fastutil/objects/Object2IntArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Object2IntArrayMap extends com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient java.lang.Object[] key;
    private transient int[] value;
    private int size;
    private transient com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap$FastEntrySet entries;
    private transient com.viaversion.viaversion.libs.fastutil.objects.ObjectSet keys;
    private transient com.viaversion.viaversion.libs.fastutil.ints.IntCollection values;

    // ========== МЕТОДЫ ==========

    public Object2IntArrayMap(java.lang.Object[] arg0, int[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Keys and values have different...", ", ", ")"
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntArrayMap() {
        // Байткод инструкций: 9
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.ObjectArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.ints.IntArrays.EMPTY_ARRAY, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntArrayMap(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntMap.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntArrayMap(com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.<init>, com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap.object2IntEntrySet, com.viaversion.viaversion.libs.fastutil.objects.ObjectSet.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntArrayMap(java.util.Map arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.Map.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.<init>, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Object2IntArrayMap(java.lang.Object[] arg0, int[] arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Keys and values have different...", ", ", ")" и еще 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.AbstractObject2IntMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntMap$FastEntrySet object2IntEntrySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap$EntrySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int findKey(java.lang.Object arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getInt(java.lang.Object arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.Objects.equals
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 18
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(int arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int put(java.lang.Object arg0, int arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.findKey и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int removeInt(java.lang.Object arg0) {
        // Байткод инструкций: 57
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.findKey, java.lang.System.arraycopy и другие...
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.defRetValue, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet keySet() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap$KeySet.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.keys
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.ints.IntCollection values() {
        // Байткод инструкций: 14
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap$ValuesCollection.<init>
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap clone() {
        // Байткод инструкций: 37
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [Ljava.lang.Object;.clone, [I.clone
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.entries, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.keys, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 27
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeObject, java.io.ObjectOutputStream.writeInt
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readObject, java.io.ObjectInputStream.readInt
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key, com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.viaversion.viaversion.libs.fastutil.objects.ObjectSet object2IntEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.object2IntEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.Object[] access$100(com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int[] access$200(com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap arg0, java.lang.Object arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.libs.fastutil.objects.Object2IntArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
