package it.unimi.dsi.fastutil.ints;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/ints/Int2LongArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Int2LongArrayMap extends it.unimi.dsi.fastutil.ints.AbstractInt2LongMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient int[] key;
    private transient long[] value;
    private int size;

    // ========== МЕТОДЫ ==========

    public Int2LongArrayMap(int[] arg0, long[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Keys and values have different...", ", ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2LongMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2LongArrayMap() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2LongMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.IntArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key, it.unimi.dsi.fastutil.longs.LongArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2LongArrayMap(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2LongMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2LongArrayMap(it.unimi.dsi.fastutil.ints.Int2LongMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongMap.size, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.<init>, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2LongArrayMap(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.<init>, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Int2LongArrayMap(int[] arg0, long[] arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Keys and values have different...", ", ", ")" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.AbstractInt2LongMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.ints.Int2LongMap$FastEntrySet int2LongEntrySet() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap$EntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int findKey(int arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long get(int arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long put(int arg0, long arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.findKey и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long remove(int arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.findKey, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.defRetValue, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.ints.IntSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.ints.Int2LongArrayMap clone() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [I.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeInt, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readInt, java.io.ObjectInputStream.readLong
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key, it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet int2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.int2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(it.unimi.dsi.fastutil.ints.Int2LongArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int[] access$100(it.unimi.dsi.fastutil.ints.Int2LongArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long[] access$200(it.unimi.dsi.fastutil.ints.Int2LongArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(it.unimi.dsi.fastutil.ints.Int2LongArrayMap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(it.unimi.dsi.fastutil.ints.Int2LongArrayMap arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.ints.Int2LongArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
