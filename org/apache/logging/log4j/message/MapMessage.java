package org.apache.logging.log4j.message;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/message/MapMessage.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MapMessage implements org.apache.logging.log4j.message.MultiformatMessage, org.apache.logging.log4j.util.StringBuilderFormattable {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = -5031471831131487120;
    private final org.apache.logging.log4j.util.IndexedStringMap data;

    // ========== МЕТОДЫ ==========

    public MapMessage() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.util.SortedArrayStringMap.<init>
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public MapMessage(java.util.Map arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>, org.apache.logging.log4j.util.SortedArrayStringMap.<init>
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String[] getFormats() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage$MapFormat.names
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object[] getParameters() {
        // Байткод инструкций: 25
        // Вызовы методов: org.apache.logging.log4j.util.IndexedStringMap.size, org.apache.logging.log4j.util.IndexedStringMap.getValueAt
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormat() {
        // Байткод инструкций: 2
        // Строковые константы: ""
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getData() {
        // Байткод инструкций: 30
        // Вызовы методов: java.util.TreeMap.<init>, org.apache.logging.log4j.util.IndexedStringMap.size, org.apache.logging.log4j.util.IndexedStringMap.getKeyAt, org.apache.logging.log4j.util.IndexedStringMap.getValueAt, java.util.TreeMap.put
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.util.IndexedReadOnlyStringMap getIndexedReadOnlyStringMap() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void clear() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.util.IndexedStringMap.clear
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.message.MapMessage with(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void put(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "No value provided for key "
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>, org.apache.logging.log4j.message.MapMessage.validate
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void validate(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void putAll(java.util.Map arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getKey
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String get(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.util.IndexedStringMap.getValue
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String remove(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.util.IndexedStringMap.getValue, org.apache.logging.log4j.util.IndexedStringMap.remove
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String asString() {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.StringBuilder.<init>, org.apache.logging.log4j.message.MapMessage.format, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String asString(java.lang.String arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: org.apache.logging.log4j.util.EnglishEnums.valueOf, java.lang.StringBuilder.<init>, org.apache.logging.log4j.message.MapMessage.format, java.lang.StringBuilder.toString, org.apache.logging.log4j.message.MapMessage.asString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder format(org.apache.logging.log4j.message.MapMessage$MapFormat arg0, java.lang.StringBuilder arg1) {
        // Байткод инструкций: 34
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.appendMap, org.apache.logging.log4j.message.MapMessage$MapFormat.ordinal, org.apache.logging.log4j.message.MapMessage.asXml, org.apache.logging.log4j.message.MapMessage.asJson, org.apache.logging.log4j.message.MapMessage.asJava
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage$1.$SwitchMap$org$apache$logging$log4j$message$MapMessage$MapFormat
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void asXml(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 38
        // Строковые константы: "<Map>\n", "  <Entry key="", "">" и еще 2
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.util.IndexedStringMap.size, org.apache.logging.log4j.util.IndexedStringMap.getKeyAt, org.apache.logging.log4j.util.IndexedStringMap.getValueAt
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFormattedMessage() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.asString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFormattedMessage(java.lang.String[] arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.asString, org.apache.logging.log4j.message.MapMessage$MapFormat.lookupIgnoreCase, java.lang.StringBuilder.<init>, org.apache.logging.log4j.message.MapMessage.format, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void appendMap(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 30
        // Вызовы методов: org.apache.logging.log4j.util.IndexedStringMap.size, java.lang.StringBuilder.append, org.apache.logging.log4j.util.IndexedStringMap.getKeyAt, org.apache.logging.log4j.util.IndexedStringMap.getValueAt, org.apache.logging.log4j.util.StringBuilders.appendKeyDqValue
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void asJson(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 43
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.util.IndexedStringMap.size, org.apache.logging.log4j.util.IndexedStringMap.getKeyAt, org.apache.logging.log4j.util.StringBuilders.appendDqValue, org.apache.logging.log4j.util.IndexedStringMap.getValueAt
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void asJava(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 38
        // Строковые константы: ", "
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.util.IndexedStringMap.size, org.apache.logging.log4j.util.IndexedStringMap.getKeyAt, org.apache.logging.log4j.util.IndexedStringMap.getValueAt, org.apache.logging.log4j.util.StringBuilders.appendKeyDqValue
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.message.MapMessage newInstance(java.util.Map arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.asString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void formatTo(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.message.MapMessage.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean equals(java.lang.Object arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: java.lang.Object.getClass, java.lang.Object.equals
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int hashCode() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.hashCode
        // Доступ к полям: org.apache.logging.log4j.message.MapMessage.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.Throwable getThrowable() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
