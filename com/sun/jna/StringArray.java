package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/StringArray.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StringArray extends com.sun.jna.Memory implements com.sun.jna.Function$PostCallRead {

    // ========== ПОЛЯ ==========
    private java.lang.String encoding;
    private java.util.List natives;
    private java.lang.Object[] original;

    // ========== МЕТОДЫ ==========

    public StringArray(java.lang.String[] arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.StringArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringArray(java.lang.String[] arg0, boolean arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "--WIDE-STRING--"
        // Вызовы методов: com.sun.jna.Native.getDefaultStringEncoding, com.sun.jna.StringArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringArray(java.lang.String[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.StringArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringArray(com.sun.jna.WString[] arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "--WIDE-STRING--"
        // Вызовы методов: com.sun.jna.StringArray.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private StringArray(java.lang.Object[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: com.sun.jna.Memory.<init>, java.util.ArrayList.<init>, java.lang.Object.toString, com.sun.jna.NativeString.<init>, java.util.List.add и другие...
        // Доступ к полям: com.sun.jna.Pointer.SIZE, com.sun.jna.StringArray.natives, com.sun.jna.StringArray.original, com.sun.jna.StringArray.encoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read() {
        // Байткод инструкций: 60
        // Строковые константы: "--WIDE-STRING--"
        // Вызовы методов: java.lang.String.equals, com.sun.jna.StringArray.getPointer, com.sun.jna.Pointer.getWideString, com.sun.jna.Pointer.getString, com.sun.jna.WString.<init> и другие...
        // Доступ к полям: com.sun.jna.StringArray.original, com.sun.jna.StringArray.encoding, com.sun.jna.Pointer.SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toString() {
        // Байткод инструкций: 26
        // Строковые константы: "--WIDE-STRING--", "const wchar_t*[]", "const char*[]"
        // Вызовы методов: java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.util.Arrays.asList, java.lang.StringBuilder.toString
        // Доступ к полям: com.sun.jna.StringArray.encoding, com.sun.jna.StringArray.original
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
