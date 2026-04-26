package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/RollingFileAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RollingFileAppender extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PLUGIN_NAME = "RollingFile";
    private static final int DEFAULT_BUFFER_SIZE = 8192;
    private final java.lang.String fileName;
    private final java.lang.String filePattern;
    private java.lang.Object advertisement;
    private final org.apache.logging.log4j.core.net.Advertiser advertiser;

    // ========== МЕТОДЫ ==========

    private RollingFileAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg3, java.lang.String arg4, java.lang.String arg5, boolean arg6, boolean arg7, org.apache.logging.log4j.core.net.Advertiser arg8) {
        // Байткод инструкций: 43
        // Строковые константы: "contentType", "name"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.<init>, org.apache.logging.log4j.core.Layout.getContentFormat, java.util.HashMap.<init>, org.apache.logging.log4j.core.Layout.getContentType, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender.advertisement, org.apache.logging.log4j.core.appender.RollingFileAppender.fileName, org.apache.logging.log4j.core.appender.RollingFileAppender.filePattern, org.apache.logging.log4j.core.appender.RollingFileAppender.advertiser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.stop, org.apache.logging.log4j.core.net.Advertiser.unadvertise, org.apache.logging.log4j.core.appender.RollingFileAppender.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender.advertiser, org.apache.logging.log4j.core.appender.RollingFileAppender.advertisement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender.getManager, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.checkRollover, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFilePattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender.filePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy getTriggeringPolicy() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender.getManager, org.apache.logging.log4j.core.appender.rolling.RollingFileManager.getTriggeringPolicy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.RollingFileAppender createAppender(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6, org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg7, org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg8, org.apache.logging.log4j.core.Layout arg9, org.apache.logging.log4j.core.Filter arg10, java.lang.String arg11, java.lang.String arg12, java.lang.String arg13, org.apache.logging.log4j.core.config.Configuration arg14) {
        // Байткод инструкций: 58
        // Вызовы методов: org.apache.logging.log4j.core.util.Integers.parseInt, org.apache.logging.log4j.core.appender.RollingFileAppender.newBuilder, java.lang.Boolean.parseBoolean, org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.withAdvertise, org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.withAdvertiseUri и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.RollingFileAppender$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.<init>, org.apache.logging.log4j.core.appender.RollingFileAppender$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$400() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    RollingFileAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.rolling.RollingFileManager arg3, java.lang.String arg4, java.lang.String arg5, boolean arg6, boolean arg7, org.apache.logging.log4j.core.net.Advertiser arg8, org.apache.logging.log4j.core.appender.RollingFileAppender$1 arg9) {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingFileAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
