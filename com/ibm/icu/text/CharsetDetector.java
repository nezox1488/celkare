package com.ibm.icu.text;

// Декомпилировано с демаппингом из: com/ibm/icu/text/CharsetDetector.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class CharsetDetector {

    // ========== ПОЛЯ ==========
    private static final int kBufSize = 8000;
    byte[] fInputBytes;
    int fInputLen;
    short[] fByteStats;
    boolean fC1Bytes;
    java.lang.String fDeclaredEncoding;
    byte[] fRawInput;
    int fRawLength;
    java.io.InputStream fInputStream;
    private boolean fStripTags;
    private boolean[] fEnabledRecognizers;
    private static final java.util.List ALL_CS_RECOGNIZERS;

    // ========== МЕТОДЫ ==========

    public CharsetDetector() {
        // Байткод инструкций: 17
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.fInputBytes, com.ibm.icu.text.CharsetDetector.fByteStats, com.ibm.icu.text.CharsetDetector.fC1Bytes, com.ibm.icu.text.CharsetDetector.fStripTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public com.ibm.icu.text.CharsetDetector setDeclaredEncoding(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.fDeclaredEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CharsetDetector setText(byte[] arg0) {
        // Байткод инструкций: 9
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.fRawInput, com.ibm.icu.text.CharsetDetector.fRawLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CharsetDetector setText(java.io.InputStream arg0) throws java.io.IOException {
        // Байткод инструкций: 49
        // Вызовы методов: java.io.InputStream.mark, java.io.InputStream.read, java.io.InputStream.reset
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.fInputStream, com.ibm.icu.text.CharsetDetector.fRawInput, com.ibm.icu.text.CharsetDetector.fRawLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CharsetMatch detect() {
        // Байткод инструкций: 16
        // Вызовы методов: com.ibm.icu.text.CharsetDetector.detectAll
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CharsetMatch[] detectAll() {
        // Байткод инструкций: 63
        // Вызовы методов: java.util.ArrayList.<init>, com.ibm.icu.text.CharsetDetector.MungeInput, java.util.List.size, java.util.List.get, com.ibm.icu.text.CharsetRecognizer.match и другие...
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.ALL_CS_RECOGNIZERS, com.ibm.icu.text.CharsetDetector.fEnabledRecognizers, com.ibm.icu.text.CharsetDetector$CSRecognizerInfo.isDefaultEnabled, com.ibm.icu.text.CharsetDetector$CSRecognizerInfo.recognizer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Reader getReader(java.io.InputStream arg0, java.lang.String arg1) {
        // Байткод инструкций: 25
        // Вызовы методов: com.ibm.icu.text.CharsetDetector.setText, com.ibm.icu.text.CharsetDetector.detect, com.ibm.icu.text.CharsetMatch.getReader
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.fDeclaredEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString(byte[] arg0, java.lang.String arg1) {
        // Байткод инструкций: 26
        // Вызовы методов: com.ibm.icu.text.CharsetDetector.setText, com.ibm.icu.text.CharsetDetector.detect, com.ibm.icu.text.CharsetMatch.getString
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.fDeclaredEncoding
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String[] getAllDetectableCharsets() {
        // Байткод инструкций: 25
        // Вызовы методов: java.util.List.size, java.util.List.get, com.ibm.icu.text.CharsetRecognizer.getName
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.ALL_CS_RECOGNIZERS, com.ibm.icu.text.CharsetDetector$CSRecognizerInfo.recognizer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean inputFilterEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.fStripTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean enableInputFilter(boolean arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.fStripTags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void MungeInput() {
        // Байткод инструкций: 163
        // Вызовы методов: java.util.Arrays.fill и другие...
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.fStripTags, com.ibm.icu.text.CharsetDetector.fRawLength, com.ibm.icu.text.CharsetDetector.fInputBytes, com.ibm.icu.text.CharsetDetector.fRawInput, com.ibm.icu.text.CharsetDetector.fInputLen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getDetectableCharsets() {
        // Байткод инструкций: 50
        // Вызовы методов: java.util.List.size, java.util.ArrayList.<init>, java.util.List.get, com.ibm.icu.text.CharsetRecognizer.getName, java.util.List.add
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.ALL_CS_RECOGNIZERS, com.ibm.icu.text.CharsetDetector.fEnabledRecognizers, com.ibm.icu.text.CharsetDetector$CSRecognizerInfo.isDefaultEnabled, com.ibm.icu.text.CharsetDetector$CSRecognizerInfo.recognizer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.ibm.icu.text.CharsetDetector setDetectableCharset(java.lang.String arg0, boolean arg1) {
        // Байткод инструкций: 96
        // Строковые константы: "Invalid encoding: "", """
        // Вызовы методов: java.util.List.size, java.util.List.get, com.ibm.icu.text.CharsetRecognizer.getName, java.lang.String.equals, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: com.ibm.icu.text.CharsetDetector.ALL_CS_RECOGNIZERS, com.ibm.icu.text.CharsetDetector$CSRecognizerInfo.recognizer, com.ibm.icu.text.CharsetDetector$CSRecognizerInfo.isDefaultEnabled, com.ibm.icu.text.CharsetDetector.fEnabledRecognizers
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
