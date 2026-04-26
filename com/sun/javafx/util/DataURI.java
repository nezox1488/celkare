package com.sun.javafx.util;

// Декомпилировано с демаппингом из: com/sun/javafx/util/DataURI.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public class DataURI {

    // ========== ПОЛЯ ==========
    private final java.lang.String originalUri;
    private final java.lang.String originalData;
    private final java.lang.String mimeType;
    private final java.lang.String mimeSubtype;
    private final java.util.Map parameters;
    private final boolean base64;
    private final byte[] data;

    // ========== МЕТОДЫ ==========

    public static boolean matchScheme(java.lang.String arg0) {
        // Байткод инструкций: 30
        // Строковые константы: "data:"
        // Вызовы методов: java.lang.String.length, java.lang.String.stripLeading, java.lang.String.substring, java.lang.String.equalsIgnoreCase
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static com.sun.javafx.util.DataURI tryParse(java.lang.String arg0) {
        // Байткод инструкций: 169
        // Строковые константы: "text", "plain", ";" и еще 3
        // Вызовы методов: com.sun.javafx.util.DataURI.matchScheme, java.lang.String.trim, java.lang.String.indexOf, java.lang.IllegalArgumentException.<init>, java.lang.String.substring и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private DataURI(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.util.Map arg4, boolean arg5, byte[] arg6) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.util.DataURI.originalUri, com.sun.javafx.util.DataURI.originalData, com.sun.javafx.util.DataURI.mimeType, com.sun.javafx.util.DataURI.mimeSubtype, com.sun.javafx.util.DataURI.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getMimeType() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.util.DataURI.mimeType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getMimeSubtype() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.util.DataURI.mimeSubtype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getParameters() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.util.DataURI.parameters
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isBase64() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.util.DataURI.base64
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public byte[] getData() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.util.DataURI.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 35
        // Вызовы методов: java.lang.String.length, java.lang.String.substring
        // Доступ к полям: com.sun.javafx.util.DataURI.originalData, com.sun.javafx.util.DataURI.originalUri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 44
        // Вызовы методов: java.util.Objects.equals, java.util.Arrays.equals
        // Доступ к полям: com.sun.javafx.util.DataURI.base64, com.sun.javafx.util.DataURI.mimeType, com.sun.javafx.util.DataURI.mimeSubtype, com.sun.javafx.util.DataURI.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.Boolean.valueOf, java.util.Objects.hash, java.util.Arrays.hashCode
        // Доступ к полям: com.sun.javafx.util.DataURI.mimeType, com.sun.javafx.util.DataURI.mimeSubtype, com.sun.javafx.util.DataURI.base64, com.sun.javafx.util.DataURI.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
