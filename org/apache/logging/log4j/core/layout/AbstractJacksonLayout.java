package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/AbstractJacksonLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

abstract class AbstractJacksonLayout extends org.apache.logging.log4j.core.layout.AbstractStringLayout {

    // ========== ПОЛЯ ==========
    protected static final java.lang.String DEFAULT_EOL = "
";
    protected static final java.lang.String COMPACT_EOL = "";
    protected final java.lang.String eol;
    protected final com.fasterxml.jackson.databind.ObjectWriter objectWriter;
    protected final boolean compact;
    protected final boolean complete;

    // ========== МЕТОДЫ ==========

    protected AbstractJacksonLayout(org.apache.logging.log4j.core.config.Configuration arg0, com.fasterxml.jackson.databind.ObjectWriter arg1, java.nio.charset.Charset arg2, boolean arg3, boolean arg4, boolean arg5, org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer arg6, org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer arg7) {
        // Байткод инструкций: 27
        // Строковые константы: "", "\n"
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractJacksonLayout.objectWriter, org.apache.logging.log4j.core.layout.AbstractJacksonLayout.compact, org.apache.logging.log4j.core.layout.AbstractJacksonLayout.complete, org.apache.logging.log4j.core.layout.AbstractJacksonLayout.eol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 20
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.core.util.StringBuilderWriter.<init>, org.apache.logging.log4j.core.layout.AbstractJacksonLayout.toSerializable, org.apache.logging.log4j.core.util.StringBuilderWriter.toString, org.apache.logging.log4j.Logger.error
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractJacksonLayout.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static org.apache.logging.log4j.core.LogEvent convertMutableToLog4jEvent(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.impl.MutableLogEvent.createMemento
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void toSerializable(org.apache.logging.log4j.core.LogEvent arg0, java.io.Writer arg1) throws com.fasterxml.jackson.core.JsonGenerationException, com.fasterxml.jackson.databind.JsonMappingException, java.io.IOException {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractJacksonLayout.convertMutableToLog4jEvent, com.fasterxml.jackson.databind.ObjectWriter.writeValue, java.io.Writer.write, org.apache.logging.log4j.core.layout.AbstractJacksonLayout.markEvent
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractJacksonLayout.objectWriter, org.apache.logging.log4j.core.layout.AbstractJacksonLayout.eol
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.io.Serializable toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractJacksonLayout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
