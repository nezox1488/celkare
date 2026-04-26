package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/PatternLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class PatternLayout extends org.apache.logging.log4j.core.layout.AbstractStringLayout {

    // ========== ПОЛЯ ==========
    public static final java.lang.String DEFAULT_CONVERSION_PATTERN = "%m%n";
    public static final java.lang.String TTCC_CONVERSION_PATTERN = "%r [%t] %p %c %notEmpty{%x }- %m%n";
    public static final java.lang.String SIMPLE_CONVERSION_PATTERN = "%d [%t] %p %c - %m%n";
    public static final java.lang.String KEY = "Converter";
    private final java.lang.String conversionPattern;
    private final org.apache.logging.log4j.core.layout.PatternSelector patternSelector;
    private final org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer eventSerializer;

    // ========== МЕТОДЫ ==========

    private PatternLayout(org.apache.logging.log4j.core.config.Configuration arg0, org.apache.logging.log4j.core.pattern.RegexReplacement arg1, java.lang.String arg2, org.apache.logging.log4j.core.layout.PatternSelector arg3, java.nio.charset.Charset arg4, boolean arg5, boolean arg6, boolean arg7, java.lang.String arg8, java.lang.String arg9) {
        // Байткод инструкций: 63
        // Строковые константы: "%m%n"
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.newSerializerBuilder, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setConfiguration, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setReplace, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setPatternSelector, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setAlwaysWriteExceptions и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout.conversionPattern, org.apache.logging.log4j.core.layout.PatternLayout.patternSelector, org.apache.logging.log4j.core.layout.PatternLayout.eventSerializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder newSerializerBuilder() {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer createSerializer(org.apache.logging.log4j.core.config.Configuration arg0, org.apache.logging.log4j.core.pattern.RegexReplacement arg1, java.lang.String arg2, java.lang.String arg3, org.apache.logging.log4j.core.layout.PatternSelector arg4, boolean arg5, boolean arg6) {
        // Байткод инструкций: 33
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.newSerializerBuilder, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setAlwaysWriteExceptions, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setConfiguration, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setDefaultPattern, org.apache.logging.log4j.core.layout.PatternLayout$SerializerBuilder.setNoConsoleNoAnsi
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getConversionPattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout.conversionPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 22
        // Строковые константы: "structured", "false", "formatType" и еще 2
        // Вызовы методов: java.util.HashMap.<init>, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout.conversionPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer.toSerializable
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout.eventSerializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void encode(org.apache.logging.log4j.core.LogEvent arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.encode, org.apache.logging.log4j.core.layout.PatternLayout.getStringBuilder, org.apache.logging.log4j.core.layout.PatternLayout.toText, org.apache.logging.log4j.core.layout.PatternLayout.getStringBuilderEncoder, org.apache.logging.log4j.core.layout.Encoder.encode
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout.eventSerializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.StringBuilder toText(org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer2 arg0, org.apache.logging.log4j.core.LogEvent arg1, java.lang.StringBuilder arg2) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer2.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.pattern.PatternParser createPatternParser(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 36
        // Строковые константы: "Converter", "Converter", "Converter" и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.pattern.PatternParser.<init>, org.apache.logging.log4j.core.config.Configuration.getComponent, org.apache.logging.log4j.core.config.Configuration.addComponent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.toString
        // Доступ к полям: org.apache.logging.log4j.core.layout.PatternLayout.patternSelector, org.apache.logging.log4j.core.layout.PatternLayout.conversionPattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.PatternLayout createLayout(java.lang.String arg0, org.apache.logging.log4j.core.layout.PatternSelector arg1, org.apache.logging.log4j.core.config.Configuration arg2, org.apache.logging.log4j.core.pattern.RegexReplacement arg3, java.nio.charset.Charset arg4, boolean arg5, boolean arg6, java.lang.String arg7, java.lang.String arg8) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.newBuilder, org.apache.logging.log4j.core.layout.PatternLayout$Builder.withPattern, org.apache.logging.log4j.core.layout.PatternLayout$Builder.withPatternSelector, org.apache.logging.log4j.core.layout.PatternLayout$Builder.withConfiguration, org.apache.logging.log4j.core.layout.PatternLayout$Builder.withRegexReplacement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.PatternLayout createDefaultLayout() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.newBuilder, org.apache.logging.log4j.core.layout.PatternLayout$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.PatternLayout createDefaultLayout(org.apache.logging.log4j.core.config.Configuration arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.newBuilder, org.apache.logging.log4j.core.layout.PatternLayout$Builder.withConfiguration, org.apache.logging.log4j.core.layout.PatternLayout$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.PatternLayout$Builder newBuilder() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout$Builder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Serializable toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void encode(java.lang.Object arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    PatternLayout(org.apache.logging.log4j.core.config.Configuration arg0, org.apache.logging.log4j.core.pattern.RegexReplacement arg1, java.lang.String arg2, org.apache.logging.log4j.core.layout.PatternSelector arg3, java.nio.charset.Charset arg4, boolean arg5, boolean arg6, boolean arg7, java.lang.String arg8, java.lang.String arg9, org.apache.logging.log4j.core.layout.PatternLayout$1 arg10) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.layout.PatternLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
