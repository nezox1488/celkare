package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/GelfLayout$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class GelfLayout$Builder extends org.apache.logging.log4j.core.layout.AbstractStringLayout$Builder implements org.apache.logging.log4j.core.util.Builder {

    // ========== ПОЛЯ ==========
    private java.lang.String host;
    private org.apache.logging.log4j.core.util.KeyValuePair[] additionalFields;
    private org.apache.logging.log4j.core.layout.GelfLayout$CompressionType compressionType;
    private int compressionThreshold;
    private boolean includeStacktrace;
    private boolean includeThreadContext;

    // ========== МЕТОДЫ ==========

    public GelfLayout$Builder() {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractStringLayout$Builder.<init>, org.apache.logging.log4j.core.layout.GelfLayout$Builder.setCharset
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$CompressionType.GZIP, org.apache.logging.log4j.core.layout.GelfLayout$Builder.compressionType, org.apache.logging.log4j.core.layout.GelfLayout$Builder.compressionThreshold, org.apache.logging.log4j.core.layout.GelfLayout$Builder.includeStacktrace, org.apache.logging.log4j.core.layout.GelfLayout$Builder.includeThreadContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.layout.GelfLayout build() {
        // Байткод инструкций: 19
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout$Builder.getConfiguration, org.apache.logging.log4j.core.layout.GelfLayout.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.host, org.apache.logging.log4j.core.layout.GelfLayout$Builder.additionalFields, org.apache.logging.log4j.core.layout.GelfLayout$Builder.compressionType, org.apache.logging.log4j.core.layout.GelfLayout$Builder.compressionThreshold, org.apache.logging.log4j.core.layout.GelfLayout$Builder.includeStacktrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getHost() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.GelfLayout$CompressionType getCompressionType() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.compressionType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getCompressionThreshold() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.compressionThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isIncludeStacktrace() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.includeStacktrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isIncludeThreadContext() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.includeThreadContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.util.KeyValuePair[] getAdditionalFields() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.additionalFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.GelfLayout$Builder setHost(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.host
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.GelfLayout$Builder setCompressionType(org.apache.logging.log4j.core.layout.GelfLayout$CompressionType arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.compressionType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.GelfLayout$Builder setCompressionThreshold(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.compressionThreshold
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.GelfLayout$Builder setIncludeStacktrace(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.includeStacktrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.GelfLayout$Builder setIncludeThreadContext(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.includeThreadContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.layout.GelfLayout$Builder setAdditionalFields(org.apache.logging.log4j.core.util.KeyValuePair[] arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.layout.GelfLayout$Builder.additionalFields
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.layout.GelfLayout$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
