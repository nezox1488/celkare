package org.apache.http.config;

// Декомпилировано с демаппингом из: org/apache/http/config/MessageConstraints.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class MessageConstraints implements java.lang.Cloneable {

    // ========== ПОЛЯ ==========
    public static final org.apache.http.config.MessageConstraints DEFAULT;
    private final int maxLineLength;
    private final int maxHeaderCount;

    // ========== МЕТОДЫ ==========

    MessageConstraints(int arg0, int arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.http.config.MessageConstraints.maxLineLength, org.apache.http.config.MessageConstraints.maxHeaderCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxLineLength() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.MessageConstraints.maxLineLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getMaxHeaderCount() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.http.config.MessageConstraints.maxHeaderCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected org.apache.http.config.MessageConstraints clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 21
        // Строковые константы: "[maxLineLength=", ", maxHeaderCount=", "]"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.http.config.MessageConstraints.maxLineLength, org.apache.http.config.MessageConstraints.maxHeaderCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.config.MessageConstraints lineLen(int arg0) {
        // Байткод инструкций: 8
        // Строковые константы: "Max line length"
        // Вызовы методов: org.apache.http.util.Args.notNegative, org.apache.http.config.MessageConstraints.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.config.MessageConstraints$Builder custom() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.http.config.MessageConstraints$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.http.config.MessageConstraints$Builder copy(org.apache.http.config.MessageConstraints arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Message constraints"
        // Вызовы методов: org.apache.http.util.Args.notNull, org.apache.http.config.MessageConstraints$Builder.<init>, org.apache.http.config.MessageConstraints.getMaxHeaderCount, org.apache.http.config.MessageConstraints$Builder.setMaxHeaderCount, org.apache.http.config.MessageConstraints.getMaxLineLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.http.config.MessageConstraints.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
