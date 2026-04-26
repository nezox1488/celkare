package it.unimi.dsi.fastutil.doubles;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/doubles/Double2LongArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Double2LongArrayMap extends it.unimi.dsi.fastutil.doubles.AbstractDouble2LongMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient double[] key;
    private transient long[] value;
    private int size;

    // ========== МЕТОДЫ ==========

    public Double2LongArrayMap(double[] arg0, long[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Keys and values have different...", ", ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2LongMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongArrayMap() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2LongMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.DoubleArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key, it.unimi.dsi.fastutil.longs.LongArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongArrayMap(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2LongMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongArrayMap(it.unimi.dsi.fastutil.doubles.Double2LongMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongMap.size, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongArrayMap(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.<init>, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Double2LongArrayMap(double[] arg0, long[] arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Keys and values have different...", ", ", ")" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.AbstractDouble2LongMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongMap$FastEntrySet double2LongEntrySet() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap$EntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int findKey(double arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long get(double arg0) {
        // Байткод инструкций: 27
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(double arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(long arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long put(double arg0, long arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.findKey и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public long remove(double arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.findKey, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.defRetValue, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.longs.LongCollection values() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.Double2LongArrayMap clone() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [D.clone, [J.clone
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeDouble, java.io.ObjectOutputStream.writeLong
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readDouble, java.io.ObjectInputStream.readLong
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key, it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet double2LongEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.double2LongEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(it.unimi.dsi.fastutil.doubles.Double2LongArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static double[] access$100(it.unimi.dsi.fastutil.doubles.Double2LongArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static long[] access$200(it.unimi.dsi.fastutil.doubles.Double2LongArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(it.unimi.dsi.fastutil.doubles.Double2LongArrayMap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(it.unimi.dsi.fastutil.doubles.Double2LongArrayMap arg0, double arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.doubles.Double2LongArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
