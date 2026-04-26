package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CharsetMatch.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CharsetMatch implements java.lang.Comparable {

    // ========== ПОЛЯ ==========
    private int fConfidence;
    private byte[] fRawInput;
    private int fRawLength;
    private java.io.InputStream fInputStream;
    private java.lang.String fCharsetName;
    private java.lang.String fLang;

    // ========== МЕТОДЫ ==========

    public java.io.Reader getReader() {
        // Байткод инструкций: 29
        // Вызовы методов: java.io.ByteArrayInputStream.<init>, java.io.InputStream.reset, com.ibm.icu.text.CharsetMatch.getName, java.io.InputStreamReader.<init>
        // Доступ к полям: com.ibm.icu.text.CharsetMatch.fInputStream, com.ibm.icu.text.CharsetMatch.fRawInput, com.ibm.icu.text.CharsetMatch.fRawLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString() throws java.io.IOException {
        // Байткод инструкций: 4
        // Вызовы методов: com.ibm.icu.text.CharsetMatch.getString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString(int arg0) throws java.io.IOException {
        // Байткод инструкций: 88
        // Строковые константы: "_rtl", "_ltr", "_rtl"
        // Числовые константы: 2147483647
        // Вызовы методов: java.lang.StringBuilder.<init>, com.ibm.icu.text.CharsetMatch.getReader, java.lang.Math.min, java.io.Reader.read, java.lang.StringBuilder.append и другие...
        // Доступ к полям: com.ibm.icu.text.CharsetMatch.fInputStream, com.ibm.icu.text.CharsetMatch.fRawInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getConfidence() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.CharsetMatch.fConfidence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.CharsetMatch.fCharsetName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getLanguage() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.CharsetMatch.fLang
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int compareTo(com.ibm.icu.text.CharsetMatch arg0) {
        // Байткод инструкций: 21
        // Доступ к полям: com.ibm.icu.text.CharsetMatch.fConfidence
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    CharsetMatch(com.ibm.icu.text.CharsetDetector arg0, com.ibm.icu.text.CharsetRecognizer arg1, int arg2) {
        // Байткод инструкций: 36
        // Вызовы методов: java.lang.Object.<init>, com.ibm.icu.text.CharsetRecognizer.getName, com.ibm.icu.text.CharsetRecognizer.getLanguage
        // Доступ к полям: com.ibm.icu.text.CharsetMatch.fRawInput, com.ibm.icu.text.CharsetMatch.fInputStream, com.ibm.icu.text.CharsetMatch.fConfidence, com.ibm.icu.text.CharsetDetector.fInputStream, com.ibm.icu.text.CharsetDetector.fRawInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    CharsetMatch(com.ibm.icu.text.CharsetDetector arg0, com.ibm.icu.text.CharsetRecognizer arg1, int arg2, java.lang.String arg3, java.lang.String arg4) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.CharsetMatch.fRawInput, com.ibm.icu.text.CharsetMatch.fInputStream, com.ibm.icu.text.CharsetMatch.fConfidence, com.ibm.icu.text.CharsetDetector.fInputStream, com.ibm.icu.text.CharsetDetector.fRawInput
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int compareTo(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.ibm.icu.text.CharsetMatch.compareTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
