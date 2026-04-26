package it.unimi.dsi.fastutil.chars;

// Декомпилировано с демаппингом из: it/unimi/dsi/fastutil/chars/Char2FloatArrayMap.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class Char2FloatArrayMap extends it.unimi.dsi.fastutil.chars.AbstractChar2FloatMap implements java.io.Serializable, java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private transient char[] key;
    private transient float[] value;
    private int size;

    // ========== МЕТОДЫ ==========

    public Char2FloatArrayMap(char[] arg0, float[] arg1) {
        // Байткод инструкций: 39
        // Строковые константы: "Keys and values have different...", ", ", ")"
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2FloatMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatArrayMap() {
        // Байткод инструкций: 9
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2FloatMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.CharArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key, it.unimi.dsi.fastutil.floats.FloatArrays.EMPTY_ARRAY, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatArrayMap(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2FloatMap.<init>
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatArrayMap(it.unimi.dsi.fastutil.chars.Char2FloatMap arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatMap.size, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.<init>, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatArrayMap(java.util.Map arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Map.size, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.<init>, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.putAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Char2FloatArrayMap(char[] arg0, float[] arg1, int arg2) {
        // Байткод инструкций: 62
        // Строковые константы: "Keys and values have different...", ", ", ")" и еще 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.AbstractChar2FloatMap.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.chars.Char2FloatMap$FastEntrySet char2FloatEntrySet() {
        // Байткод инструкций: 6
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap$EntrySet.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int findKey(char arg0) {
        // Байткод инструкций: 20
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public float get(char arg0) {
        // Байткод инструкций: 24
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public int size() {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean containsKey(char arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean containsValue(float arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Float.floatToIntBits
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isEmpty() {
        // Байткод инструкций: 9
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public float put(char arg0, float arg1) {
        // Байткод инструкций: 103
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.findKey и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.defRetValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public float remove(char arg0) {
        // Байткод инструкций: 51
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.findKey, java.lang.System.arraycopy и другие...
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.defRetValue, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public it.unimi.dsi.fastutil.chars.CharSet keySet() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap$1.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.floats.FloatCollection values() {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap$2.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public it.unimi.dsi.fastutil.chars.Char2FloatArrayMap clone() {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.clone, java.lang.InternalError.<init>, [C.clone, [F.clone
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void writeObject(java.io.ObjectOutputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 25
        // Вызовы методов: java.io.ObjectOutputStream.defaultWriteObject, java.io.ObjectOutputStream.writeChar, java.io.ObjectOutputStream.writeFloat
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readObject(java.io.ObjectInputStream arg0) throws java.io.IOException, java.lang.ClassNotFoundException {
        // Байткод инструкций: 35
        // Вызовы методов: java.io.ObjectInputStream.defaultReadObject, java.io.ObjectInputStream.readChar, java.io.ObjectInputStream.readFloat
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key, it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public it.unimi.dsi.fastutil.objects.ObjectSet char2FloatEntrySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.char2FloatEntrySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Collection values() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.values
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set keySet() {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.keySet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$000(it.unimi.dsi.fastutil.chars.Char2FloatArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static char[] access$100(it.unimi.dsi.fastutil.chars.Char2FloatArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.key
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static float[] access$200(it.unimi.dsi.fastutil.chars.Char2FloatArrayMap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$010(it.unimi.dsi.fastutil.chars.Char2FloatArrayMap arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$300(it.unimi.dsi.fastutil.chars.Char2FloatArrayMap arg0, char arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.chars.Char2FloatArrayMap.findKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
