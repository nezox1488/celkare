package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/StructuredDataId.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StructuredDataId implements java.io.Serializable, org.apache.logging.log4j.util.StringBuilderFormattable {

    // ========== ПОЛЯ ==========
    public static final org.apache.logging.log4j.message.StructuredDataId TIME_QUALITY;
    public static final org.apache.logging.log4j.message.StructuredDataId ORIGIN;
    public static final org.apache.logging.log4j.message.StructuredDataId META;
    public static final int RESERVED = -1;
    private static final long serialVersionUID = 9031746276396249990;
    private static final int MAX_LENGTH = 32;
    private static final java.lang.String AT_SIGN = "@";
    private final java.lang.String name;
    private final int enterpriseNumber;
    private final java.lang.String[] required;
    private final java.lang.String[] optional;

    // ========== МЕТОДЫ ==========

    protected StructuredDataId(java.lang.String arg0, java.lang.String[] arg1, java.lang.String[] arg2) {
        // Байткод инструкций: 65
        // Строковые константы: "Length of id %s exceeds maximu...", "@"
        // Вызовы методов: java.lang.Object.<init>, java.lang.String.length, java.lang.Integer.valueOf, java.lang.String.format, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataId.name, org.apache.logging.log4j.message.StructuredDataId.enterpriseNumber, org.apache.logging.log4j.message.StructuredDataId.required, org.apache.logging.log4j.message.StructuredDataId.optional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StructuredDataId(java.lang.String arg0, int arg1, java.lang.String[] arg2, java.lang.String[] arg3) {
        // Байткод инструкций: 77
        // Строковые константы: "No structured id name was supp...", "@", "Structured id name cannot cont..." и еще 4
        // Вызовы методов: java.lang.Object.<init>, java.lang.IllegalArgumentException.<init>, java.lang.String.contains, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataId.name, org.apache.logging.log4j.message.StructuredDataId.enterpriseNumber, org.apache.logging.log4j.message.StructuredDataId.required, org.apache.logging.log4j.message.StructuredDataId.optional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.message.StructuredDataId makeId(org.apache.logging.log4j.message.StructuredDataId arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataId.getName, org.apache.logging.log4j.message.StructuredDataId.getEnterpriseNumber, org.apache.logging.log4j.message.StructuredDataId.makeId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.StructuredDataId makeId(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataId.<init>
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataId.name, org.apache.logging.log4j.message.StructuredDataId.required, org.apache.logging.log4j.message.StructuredDataId.optional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getRequired() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataId.required
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getOptional() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataId.optional
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataId.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getEnterpriseNumber() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataId.enterpriseNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isReserved() {
        // Байткод инструкций: 9
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataId.enterpriseNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, org.apache.logging.log4j.message.StructuredDataId.formatTo, java.lang.StringBuilder.toString
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataId.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 22
        // Строковые константы: "@"
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataId.isReserved, java.lang.StringBuilder.append
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataId.name, org.apache.logging.log4j.message.StructuredDataId.enterpriseNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
