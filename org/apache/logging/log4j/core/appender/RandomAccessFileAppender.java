package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/RandomAccessFileAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class RandomAccessFileAppender extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender {

    // ========== ПОЛЯ ==========
    private final java.lang.String fileName;
    private java.lang.Object advertisement;
    private final org.apache.logging.log4j.core.net.Advertiser advertiser;

    // ========== МЕТОДЫ ==========

    private RandomAccessFileAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.RandomAccessFileManager arg3, java.lang.String arg4, boolean arg5, boolean arg6, org.apache.logging.log4j.core.net.Advertiser arg7) {
        // Байткод инструкций: 44
        // Строковые константы: "contentType", "name"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.<init>, org.apache.logging.log4j.core.Layout.getContentFormat, java.util.HashMap.<init>, org.apache.logging.log4j.core.appender.RandomAccessFileManager.getContentFormat, java.util.Map.putAll
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileAppender.advertisement, org.apache.logging.log4j.core.appender.RandomAccessFileAppender.fileName, org.apache.logging.log4j.core.appender.RandomAccessFileAppender.advertiser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.appender.RandomAccessFileAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.stop, org.apache.logging.log4j.core.net.Advertiser.unadvertise, org.apache.logging.log4j.core.appender.RandomAccessFileAppender.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileAppender.advertiser, org.apache.logging.log4j.core.appender.RandomAccessFileAppender.advertisement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.appender.RandomAccessFileAppender.getManager, org.apache.logging.log4j.core.LogEvent.isEndOfBatch, org.apache.logging.log4j.core.appender.RandomAccessFileManager.setEndOfBatch, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileAppender.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getBufferSize() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.RandomAccessFileAppender.getManager, org.apache.logging.log4j.core.appender.RandomAccessFileManager.getBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static org.apache.logging.log4j.core.appender.RandomAccessFileAppender createAppender(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, org.apache.logging.log4j.core.Layout arg6, org.apache.logging.log4j.core.Filter arg7, java.lang.String arg8, java.lang.String arg9, org.apache.logging.log4j.core.config.Configuration arg10) {
        // Байткод инструкций: 51
        // Числовые константы: 262144
        // Вызовы методов: org.apache.logging.log4j.core.util.Booleans.parseBoolean, java.lang.Boolean.parseBoolean, org.apache.logging.log4j.core.util.Integers.parseInt, org.apache.logging.log4j.core.appender.RandomAccessFileAppender.newBuilder, org.apache.logging.log4j.core.appender.RandomAccessFileAppender$Builder.setAdvertise и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.RandomAccessFileAppender$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.RandomAccessFileAppender$Builder.<init>, org.apache.logging.log4j.core.appender.RandomAccessFileAppender$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$000() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.RandomAccessFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    RandomAccessFileAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.RandomAccessFileManager arg3, java.lang.String arg4, boolean arg5, boolean arg6, org.apache.logging.log4j.core.net.Advertiser arg7, org.apache.logging.log4j.core.appender.RandomAccessFileAppender$1 arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.appender.RandomAccessFileAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
