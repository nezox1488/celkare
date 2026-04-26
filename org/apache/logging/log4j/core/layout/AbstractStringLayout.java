package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/AbstractStringLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractStringLayout extends org.apache.logging.log4j.core.layout.AbstractLayout implements org.apache.logging.log4j.core.StringLayout {

    // ========== ПОЛЯ ==========
    protected static final int DEFAULT_STRING_BUILDER_SIZE = 1024;
    protected static final int MAX_STRING_BUILDER_SIZE;
    private static final java.lang.ThreadLocal threadLocal;
    private org.apache.logging.log4j.core.layout.Encoder textEncoder;
    private transient java.nio.charset.Charset charset;
    private final java.lang.String charsetName;
    private final org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer footerSerializer;
    private final org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer headerSerializer;
    private final boolean useCustomEncoding;

    // ========== МЕТОДЫ ==========

    protected static java.lang.StringBuilder getStringBuilder() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.StringBuilder.<init>, java.lang.ThreadLocal.set, org.apache.logging.log4j.core.layout.AbstractStringLayout.trimToMaxSize, java.lang.StringBuilder.setLength
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.threadLocal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean isPreJava8() {
        // Байткод инструкций: 26
        // Строковые константы: "java.version", "\."
        // Вызовы методов: java.lang.System.getProperty, java.lang.String.split, java.lang.Integer.parseInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static int size(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.util.PropertiesUtil.getProperties, org.apache.logging.log4j.util.PropertiesUtil.getIntegerProperty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected static void trimToMaxSize(java.lang.StringBuilder arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.lang.StringBuilder.length, java.lang.StringBuilder.setLength, java.lang.StringBuilder.trimToSize
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.MAX_STRING_BUILDER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractStringLayout(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractStringLayout(java.nio.charset.Charset arg0, byte[] arg1, byte[] arg2) {
        // Байткод инструкций: 57
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractLayout.<init>, java.nio.charset.Charset.name, org.apache.logging.log4j.core.layout.AbstractStringLayout.isPreJava8, java.nio.charset.Charset.equals, org.apache.logging.log4j.core.layout.StringBuilderEncoder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.headerSerializer, org.apache.logging.log4j.core.layout.AbstractStringLayout.footerSerializer, java.nio.charset.StandardCharsets.UTF_8, org.apache.logging.log4j.core.layout.AbstractStringLayout.charset, org.apache.logging.log4j.core.layout.AbstractStringLayout.charsetName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected AbstractStringLayout(org.apache.logging.log4j.core.config.Configuration arg0, java.nio.charset.Charset arg1, org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer arg2, org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer arg3) {
        // Байткод инструкций: 57
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractLayout.<init>, java.nio.charset.Charset.name, org.apache.logging.log4j.core.layout.AbstractStringLayout.isPreJava8, java.nio.charset.Charset.equals, org.apache.logging.log4j.core.layout.StringBuilderEncoder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.headerSerializer, org.apache.logging.log4j.core.layout.AbstractStringLayout.footerSerializer, java.nio.charset.StandardCharsets.UTF_8, org.apache.logging.log4j.core.layout.AbstractStringLayout.charset, org.apache.logging.log4j.core.layout.AbstractStringLayout.charsetName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected byte[] getBytes(java.lang.String arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: org.apache.logging.log4j.core.util.StringEncoder.encodeSingleByteChars, java.lang.String.getBytes
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.useCustomEncoding, org.apache.logging.log4j.core.layout.AbstractStringLayout.charsetName, org.apache.logging.log4j.core.layout.AbstractStringLayout.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.nio.charset.Charset getCharset() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContentType() {
        // Байткод инструкций: 2
        // Строковые константы: "text/plain"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getFooter() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractLayout.getFooter, org.apache.logging.log4j.core.layout.AbstractStringLayout.serializeToBytes
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.footerSerializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer getFooterSerializer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.footerSerializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getHeader() {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractLayout.getHeader, org.apache.logging.log4j.core.layout.AbstractStringLayout.serializeToBytes
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.headerSerializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer getHeaderSerializer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.headerSerializer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private org.apache.logging.log4j.core.impl.DefaultLogEventFactory getLogEventFactory() {
        // Байткод инструкций: 2
        // Вызовы методов: org.apache.logging.log4j.core.impl.DefaultLogEventFactory.getInstance
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected org.apache.logging.log4j.core.layout.Encoder getStringBuilderEncoder() {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.getCharset, org.apache.logging.log4j.core.layout.StringBuilderEncoder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractStringLayout.textEncoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected byte[] serializeToBytes(org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer arg0, byte[] arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.serializeToString, org.apache.logging.log4j.core.layout.AbstractStringLayout.getCharset, org.apache.logging.log4j.core.util.StringEncoder.toBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected java.lang.String serializeToString(org.apache.logging.log4j.core.layout.AbstractStringLayout$Serializer arg0) {
        // Байткод инструкций: 26
        // Строковые константы: ""
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.getConfiguration, org.apache.logging.log4j.core.config.Configuration.getRootLogger, org.apache.logging.log4j.core.layout.AbstractStringLayout.getLogEventFactory, org.apache.logging.log4j.core.config.LoggerConfig.getName, org.apache.logging.log4j.core.config.LoggerConfig.getLevel
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] toByteArray(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.toSerializable, org.apache.logging.log4j.core.layout.AbstractStringLayout.getBytes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
