package org.yaml.snakeyaml.reader;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/reader/StreamReader.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StreamReader {

    // ========== ПОЛЯ ==========
    private java.lang.String name;
    private final java.io.Reader stream;
    private int[] dataWindow;
    private int dataLength;
    private int pointer;
    private boolean eof;
    private int index;
    private int line;
    private int column;
    private char[] buffer;
    private static final int BUFFER_SIZE = 1025;

    // ========== МЕТОДЫ ==========

    public StreamReader(java.lang.String arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "'string'"
        // Вызовы методов: java.io.StringReader.<init>, org.yaml.snakeyaml.reader.StreamReader.<init>
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StreamReader(java.io.Reader arg0) {
        // Байткод инструкций: 35
        // Строковые константы: "'reader'"
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.pointer, org.yaml.snakeyaml.reader.StreamReader.index, org.yaml.snakeyaml.reader.StreamReader.line, org.yaml.snakeyaml.reader.StreamReader.column, org.yaml.snakeyaml.reader.StreamReader.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static boolean isPrintable(java.lang.String arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.String.length, java.lang.String.codePointAt, org.yaml.snakeyaml.reader.StreamReader.isPrintable, java.lang.Character.charCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static boolean isPrintable(int arg0) {
        // Байткод инструкций: 46
        // Числовые константы: 55295, 57344, 65533, 65536, 1114111
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.error.Mark getMark() {
        // Байткод инструкций: 16
        // Вызовы методов: org.yaml.snakeyaml.error.Mark.<init>
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.name, org.yaml.snakeyaml.reader.StreamReader.index, org.yaml.snakeyaml.reader.StreamReader.line, org.yaml.snakeyaml.reader.StreamReader.column, org.yaml.snakeyaml.reader.StreamReader.dataWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void forward() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.forward
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void forward(int arg0) {
        // Байткод инструкций: 69
        // Числовые константы: 65279
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.ensureEnoughData, org.yaml.snakeyaml.scanner.Constant.has и другие...
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.dataWindow, org.yaml.snakeyaml.reader.StreamReader.pointer, org.yaml.snakeyaml.reader.StreamReader.index, org.yaml.snakeyaml.scanner.Constant.LINEBR, org.yaml.snakeyaml.reader.StreamReader.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int peek() {
        // Байткод инструкций: 13
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.ensureEnoughData
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.dataWindow, org.yaml.snakeyaml.reader.StreamReader.pointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int peek(int arg0) {
        // Байткод инструкций: 16
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.ensureEnoughData
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.dataWindow, org.yaml.snakeyaml.reader.StreamReader.pointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String prefix(int arg0) {
        // Байткод инструкций: 34
        // Строковые константы: ""
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.ensureEnoughData, java.lang.String.<init>, java.lang.Math.min
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.dataWindow, org.yaml.snakeyaml.reader.StreamReader.pointer, org.yaml.snakeyaml.reader.StreamReader.dataLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String prefixForward(int arg0) {
        // Байткод инструкций: 24
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.prefix
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.pointer, org.yaml.snakeyaml.reader.StreamReader.index, org.yaml.snakeyaml.reader.StreamReader.column
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean ensureEnoughData() {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.ensureEnoughData
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean ensureEnoughData(int arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: org.yaml.snakeyaml.reader.StreamReader.update
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.eof, org.yaml.snakeyaml.reader.StreamReader.pointer, org.yaml.snakeyaml.reader.StreamReader.dataLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void update() {
        // Байткод инструкций: 125
        // Строковые константы: "special characters are not all..."
        // Вызовы методов: java.io.Reader.read, java.util.Arrays.copyOfRange, java.lang.Character.isHighSurrogate, java.lang.Character.codePointAt, org.yaml.snakeyaml.reader.StreamReader.isPrintable и другие...
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.stream, org.yaml.snakeyaml.reader.StreamReader.buffer, org.yaml.snakeyaml.reader.StreamReader.dataLength, org.yaml.snakeyaml.reader.StreamReader.pointer, org.yaml.snakeyaml.reader.StreamReader.dataWindow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getColumn() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.column
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLine() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.reader.StreamReader.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
