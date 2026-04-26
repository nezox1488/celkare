package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/LockingStringBuilderEncoder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class LockingStringBuilderEncoder implements org.apache.logging.log4j.core.layout.Encoder {

    // ========== ПОЛЯ ==========
    private final java.nio.charset.Charset charset;
    private final java.nio.charset.CharsetEncoder charsetEncoder;
    private final java.nio.CharBuffer cachedCharBuffer;

    // ========== МЕТОДЫ ==========

    public LockingStringBuilderEncoder(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.apache.logging.log4j.core.layout.LockingStringBuilderEncoder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.ENCODER_CHAR_BUFFER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LockingStringBuilderEncoder(java.nio.charset.Charset arg0, int arg1) {
        // Байткод инструкций: 22
        // Строковые константы: "charset"
        // Вызовы методов: java.lang.Object.<init>, java.util.Objects.requireNonNull, java.nio.charset.Charset.newEncoder, java.nio.charset.CharsetEncoder.onMalformedInput, java.nio.charset.CharsetEncoder.onUnmappableCharacter
        // Доступ к полям: org.apache.logging.log4j.core.layout.LockingStringBuilderEncoder.charset, java.nio.charset.CodingErrorAction.REPLACE, org.apache.logging.log4j.core.layout.LockingStringBuilderEncoder.charsetEncoder, org.apache.logging.log4j.core.layout.LockingStringBuilderEncoder.cachedCharBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.nio.CharBuffer getCharBuffer() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.logging.log4j.core.layout.LockingStringBuilderEncoder.cachedCharBuffer
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void encode(java.lang.StringBuilder arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 42
        // Вызовы методов: org.apache.logging.log4j.core.layout.ByteBufferDestination.getByteBuffer, org.apache.logging.log4j.core.layout.TextEncoderHelper.encodeText, org.apache.logging.log4j.core.layout.LockingStringBuilderEncoder.logEncodeTextException, org.apache.logging.log4j.core.layout.TextEncoderHelper.encodeTextFallBack
        // Доступ к полям: org.apache.logging.log4j.core.layout.LockingStringBuilderEncoder.charsetEncoder, org.apache.logging.log4j.core.layout.LockingStringBuilderEncoder.cachedCharBuffer, org.apache.logging.log4j.core.layout.LockingStringBuilderEncoder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void logEncodeTextException(java.lang.Exception arg0, java.lang.StringBuilder arg1, org.apache.logging.log4j.core.layout.ByteBufferDestination arg2) {
        // Байткод инструкций: 6
        // Строковые константы: "Recovering from LockingStringB..."
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.getLogger, org.apache.logging.log4j.status.StatusLogger.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encode(java.lang.Object arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.LockingStringBuilderEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
