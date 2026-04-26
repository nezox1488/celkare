package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/LoggerFields.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class LoggerFields {

    // ========== ПОЛЯ ==========
    private final java.util.Map map;
    private final java.lang.String sdId;
    private final java.lang.String enterpriseId;
    private final boolean discardIfAllFieldsAreEmpty;

    // ========== МЕТОДЫ ==========

    private LoggerFields(java.util.Map arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 16
        // Вызовы методов: java.lang.Object.<init>, java.util.Collections.unmodifiableMap
        // Доступ к полям: org.apache.logging.log4j.core.layout.LoggerFields.sdId, org.apache.logging.log4j.core.layout.LoggerFields.enterpriseId, org.apache.logging.log4j.core.layout.LoggerFields.map, org.apache.logging.log4j.core.layout.LoggerFields.discardIfAllFieldsAreEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Map getMap() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.LoggerFields.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: org.apache.logging.log4j.core.layout.LoggerFields.map
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.LoggerFields createLoggerFields(org.apache.logging.log4j.core.util.KeyValuePair[] arg0, java.lang.String arg1, java.lang.String arg2, boolean arg3) {
        // Байткод инструкций: 37
        // Вызовы методов: java.util.HashMap.<init>, org.apache.logging.log4j.core.util.KeyValuePair.getKey, org.apache.logging.log4j.core.util.KeyValuePair.getValue, java.util.Map.put, org.apache.logging.log4j.core.layout.LoggerFields.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.StructuredDataId getSdId() {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Integer.parseInt, org.apache.logging.log4j.message.StructuredDataId.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.LoggerFields.enterpriseId, org.apache.logging.log4j.core.layout.LoggerFields.sdId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean getDiscardIfAllFieldsAreEmpty() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.LoggerFields.discardIfAllFieldsAreEmpty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
