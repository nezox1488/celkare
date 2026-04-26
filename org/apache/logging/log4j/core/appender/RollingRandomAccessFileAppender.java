package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/RollingRandomAccessFileAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RollingRandomAccessFileAppender extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender {

    // ========== ПОЛЯ ==========
    private final java.lang.String fileName;
    private final java.lang.String filePattern;
    private final java.lang.Object advertisement;
    private final org.apache.logging.log4j.core.net.Advertiser advertiser;

    // ========== МЕТОДЫ ==========

    private RollingRandomAccessFileAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager arg3, java.lang.String arg4, java.lang.String arg5, boolean arg6, boolean arg7, int arg8, org.apache.logging.log4j.core.net.Advertiser arg9) {
        // Байткод инструкций: 48
        // Строковые константы: "contentType", "name"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.<init>, org.apache.logging.log4j.core.Layout.getContentFormat, java.util.HashMap.<init>, org.apache.logging.log4j.core.Layout.getContentType, java.util.Map.put
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.advertisement, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.fileName, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.filePattern, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.advertiser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.stop, org.apache.logging.log4j.core.net.Advertiser.unadvertise, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.advertiser, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.advertisement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.getManager, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.checkRollover, org.apache.logging.log4j.core.LogEvent.isEndOfBatch, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.setEndOfBatch, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFilePattern() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.filePattern
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBufferSize() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.getManager, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager.getBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender createAppender(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, org.apache.logging.log4j.core.appender.rolling.TriggeringPolicy arg6, org.apache.logging.log4j.core.appender.rolling.RolloverStrategy arg7, org.apache.logging.log4j.core.Layout arg8, org.apache.logging.log4j.core.Filter arg9, java.lang.String arg10, java.lang.String arg11, java.lang.String arg12, org.apache.logging.log4j.core.config.Configuration arg13) {
        // Байткод инструкций: 57
        // Числовые константы: 262144
        // Вызовы методов: org.apache.logging.log4j.core.util.Booleans.parseBoolean, java.lang.Boolean.parseBoolean, org.apache.logging.log4j.core.util.Integers.parseInt, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.newBuilder, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.withAdvertise и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.<init>, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$300() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    RollingRandomAccessFileAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.rolling.RollingRandomAccessFileManager arg3, java.lang.String arg4, java.lang.String arg5, boolean arg6, boolean arg7, int arg8, org.apache.logging.log4j.core.net.Advertiser arg9, org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender$1 arg10) {
        // Байткод инструкций: 13
        // Вызовы методов: org.apache.logging.log4j.core.appender.RollingRandomAccessFileAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
