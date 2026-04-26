package org.apache.logging.log4j.core.appender;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/appender/AbstractOutputStreamAppender$Builder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractOutputStreamAppender$Builder extends org.apache.logging.log4j.core.appender.AbstractAppender$Builder {

    // ========== ПОЛЯ ==========
    private boolean bufferedIo;
    private int bufferSize;
    private boolean immediateFlush;

    // ========== МЕТОДЫ ==========

    public AbstractOutputStreamAppender$Builder() {
        // Байткод инструкций: 12
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractAppender$Builder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.bufferedIo, org.apache.logging.log4j.core.util.Constants.ENCODER_BYTE_BUFFER_SIZE, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.bufferSize, org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.immediateFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getBufferSize() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.bufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean isBufferedIo() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.bufferedIo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isImmediateFlush() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.immediateFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder withImmediateFlush(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.immediateFlush
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder withBufferedIo(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.bufferedIo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder withBufferSize(int arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.asBuilder
        // Доступ к полям: org.apache.logging.log4j.core.appender.AbstractOutputStreamAppender$Builder.bufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
