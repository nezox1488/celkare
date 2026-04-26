package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2ByteArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2ByteArrayMap extends it.unimi.dsi.fastutil.chars.AbstractChar2ByteMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient char[] key;
    private transient byte[] value;
    private int size;

    // ========== МЕТОДЫ ==========

    public Char2ByteArrayMap(char[] arg0, byte[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Keys and values have different...", ", ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ByteMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteArrayMap() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ByteMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key, it.unimi.dsi.fastutil.bytes.ByteArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteArrayMap(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ByteMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteArrayMap(it.unimi.dsi.fastutil.chars.Char2ByteMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteMap.size, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.<init>, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteArrayMap(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.<init>, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2ByteArrayMap(char[] arg0, byte[] arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Keys and values have different...", ", ", ")" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2ByteMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.Char2ByteMap$FastEntrySet char2ByteEntrySet() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap$EntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int findKey(char arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte get(char arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(byte arg0) {
        // Байткод инструкций: 18
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte put(char arg0, byte arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.findKey и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public byte remove(char arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.findKey, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.bytes.ByteCollection values() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2ByteArrayMap clone() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [C.clone, [B.clone
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeChar, java.io.ObjectOutputStream.writeByte
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readChar, java.io.ObjectInputStream.readByte
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key, it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2ByteEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.char2ByteEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(it.unimi.dsi.fastutil.chars.Char2ByteArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static char[] access$100(it.unimi.dsi.fastutil.chars.Char2ByteArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static byte[] access$200(it.unimi.dsi.fastutil.chars.Char2ByteArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(it.unimi.dsi.fastutil.chars.Char2ByteArrayMap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(it.unimi.dsi.fastutil.chars.Char2ByteArrayMap arg0, char arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2ByteArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
