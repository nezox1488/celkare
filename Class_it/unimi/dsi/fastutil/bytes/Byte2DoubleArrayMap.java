package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2DoubleArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2DoubleArrayMap extends it.unimi.dsi.fastutil.bytes.AbstractByte2DoubleMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient byte[] key;
    private transient double[] value;
    private int size;

    // ========== МЕТОДЫ ==========

    public Byte2DoubleArrayMap(byte[] arg0, double[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Keys and values have different...", ", ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2DoubleMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleArrayMap() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2DoubleMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key, it.unimi.dsi.fastutil.doubles.DoubleArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleArrayMap(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2DoubleMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleArrayMap(it.unimi.dsi.fastutil.bytes.Byte2DoubleMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleMap.size, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleArrayMap(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2DoubleArrayMap(byte[] arg0, double[] arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Keys and values have different...", ", ", ")" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2DoubleMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.Byte2DoubleMap$FastEntrySet byte2DoubleEntrySet() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap$EntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int findKey(byte arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public double get(byte arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(double arg0) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Double.doubleToLongBits
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public double put(byte arg0, double arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.findKey и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double remove(byte arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.findKey, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.doubles.DoubleCollection values() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap clone() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [B.clone, [D.clone
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeByte, java.io.ObjectOutputStream.writeDouble
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readByte, java.io.ObjectInputStream.readDouble
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2DoubleEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.byte2DoubleEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte[] access$100(it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static double[] access$200(it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap arg0, byte arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2DoubleArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
