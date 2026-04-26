package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/NativeMappedConverter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class NativeMappedConverter implements com.sun.jna.TypeConverter {

    // ========== ПОЛЯ ==========
    private static final java.util.Map converters;
    private final java.lang.Class type;
    private final java.lang.Class nativeType;
    private final com.sun.jna.NativeMapped instance;

    // ========== МЕТОДЫ ==========

    public static com.sun.jna.NativeMappedConverter getInstance(java.lang.Class arg0) {
        // Байткод инструкций: 48
        // Вызовы методов: java.util.Map.get, java.lang.ref.Reference.get, com.sun.jna.NativeMappedConverter.<init>, java.lang.ref.SoftReference.<init>, java.util.Map.put
        // Доступ к полям: com.sun.jna.NativeMappedConverter.converters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public NativeMappedConverter(java.lang.Class arg0) {
        // Байткод инструкций: 32
        // Строковые константы: "Type must derive from "
        // Вызовы методов: java.lang.Object.<init>, java.lang.Class.isAssignableFrom, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.sun.jna.NativeMappedConverter.type, com.sun.jna.NativeMappedConverter.instance, com.sun.jna.NativeMappedConverter.nativeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.sun.jna.NativeMapped defaultValue() {
        // Байткод инструкций: 49
        // Строковые константы: "Can't create an instance of ", ", requires a no-arg constructo...", "Not allowed to create an insta..." и еще 1
        // Вызовы методов: java.lang.Class.newInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.jna.NativeMappedConverter.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object fromNative(java.lang.Object arg0, com.sun.jna.FromNativeContext arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.NativeMapped.fromNative
        // Доступ к полям: com.sun.jna.NativeMappedConverter.instance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Class nativeType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.NativeMappedConverter.nativeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object toNative(java.lang.Object arg0, com.sun.jna.ToNativeContext arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Class.isAssignableFrom, com.sun.jna.NativeMappedConverter.defaultValue, com.sun.jna.NativeMapped.toNative
        // Доступ к полям: com.sun.jna.NativeMappedConverter.nativeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
