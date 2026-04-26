package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/MemoryMappedFileAppender.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class MemoryMappedFileAppender extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender {

    // ========== ПОЛЯ ==========
    private static final int BIT_POSITION_1GB = 30;
    private static final int MAX_REGION_LENGTH = 1073741824;
    private static final int MIN_REGION_LENGTH = 256;
    private final java.lang.String fileName;
    private java.lang.Object advertisement;
    private final org.apache.logging.log4j.core.net.Advertiser advertiser;

    // ========== МЕТОДЫ ==========

    private MemoryMappedFileAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.MemoryMappedFileManager arg3, java.lang.String arg4, boolean arg5, boolean arg6, org.apache.logging.log4j.core.net.Advertiser arg7) {
        // Байткод инструкций: 44
        // Строковые константы: "contentType", "name"
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.<init>, org.apache.logging.log4j.core.Layout.getContentFormat, java.util.HashMap.<init>, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.getContentFormat, java.util.Map.putAll
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.advertisement, org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.fileName, org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.advertiser
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean stop(long arg0, java.util.concurrent.TimeUnit arg1) {
        // Байткод инструкций: 21
        // Вызовы методов: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.setStopping, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.stop, org.apache.logging.log4j.core.net.Advertiser.unadvertise, org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.setStopped
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.advertiser, org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.advertisement
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void append(org.apache.logging.log4j.core.LogEvent arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.getManager, org.apache.logging.log4j.core.LogEvent.isEndOfBatch, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.setEndOfBatch, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getRegionLength() {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.getManager, org.apache.logging.log4j.core.appender.MemoryMappedFileManager.getRegionLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public static org.apache.logging.log4j.core.appender.MemoryMappedFileAppender createAppender(java.lang.String arg0, java.lang.String arg1, java.lang.String arg2, java.lang.String arg3, java.lang.String arg4, java.lang.String arg5, org.apache.logging.log4j.core.Layout arg6, org.apache.logging.log4j.core.Filter arg7, java.lang.String arg8, java.lang.String arg9, org.apache.logging.log4j.core.config.Configuration arg10) {
        // Байткод инструкций: 50
        // Числовые константы: 33554432
        // Вызовы методов: org.apache.logging.log4j.core.util.Booleans.parseBoolean, java.lang.Boolean.parseBoolean, org.apache.logging.log4j.core.util.Integers.parseInt, org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.newBuilder, org.apache.logging.log4j.core.appender.MemoryMappedFileAppender$Builder.setAdvertise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.logging.log4j.core.appender.MemoryMappedFileAppender$Builder newBuilder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender$Builder.<init>, org.apache.logging.log4j.core.appender.MemoryMappedFileAppender$Builder.asBuilder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static int determineValidRegionLength(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 45
        // Строковые константы: "MemoryMappedAppender[{}] Reduc...", "MemoryMappedAppender[{}] Expan...", "MemoryMappedAppender[{}] Round..."
        // Числовые константы: 1073741824, 1073741824, 1073741824
        // Вызовы методов: java.lang.Integer.valueOf, org.apache.logging.log4j.Logger.info, org.apache.logging.log4j.core.util.Integers.ceilingNextPowerOfTwo
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static int access$000(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.determineValidRegionLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static org.apache.logging.log4j.Logger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static org.apache.logging.log4j.Logger access$200() {
        // Байткод инструкций: 2
        // Доступ к полям: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.LOGGER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    MemoryMappedFileAppender(java.lang.String arg0, org.apache.logging.log4j.core.Layout arg1, org.apache.logging.log4j.core.Filter arg2, org.apache.logging.log4j.core.appender.MemoryMappedFileManager arg3, java.lang.String arg4, boolean arg5, boolean arg6, org.apache.logging.log4j.core.net.Advertiser arg7, org.apache.logging.log4j.core.appender.MemoryMappedFileAppender$1 arg8) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.appender.MemoryMappedFileAppender.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
