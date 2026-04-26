package org.yaml.snakeyaml.reader;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/reader/UnicodeReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class UnicodeReader extends java.io.Reader {

    // ========== ПОЛЯ ==========
    private static final java.nio.charset.Charset UTF8;
    private static final java.nio.charset.Charset UTF16BE;
    private static final java.nio.charset.Charset UTF16LE;
    java.io.PushbackInputStream internalIn;
    java.io.InputStreamReader internalIn2;
    private static final int BOM_SIZE = 3;

    // ========== МЕТОДЫ ==========

    public UnicodeReader(java.io.InputStream arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.io.Reader.<init>, java.io.PushbackInputStream.<init>
        // Доступ к полям: org.yaml.snakeyaml.reader.UnicodeReader.internalIn2, org.yaml.snakeyaml.reader.UnicodeReader.internalIn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getEncoding() {
        // Байткод инструкций: 4
        // Вызовы методов: java.io.InputStreamReader.getEncoding
        // Доступ к полям: org.yaml.snakeyaml.reader.UnicodeReader.internalIn2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void init() throws java.io.IOException {
        // Байткод инструкций: 105
        // Вызовы методов: java.io.PushbackInputStream.read, java.io.PushbackInputStream.unread, java.nio.charset.Charset.newDecoder, java.nio.charset.CharsetDecoder.onUnmappableCharacter, java.io.InputStreamReader.<init> и другие...
        // Доступ к полям: org.yaml.snakeyaml.reader.UnicodeReader.internalIn2, org.yaml.snakeyaml.reader.UnicodeReader.internalIn, org.yaml.snakeyaml.reader.UnicodeReader.UTF8, org.yaml.snakeyaml.reader.UnicodeReader.UTF16BE, org.yaml.snakeyaml.reader.UnicodeReader.UTF16LE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void close() throws java.io.IOException {
        // Байткод инструкций: 6
        // Вызовы методов: org.yaml.snakeyaml.reader.UnicodeReader.init, java.io.InputStreamReader.close
        // Доступ к полям: org.yaml.snakeyaml.reader.UnicodeReader.internalIn2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int read(char[] arg0, int arg1, int arg2) throws java.io.IOException {
        // Байткод инструкций: 9
        // Вызовы методов: org.yaml.snakeyaml.reader.UnicodeReader.init, java.io.InputStreamReader.read
        // Доступ к полям: org.yaml.snakeyaml.reader.UnicodeReader.internalIn2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
