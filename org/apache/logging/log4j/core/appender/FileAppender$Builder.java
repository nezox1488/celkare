package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/FileAppender$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class FileAppender$Builder extends org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder implements org.apache.logging.log4j.core.util.Builder {

    // ========== ПОЛЯ ==========
    private java.lang.String fileName;
    private boolean append;
    private boolean locking;
    private boolean advertise;
    private java.lang.String advertiseUri;
    private boolean createOnDemand;

    // ========== МЕТОДЫ ==========

    public FileAppender$Builder() {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.appender.FileAppender build() {
        // Байткод инструкций: 92
        // Строковые константы: "Locking and buffering are mutu...", "The bufferSize is set to {} bu..."
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender$Builder.isBufferedIo, org.apache.logging.log4j.core.appender.FileAppender$Builder.getBufferSize, org.apache.logging.log4j.core.appender.FileAppender.access$000, org.apache.logging.log4j.Logger.warn, org.apache.logging.log4j.core.appender.FileAppender.access$100 и другие...
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.locking, org.apache.logging.log4j.core.appender.FileAppender$Builder.fileName, org.apache.logging.log4j.core.appender.FileAppender$Builder.append, org.apache.logging.log4j.core.appender.FileAppender$Builder.createOnDemand, org.apache.logging.log4j.core.appender.FileAppender$Builder.advertiseUri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getAdvertiseUri() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.advertiseUri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getFileName() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isAdvertise() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.advertise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isAppend() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isCreateOnDemand() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.createOnDemand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isLocking() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.locking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.appender.FileAppender$Builder withAdvertise(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.advertise
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.FileAppender$Builder withAdvertiseUri(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.advertiseUri
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.FileAppender$Builder withAppend(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.append
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.FileAppender$Builder withFileName(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.fileName
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.FileAppender$Builder withCreateOnDemand(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.createOnDemand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.FileAppender$Builder withLocking(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.FileAppender$Builder.locking
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object build() {
        // Байткод инструкций: 3
        // Вызовы методов: org.apache.logging.log4j.core.appender.FileAppender$Builder.build
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
