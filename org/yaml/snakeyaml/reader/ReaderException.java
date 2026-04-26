package org.yaml.snakeyaml.reader;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/reader/ReaderException.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ReaderException extends org.yaml.snakeyaml.error.YAMLException {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 8710781187529689083;
    private final java.lang.String name;
    private final int codePoint;
    private final int position;

    // ========== МЕТОДЫ ==========

    public ReaderException(java.lang.String arg0, int arg1, int arg2, java.lang.String arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.yaml.snakeyaml.error.YAMLException.<init>
        // Доступ к полям: org.yaml.snakeyaml.reader.ReaderException.name, org.yaml.snakeyaml.reader.ReaderException.codePoint, org.yaml.snakeyaml.reader.ReaderException.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.reader.ReaderException.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCodePoint() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.reader.ReaderException.codePoint
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPosition() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.reader.ReaderException.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 38
        // Строковые константы: "unacceptable code point '", "' (0x", ") " и еще 2
        // Вызовы методов: java.lang.Character.toChars, java.lang.String.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toHexString
        // Доступ к полям: org.yaml.snakeyaml.reader.ReaderException.codePoint, org.yaml.snakeyaml.reader.ReaderException.name, org.yaml.snakeyaml.reader.ReaderException.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
