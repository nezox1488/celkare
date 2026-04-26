package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/RollingFileAppender$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class RollingFileAppender$Builder extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder implements org.apache.logging.log4j.core.util.Builder {

    // ========== ПОЛЯ ==========
    private java.lang.String fileName;
    private java.lang.String filePattern;
    private boolean append;
    private boolean locking;
    private org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy policy;
    private org.apache.logging.log4j.core.appender.rolling.RolloverStrategy strategy;
    private boolean advertise;
    private java.lang.String advertiseUri;
    private boolean createOnDemand;

    // ========== МЕТОДЫ ==========

    public RollingFileAppender$Builder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.RollingFileAppender build() {
        // Байткод инструкций: 158
        // Строковые константы: "RollingFileAppender '{}': No n...", "RollingFileAppender '{}': The ...", "RollingFileAppender '{}': No f..." и еще 2
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.isBufferedIo, org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.getBufferSize, org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.getName, org.apache.logging.log4j.core.appender.RollingFileAppender.access$000, org.apache.logging.log4j.Logger.error и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.filePattern, org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.policy, org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.strategy, org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.fileName, org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getAdvertiseUri() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.advertiseUri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAdvertise() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.advertise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAppend() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCreateOnDemand() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.createOnDemand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLocking() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.locking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.appender.RollingFileAppender$Builder withAdvertise(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.advertise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingFileAppender$Builder withAdvertiseUri(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.advertiseUri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingFileAppender$Builder withAppend(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingFileAppender$Builder withFileName(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingFileAppender$Builder withCreateOnDemand(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.createOnDemand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingFileAppender$Builder withLocking(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.locking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFilePattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.filePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy getPolicy() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.policy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.rolling.RolloverStrategy getStrategy() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingFileAppender$Builder withFilePattern(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.filePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingFileAppender$Builder withPolicy(org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.policy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.RollingFileAppender$Builder withStrategy(org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.strategy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
