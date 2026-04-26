package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/FileAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class FileAppender extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender {

    // ========== ПОЛЯ ==========
    public static final java.lang.String PLUGIN_NAME = "File";
    private static final int DEFAULT_BUFFER_SIZE = 8192;
    private final java.lang.String fileName;
    private final org.apache.logging.log4j.core.net.Advertiser advertiser;
    private final java.lang.Object advertisement;

    // ========== МЕТОДЫ ==========

    public static org.apache.logging.log4j.core.appender.FileAppender createAppender(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, java.lang.String arg6, java.lang.String arg7, org.apache.logging.log4j.core.Layout arg8, org.apache.logging.log4j.core.Filter arg9, java.lang.String arg10, java.lang.String arg11, org.apache.logging.log4j.core.config.Configuration arg12) {
        // Байткод инструкций: 49
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender.newBuilder, java.lang.Boolean.parseBoolean, org.apache.logging.log4j.core.appender.FileAppender$Builder.withAdvertise, org.apache.logging.log4j.core.appender.FileAppender$Builder.withAdvertiseUri, org.apache.logging.log4j.core.util.Booleans.parseBoolean
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.FileAppender$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender$Builder.<init>, org.apache.logging.log4j.core.appender.FileAppender$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private FileAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.FileManager arg3, java.lang.String arg4, boolean arg5, boolean arg6, org.apache.logging.log4j.core.net.Advertiser arg7) {
        // Байткод инструкций: 49
        // Строковые константы: "contentType", "name"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.<init>, org.apache.logging.log4j.core.Layout.getContentFormat, java.util.HashMap.<init>, org.apache.logging.log4j.core.appender.FileManager.getContentFormat, java.util.Map.putAll
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender.advertisement, org.apache.logging.log4j.core.appender.FileAppender.fileName, org.apache.logging.log4j.core.appender.FileAppender.advertiser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.stop, org.apache.logging.log4j.core.net.Advertiser.unadvertise, org.apache.logging.log4j.core.appender.FileAppender.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender.advertiser, org.apache.logging.log4j.core.appender.FileAppender.advertisement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    FileAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.FileManager arg3, java.lang.String arg4, boolean arg5, boolean arg6, org.apache.logging.log4j.core.net.Advertiser arg7, org.apache.logging.log4j.core.appender.FileAppender$1 arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
