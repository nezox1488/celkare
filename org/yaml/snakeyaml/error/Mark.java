package org.yaml.snakeyaml.error;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/error/Mark.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class Mark implements java.io.Serializable {

    // ========== ПОЛЯ ==========
    private java.lang.String name;
    private int index;
    private int line;
    private int column;
    private int[] buffer;
    private int pointer;

    // ========== МЕТОДЫ ==========

    private static int[] toCodePoints(char[] arg0) {
        // Байткод инструкций: 34
        // Вызовы методов: java.lang.Character.codePointCount, java.lang.Character.codePointAt, java.lang.Character.charCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Mark(java.lang.String arg0, int arg1, int arg2, int arg3, char[] arg4, int arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: org.yaml.snakeyaml.error.Mark.toCodePoints, org.yaml.snakeyaml.error.Mark.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Mark(java.lang.String arg0, int arg1, int arg2, int arg3, java.lang.String arg4, int arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.String.toCharArray, org.yaml.snakeyaml.error.Mark.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Mark(java.lang.String arg0, int arg1, int arg2, int arg3, int[] arg4, int arg5) {
        // Байткод инструкций: 21
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.yaml.snakeyaml.error.Mark.name, org.yaml.snakeyaml.error.Mark.index, org.yaml.snakeyaml.error.Mark.line, org.yaml.snakeyaml.error.Mark.column, org.yaml.snakeyaml.error.Mark.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isLineBreak(int arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.yaml.snakeyaml.scanner.Constant.has
        // Доступ к полям: org.yaml.snakeyaml.scanner.Constant.NULL_OR_LINEBR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String get_snippet(int arg0, int arg1) {
        // Байткод инструкций: 143
        // Строковые константы: "", " ... ", "" и еще 5
        // Вызовы методов: org.yaml.snakeyaml.error.Mark.isLineBreak, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.appendCodePoint, java.lang.String.length и другие...
        // Доступ к полям: org.yaml.snakeyaml.error.Mark.pointer, org.yaml.snakeyaml.error.Mark.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String get_snippet() {
        // Байткод инструкций: 5
        // Вызовы методов: org.yaml.snakeyaml.error.Mark.get_snippet
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 46
        // Строковые константы: " in ", ", line ", ", column " и еще 1
        // Вызовы методов: org.yaml.snakeyaml.error.Mark.get_snippet, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.yaml.snakeyaml.error.Mark.name, org.yaml.snakeyaml.error.Mark.line, org.yaml.snakeyaml.error.Mark.column
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.error.Mark.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getLine() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.error.Mark.line
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getColumn() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.error.Mark.column
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.error.Mark.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int[] getBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.error.Mark.buffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getPointer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.error.Mark.pointer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
