package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/AbstractLayout.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract class AbstractLayout implements org.apache.logging.log4j.core.Layout {

    // ========== ПОЛЯ ==========
    protected static final org.apache.logging.log4j.Logger LOGGER;
    protected final org.apache.logging.log4j.core.config.Configuration configuration;
    protected long eventCount;
    protected final byte[] footer;
    protected final byte[] header;

    // ========== МЕТОДЫ ==========

    public AbstractLayout(byte[] arg0, byte[] arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractLayout.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public AbstractLayout(org.apache.logging.log4j.core.config.Configuration arg0, byte[] arg1, byte[] arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractLayout.configuration, org.apache.logging.log4j.core.layout.AbstractLayout.header, org.apache.logging.log4j.core.layout.AbstractLayout.footer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.apache.logging.log4j.core.config.Configuration getConfiguration() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractLayout.configuration
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getContentFormat() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.HashMap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getFooter() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractLayout.footer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getHeader() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractLayout.header
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void markEvent() {
        // Байткод инструкций: 7
        // Доступ к полям: org.apache.logging.log4j.core.layout.AbstractLayout.eventCount
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encode(org.apache.logging.log4j.core.LogEvent arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractLayout.toByteArray, org.apache.logging.log4j.core.layout.AbstractLayout.writeTo
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void writeTo(byte[] arg0, int arg1, int arg2, org.apache.logging.log4j.core.layout.ByteBufferDestination arg3) {
        // Байткод инструкций: 54
        // Вызовы методов: org.apache.logging.log4j.core.layout.ByteBufferDestination.getByteBuffer, java.nio.ByteBuffer.remaining, org.apache.logging.log4j.core.layout.ByteBufferDestination.drain, java.lang.Math.min, java.nio.ByteBuffer.put и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encode(java.lang.Object arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.AbstractLayout.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
