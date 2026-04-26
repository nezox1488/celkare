package org.apache.logging.log4j.core.jackson;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jackson/ContextDataSerializer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class ContextDataSerializer extends com.fasterxml.jackson.databind.ser.std.StdSerializer {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;
    private static final org.apache.logging.log4j.util.TriConsumer WRITE_STRING_FIELD_INTO;

    // ========== МЕТОДЫ ==========

    protected ContextDataSerializer() {
        // Байткод инструкций: 5
        // Вызовы методов: com.fasterxml.jackson.databind.ser.std.StdSerializer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void serialize(org.apache.logging.log4j.util.ReadOnlyStringMap arg0, com.fasterxml.jackson.core.JsonGenerator arg1, com.fasterxml.jackson.databind.SerializerProvider arg2) throws java.io.IOException, com.fasterxml.jackson.core.JsonGenerationException {
        // Байткод инструкций: 9
        // Вызовы методов: com.fasterxml.jackson.core.JsonGenerator.writeStartObject, org.apache.logging.log4j.util.ReadOnlyStringMap.forEach, com.fasterxml.jackson.core.JsonGenerator.writeEndObject
        // Доступ к полям: org.apache.logging.log4j.core.jackson.ContextDataSerializer.WRITE_STRING_FIELD_INTO
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void serialize(java.lang.Object arg0, com.fasterxml.jackson.core.JsonGenerator arg1, com.fasterxml.jackson.databind.SerializerProvider arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.jackson.ContextDataSerializer.serialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
