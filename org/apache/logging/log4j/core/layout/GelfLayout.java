package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/GelfLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class GelfLayout extends org.apache.logging.log4j.core.layout.AbstractStringLayout {

    // ========== ПОЛЯ ==========
    private static final char field99 = 44;
    private static final int COMPRESSION_THRESHOLD = 1024;
    private static final char field203 = 34;
    private static final java.lang.String QC = "",";
    private static final java.lang.String QU = ""_";
    private final org.apache.logging.log4j.core.util.KeyValuePair[] additionalFields;
    private final int compressionThreshold;
    private final org.apache.logging.log4j.core.layout.GelfLayout$CompressionType compressionType;
    private final java.lang.String host;
    private final boolean includeStacktrace;
    private final boolean includeThreadContext;
    private static final org.apache.logging.log4j.util.TriConsumer WRITE_KEY_VALUES_INTO;
    private static final java.lang.ThreadLocal messageStringBuilder;
    private static final java.lang.ThreadLocal timestampStringBuilder;

    // ========== МЕТОДЫ ==========

    public GelfLayout(java.lang.String arg0, org.apache.logging.log4j.core.util.KeyValuePair[] arg1, org.apache.logging.log4j.core.layout.GelfLayout$CompressionType arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private GelfLayout(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String arg1, org.apache.logging.log4j.core.util.KeyValuePair[] arg2, org.apache.logging.log4j.core.layout.GelfLayout$CompressionType arg3, int arg4, boolean arg5, boolean arg6) {
        // Байткод инструкций: 69
        // Строковые константы: "configuration needs to be set ..."
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.<init>, org.apache.logging.log4j.core.util.NetUtils.getLocalHostname, org.apache.logging.log4j.core.util.KeyValuePair.getValue, org.apache.logging.log4j.core.layout.GelfLayout.valueNeedsLookup, java.lang.IllegalArgumentException.<init> и другие...
        // Доступ к полям: java.nio.charset.StandardCharsets.UTF_8, org.apache.logging.log4j.core.layout.GelfLayout.host, org.apache.logging.log4j.core.layout.GelfLayout.additionalFields, org.apache.logging.log4j.core.layout.GelfLayout.compressionType, org.apache.logging.log4j.core.layout.GelfLayout.compressionThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.logging.log4j.core.layout.GelfLayout createLayout(java.lang.String arg0, org.apache.logging.log4j.core.util.KeyValuePair[] arg1, org.apache.logging.log4j.core.layout.GelfLayout$CompressionType arg2, int arg3, boolean arg4) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.layout.GelfLayout$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout$Builder.<init>, org.apache.logging.log4j.core.layout.GelfLayout$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptyMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getContentType() {
        // Байткод инструкций: 10
        // Строковые константы: "application/json; charset="
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.apache.logging.log4j.core.layout.GelfLayout.getCharset, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] toByteArray(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout.getStringBuilder, org.apache.logging.log4j.core.layout.GelfLayout.toText, java.lang.StringBuilder.toString, org.apache.logging.log4j.core.layout.GelfLayout.getBytes, org.apache.logging.log4j.core.layout.GelfLayout.compress
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout.compressionType, org.apache.logging.log4j.core.layout.GelfLayout$CompressionType.OFF, org.apache.logging.log4j.core.layout.GelfLayout.compressionThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void encode(org.apache.logging.log4j.core.LogEvent arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout.encode, org.apache.logging.log4j.core.layout.GelfLayout.getStringBuilder, org.apache.logging.log4j.core.layout.GelfLayout.toText, org.apache.logging.log4j.core.layout.GelfLayout.getStringBuilderEncoder, org.apache.logging.log4j.core.layout.Encoder.encode
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout.compressionType, org.apache.logging.log4j.core.layout.GelfLayout$CompressionType.OFF
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private byte[] compress(byte[] arg0) {
        // Байткод инструкций: 111
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, org.apache.logging.log4j.core.layout.GelfLayout$CompressionType.createDeflaterOutputStream, java.util.zip.DeflaterOutputStream.close, java.lang.Throwable.addSuppressed, java.util.zip.DeflaterOutputStream.write и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout.compressionThreshold, org.apache.logging.log4j.core.layout.GelfLayout.compressionType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout.getStringBuilder, org.apache.logging.log4j.core.layout.GelfLayout.toText, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.StringBuilder toText(org.apache.logging.log4j.core.LogEvent arg0, java.lang.StringBuilder arg1, boolean arg2) {
        // Байткод инструкций: 234
        // Строковые константы: ""version":"1.1",", ""host":"", ""," и еще 12
        // Вызовы методов: java.lang.StringBuilder.append, org.apache.logging.log4j.core.layout.GelfLayout.toNullSafeString, org.apache.logging.log4j.core.util.JsonUtils.quoteAsString, org.apache.logging.log4j.core.LogEvent.getTimeMillis, org.apache.logging.log4j.core.layout.GelfLayout.formatTimestamp и другие...
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout.host, org.apache.logging.log4j.core.layout.GelfLayout.additionalFields, org.apache.logging.log4j.core.layout.GelfLayout.includeThreadContext, org.apache.logging.log4j.core.layout.GelfLayout.WRITE_KEY_VALUES_INTO, org.apache.logging.log4j.core.layout.GelfLayout.includeStacktrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean valueNeedsLookup(java.lang.String arg0) {
        // Байткод инструкций: 12
        // Строковые константы: "${"
        // Вызовы методов: java.lang.String.contains
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.lang.StringBuilder getMessageStringBuilder() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.StringBuilder.<init>, java.lang.ThreadLocal.set, java.lang.StringBuilder.setLength
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout.messageStringBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.CharSequence toNullSafeString(java.lang.CharSequence arg0) {
        // Байткод инструкций: 8
        // Строковые константы: ""
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.CharSequence formatTimestamp(long arg0) {
        // Байткод инструкций: 23
        // Строковые константы: "0"
        // Числовые константы: 1000
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout.getTimestampStringBuilder, java.lang.StringBuilder.append, java.lang.StringBuilder.length, java.lang.StringBuilder.insert
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.StringBuilder getTimestampStringBuilder() {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.ThreadLocal.get, java.lang.StringBuilder.<init>, java.lang.ThreadLocal.set, java.lang.StringBuilder.setLength
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout.timestampStringBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private int formatLevel(org.apache.logging.log4j.Level arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.net.Severity.getSeverity, org.apache.logging.log4j.core.net.Severity.getCode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static java.lang.CharSequence formatThrowable(java.lang.Throwable arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.io.StringWriter.<init>, java.io.PrintWriter.<init>, java.lang.Throwable.printStackTrace, java.io.PrintWriter.flush, java.io.StringWriter.getBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.Serializable toSerializable(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout.toSerializable
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void encode(java.lang.Object arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    GelfLayout(org.apache.logging.log4j.core.config.Configuration arg0, java.lang.String arg1, org.apache.logging.log4j.core.util.KeyValuePair[] arg2, org.apache.logging.log4j.core.layout.GelfLayout$CompressionType arg3, int arg4, boolean arg5, boolean arg6, org.apache.logging.log4j.core.layout.GelfLayout$1 arg7) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static java.lang.CharSequence access$200(java.lang.CharSequence arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout.toNullSafeString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
