package org.apache.logging.log4j.core.jackson;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/jackson/MessageSerializer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

final class MessageSerializer extends com.fasterxml.jackson.databind.ser.std.StdScalarSerializer {

    // ========== ПОЛЯ ==========
    private static final long serialVersionUID = 1;

    // ========== МЕТОДЫ ==========

    MessageSerializer() {
        // Байткод инструкций: 4
        // Вызовы методов: com.fasterxml.jackson.databind.ser.std.StdScalarSerializer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void serialize(org.apache.logging.log4j.message.Message arg0, com.fasterxml.jackson.core.JsonGenerator arg1, com.fasterxml.jackson.databind.SerializerProvider arg2) throws java.io.IOException, com.fasterxml.jackson.core.JsonGenerationException {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.message.Message.getFormattedMessage, com.fasterxml.jackson.core.JsonGenerator.writeString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void serialize(java.lang.Object arg0, com.fasterxml.jackson.core.JsonGenerator arg1, com.fasterxml.jackson.databind.SerializerProvider arg2) throws java.io.IOException {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.jackson.MessageSerializer.serialize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
