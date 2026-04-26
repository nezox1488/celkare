package it.unimi.dsi.fastutil.bytes;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/bytes/Byte2BooleanArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Byte2BooleanArrayMap extends it.unimi.dsi.fastutil.bytes.AbstractByte2BooleanMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient byte[] key;
    private transient boolean[] value;
    private int size;

    // ========== МЕТОДЫ ==========

    public Byte2BooleanArrayMap(byte[] arg0, boolean[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Keys and values have different...", ", ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2BooleanMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2BooleanArrayMap() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2BooleanMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.ByteArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key, it.unimi.dsi.fastutil.booleans.BooleanArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2BooleanArrayMap(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2BooleanMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2BooleanArrayMap(it.unimi.dsi.fastutil.bytes.Byte2BooleanMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanMap.size, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2BooleanArrayMap(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.<init>, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Byte2BooleanArrayMap(byte[] arg0, boolean[] arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Keys and values have different...", ", ", ")" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.AbstractByte2BooleanMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.bytes.Byte2BooleanMap$FastEntrySet byte2BooleanEntrySet() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap$EntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int findKey(byte arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean get(byte arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(byte arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(boolean arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean put(byte arg0, boolean arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.findKey и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean remove(byte arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.findKey, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.defRetValue, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public it.unimi.dsi.fastutil.bytes.ByteSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.booleans.BooleanCollection values() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap clone() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [B.clone, [Z.clone
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeByte, java.io.ObjectOutputStream.writeBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readByte, java.io.ObjectInputStream.readBoolean
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key, it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet byte2BooleanEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.byte2BooleanEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static byte[] access$100(it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static boolean[] access$200(it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap arg0, byte arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.bytes.Byte2BooleanArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
