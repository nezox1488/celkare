package com.sun.jna;

// Декомпилировано с демаппингом из: com/sun/jna/NativeString.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

class NativeString implements java.lang.CharSequence, java.lang.Comparable {

    // ========== ПОЛЯ ==========
    static final java.lang.String WIDE_STRING = "--WIDE-STRING--";
    private com.sun.jna.Pointer pointer;
    private java.lang.String encoding;

    // ========== МЕТОДЫ ==========

    public NativeString(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.Native.getDefaultStringEncoding, com.sun.jna.NativeString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NativeString(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 11
        // Строковые константы: "--WIDE-STRING--"
        // Вызовы методов: com.sun.jna.Native.getDefaultStringEncoding, com.sun.jna.NativeString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NativeString(com.sun.jna.WString arg0) {
        // Байткод инструкций: 6
        // Строковые константы: "--WIDE-STRING--"
        // Вызовы методов: com.sun.jna.WString.toString, com.sun.jna.NativeString.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public NativeString(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 72
        // Строковые константы: "String must not be null", "--WIDE-STRING--"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>, java.lang.String.equals, java.lang.String.length, com.sun.jna.NativeString$StringMemory.<init> и другие...
        // Доступ к полям: com.sun.jna.NativeString.encoding, com.sun.jna.Native.WCHAR_SIZE, com.sun.jna.NativeString.pointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.NativeString.toString, java.lang.String.hashCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: com.sun.jna.NativeString.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 42
        // Строковые константы: "--WIDE-STRING--", "const wchar_t*", "const char*" и еще 2
        // Вызовы методов: java.lang.String.equals, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.sun.jna.Pointer.getWideString, com.sun.jna.Pointer.getString
        // Доступ к полям: com.sun.jna.NativeString.encoding, com.sun.jna.NativeString.pointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.Pointer getPointer() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.NativeString.pointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public char charAt(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.NativeString.toString, java.lang.String.charAt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return '\0';
    }

    public int length() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.jna.NativeString.toString, java.lang.String.length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.CharSequence subSequence(int arg0, int arg1) {
        // Байткод инструкций: 7
        // Вызовы методов: com.sun.jna.NativeString.toString, java.nio.CharBuffer.wrap, java.nio.CharBuffer.subSequence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.jna.NativeString.toString, java.lang.Object.toString, java.lang.String.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
