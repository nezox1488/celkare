package org.apache.http.message;

// Декомпилировано с демаппингом из: org/apache/http/message/ParserCursor.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class ParserCursor {

    // ========== ПОЛЯ ==========
    private final int lowerBound;
    private final int upperBound;
    private int pos;

    // ========== МЕТОДЫ ==========

    public ParserCursor(int arg0, int arg1) {
        // Байткод инструкций: 29
        // Строковые константы: "Lower bound cannot be negative", "Lower bound cannot be greater ..."
        // Вызовы методов: java.lang.Object.<init>, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: org.apache.http.message.ParserCursor.lowerBound, org.apache.http.message.ParserCursor.upperBound, org.apache.http.message.ParserCursor.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getLowerBound() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.ParserCursor.lowerBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getUpperBound() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.ParserCursor.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getPos() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.message.ParserCursor.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void updatePos(int arg0) {
        // Байткод инструкций: 48
        // Строковые константы: "pos: ", " < lowerBound: ", "pos: " и еще 1
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IndexOutOfBoundsException.<init>
        // Доступ к полям: org.apache.http.message.ParserCursor.lowerBound, org.apache.http.message.ParserCursor.upperBound, org.apache.http.message.ParserCursor.pos
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean atEnd() {
        // Байткод инструкций: 11
        // Доступ к полям: org.apache.http.message.ParserCursor.pos, org.apache.http.message.ParserCursor.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 41
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Integer.toString, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.message.ParserCursor.lowerBound, org.apache.http.message.ParserCursor.pos, org.apache.http.message.ParserCursor.upperBound
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
