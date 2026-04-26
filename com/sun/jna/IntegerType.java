package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/IntegerType.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract class IntegerType extends java.lang.Number implements com.sun.jna.NativeMapped {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private int size;
    private java.lang.Number number;
    private boolean unsigned;
    private long value;

    // ========== МЕТОДЫ ==========

    public IntegerType(int arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.IntegerType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntegerType(int arg0, boolean arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.IntegerType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntegerType(int arg0, long arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.IntegerType.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public IntegerType(int arg0, long arg1, boolean arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Number.<init>, com.sun.jna.IntegerType.setValue
        // Доступ к полям: com.sun.jna.IntegerType.size, com.sun.jna.IntegerType.unsigned
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setValue(long arg0) {
        // Байткод инструкций: 153
        // Строковые константы: "Unsupported size: ", "Argument value 0x", " exceeds native capacity (" и еще 1
        // Числовые константы: 255, 65535, 4294967295, -1
        // Вызовы методов: java.lang.Byte.valueOf, java.lang.Short.valueOf, java.lang.Integer.valueOf, java.lang.Long.valueOf, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.sun.jna.IntegerType.value, com.sun.jna.IntegerType.size, com.sun.jna.IntegerType.unsigned, com.sun.jna.IntegerType.number
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object toNative() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.IntegerType.number
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromNative(java.lang.Object arg0, com.sun.jna.FromNativeContext arg1) {
        // Байткод инструкций: 52
        // Строковые константы: "Can't instantiate ", "Not allowed to instantiate "
        // Вызовы методов: java.lang.Number.longValue, java.lang.Object.getClass, java.lang.Class.newInstance, com.sun.jna.IntegerType.setValue, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class nativeType() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.getClass
        // Доступ к полям: com.sun.jna.IntegerType.number
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int intValue() {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.jna.IntegerType.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public long longValue() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.IntegerType.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public float floatValue() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Number.floatValue
        // Доступ к полям: com.sun.jna.IntegerType.number
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0f;
    }

    public double doubleValue() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Number.doubleValue
        // Доступ к полям: com.sun.jna.IntegerType.number
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.equals
        // Доступ к полям: com.sun.jna.IntegerType.number
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: com.sun.jna.IntegerType.number
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: com.sun.jna.IntegerType.number
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(com.sun.jna.IntegerType arg0, com.sun.jna.IntegerType arg1) {
        // Байткод инструкций: 22
        // Вызовы методов: com.sun.jna.IntegerType.longValue, com.sun.jna.IntegerType.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static int compare(com.sun.jna.IntegerType arg0, long arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: com.sun.jna.IntegerType.longValue, com.sun.jna.IntegerType.compare
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static final int compare(long arg0, long arg1) {
        // Байткод инструкций: 16
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
