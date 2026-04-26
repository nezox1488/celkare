package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/RollingRandomAccessFileAppender$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RollingRandomAccessFileAppender$Builder extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder implements org.apache.logging.log4j.core.util.Builder {

    // ========== ПОЛЯ ==========
    private java.lang.String fileName;
    private java.lang.String filePattern;
    private boolean append;
    private org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy policy;
    private org.apache.logging.log4j.core.appender.rolling.RolloverStrategy strategy;
    private boolean advertise;
    private java.lang.String advertiseURI;

    // ========== МЕТОДЫ ==========

    public RollingRandomAccessFileAppender$Builder() {
        // Байткод инструкций: 18
        // Числовые константы: 262144
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.<init>, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.withBufferSize, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.withIgnoreExceptions, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.withImmediateFlush
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender build() {
        // Байткод инструкций: 131
        // Строковые константы: "No name provided for FileAppen...", "No filename was provided for F...", "No filename pattern provided f..." и еще 1
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.getName, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.access$000, org.apache.logging.log4j.Logger.error, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.access$100, java.lang.StringBuilder.<init> и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.fileName, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.filePattern, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.policy, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.strategy, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder withFileName(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder withFilePattern(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.filePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder withAppend(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder withPolicy(org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.policy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder withStrategy(org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder withAdvertise(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.advertise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder withAdvertiseURI(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.advertiseURI
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
