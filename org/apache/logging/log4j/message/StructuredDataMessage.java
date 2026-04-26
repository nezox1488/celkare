package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/StructuredDataMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StructuredDataMessage extends org.apache.logging.log4j.message.MapMessage implements org.apache.logging.log4j.util.StringBuilderFormattable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1703221292892071920;
    private static final int MAX_LENGTH = 32;
    private static final int HASHVAL = 31;
    private org.apache.logging.log4j.message.StructuredDataId field4;
    private java.lang.String message;
    private java.lang.String type;

    // ========== МЕТОДЫ ==========

    public StructuredDataMessage(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 17
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.<init>, org.apache.logging.log4j.message.StructuredDataId.<init>
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.id, org.apache.logging.log4j.message.StructuredDataMessage.message, org.apache.logging.log4j.message.StructuredDataMessage.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StructuredDataMessage(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.<init>, org.apache.logging.log4j.message.StructuredDataId.<init>
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.id, org.apache.logging.log4j.message.StructuredDataMessage.message, org.apache.logging.log4j.message.StructuredDataMessage.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StructuredDataMessage(org.apache.logging.log4j.message.StructuredDataId arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.id, org.apache.logging.log4j.message.StructuredDataMessage.message, org.apache.logging.log4j.message.StructuredDataMessage.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StructuredDataMessage(org.apache.logging.log4j.message.StructuredDataId arg0, java.lang.String arg1, java.lang.String arg2, java.util.Map arg3) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.id, org.apache.logging.log4j.message.StructuredDataMessage.message, org.apache.logging.log4j.message.StructuredDataMessage.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private StructuredDataMessage(org.apache.logging.log4j.message.StructuredDataMessage arg0, java.util.Map arg1) {
        // Байткод инструкций: 16
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.<init>
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.id, org.apache.logging.log4j.message.StructuredDataMessage.message, org.apache.logging.log4j.message.StructuredDataMessage.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected StructuredDataMessage() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.message.StructuredDataMessage with(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String[] getFormats() {
        // Байткод инструкций: 32
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage$Format.values, org.apache.logging.log4j.message.StructuredDataMessage$Format.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.StructuredDataId getId() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setId(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataId.<init>
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void setId(org.apache.logging.log4j.message.StructuredDataId arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.id
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setType(java.lang.String arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "structured data type exceeds m..."
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage.asString
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage$Format.FULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void setMessageFormat(java.lang.String arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void validate(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage.validateKey
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void validateKey(java.lang.String arg0) {
        // Байткод инструкций: 54
        // Строковые константы: "Structured data keys are limit...", "Structured data keys must cont..."
        // Вызовы методов: java.lang.String.length, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String asString() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage.asString
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage$Format.FULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String asString(java.lang.String arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.util.EnglishEnums.valueOf, org.apache.logging.log4j.message.StructuredDataMessage.asString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final java.lang.String asString(org.apache.logging.log4j.message.StructuredDataMessage$Format arg0, org.apache.logging.log4j.message.StructuredDataId arg1) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.message.StructuredDataMessage.asString, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void asString(org.apache.logging.log4j.message.StructuredDataMessage$Format arg0, org.apache.logging.log4j.message.StructuredDataId arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 76
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage$Format.equals, org.apache.logging.log4j.message.StructuredDataMessage.getType, java.lang.StringBuilder.append, org.apache.logging.log4j.message.StructuredDataMessage.getId, org.apache.logging.log4j.message.StructuredDataId.makeId и другие...
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage$Format.FULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage.asString
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage$Format.FULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedMessage(java.lang.String[] arg0) {
        // Байткод инструкций: 50
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage$Format.name, java.lang.String.equalsIgnoreCase, org.apache.logging.log4j.message.StructuredDataMessage.asXml, org.apache.logging.log4j.message.StructuredDataMessage.asString
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage$Format.XML, org.apache.logging.log4j.message.StructuredDataMessage$Format.FULL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String asXml() {
        // Байткод инструкций: 51
        // Строковые константы: "<StructuredData>\n", "<type>", "</type>\n" и еще 3
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.message.StructuredDataMessage.getId, org.apache.logging.log4j.message.StructuredDataId.getName, java.lang.StringBuilder.toString, java.lang.StringBuilder.append и другие...
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.type
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage.asString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.MapMessage newInstance(java.util.Map arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 83
        // Вызовы методов: java.lang.Object.getClass, org.apache.logging.log4j.message.MapMessage.equals, java.lang.String.equals, java.lang.Object.equals и другие...
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.type, org.apache.logging.log4j.message.StructuredDataMessage.id, org.apache.logging.log4j.message.StructuredDataMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 50
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.hashCode, java.lang.String.hashCode, java.lang.Object.hashCode
        // Доступ к полям: org.apache.logging.log4j.message.StructuredDataMessage.type, org.apache.logging.log4j.message.StructuredDataMessage.id, org.apache.logging.log4j.message.StructuredDataMessage.message
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public org.apache.logging.log4j.message.MapMessage with(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.message.StructuredDataMessage.with
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
