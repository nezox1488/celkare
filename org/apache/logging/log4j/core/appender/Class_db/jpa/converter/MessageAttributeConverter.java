package org.apache.logging.log4j.core.appender.db.jpa.converter;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/db/jpa/converter/MessageAttributeConverter.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class MessageAttributeConverter implements javax.persistence.AttributeConverter {

    // ========== ПОЛЯ ==========
    private static final org.apache.logging.log4j.status.StatusLogger LOGGER;

    // ========== МЕТОДЫ ==========

    public MessageAttributeConverter() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String convertToDatabaseColumn(org.apache.logging.log4j.message.Message arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.message.Message.getFormattedMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.message.Message convertToEntityAttribute(java.lang.String arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.util.Strings.isEmpty, org.apache.logging.log4j.status.StatusLogger.getMessageFactory, org.apache.logging.log4j.message.MessageFactory.newMessage
        // Доступ к полям: org.apache.logging.log4j.core.appender.db.jpa.converter.MessageAttributeConverter.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToEntityAttribute(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.MessageAttributeConverter.convertToEntityAttribute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object convertToDatabaseColumn(java.lang.Object arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.db.jpa.converter.MessageAttributeConverter.convertToDatabaseColumn
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
