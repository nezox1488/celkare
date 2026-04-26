package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/StringBuilderEncoder.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class StringBuilderEncoder implements org.apache.logging.log4j.core.layout.Encoder {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_BYTE_BUFFER_SIZE = 8192;
    private final java.lang.ThreadLocal charBufferThreadLocal;
    private final java.lang.ThreadLocal byteBufferThreadLocal;
    private final java.lang.ThreadLocal charsetEncoderThreadLocal;
    private final java.nio.charset.Charset charset;
    private final int charBufferSize;
    private final int byteBufferSize;

    // ========== МЕТОДЫ ==========

    public StringBuilderEncoder(java.nio.charset.Charset arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.StringBuilderEncoder.<init>
        // Доступ к полям: org.apache.logging.log4j.core.util.Constants.ENCODER_CHAR_BUFFER_SIZE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StringBuilderEncoder(java.nio.charset.Charset arg0, int arg1, int arg2) {
        // Байткод инструкций: 30
        // Строковые константы: "charset"
        // Вызовы методов: java.lang.Object.<init>, java.lang.ThreadLocal.<init>, java.util.Objects.requireNonNull
        // Доступ к полям: org.apache.logging.log4j.core.layout.StringBuilderEncoder.charBufferThreadLocal, org.apache.logging.log4j.core.layout.StringBuilderEncoder.byteBufferThreadLocal, org.apache.logging.log4j.core.layout.StringBuilderEncoder.charsetEncoderThreadLocal, org.apache.logging.log4j.core.layout.StringBuilderEncoder.charBufferSize, org.apache.logging.log4j.core.layout.StringBuilderEncoder.byteBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encode(java.lang.StringBuilder arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 48
        // Вызовы методов: org.apache.logging.log4j.core.layout.StringBuilderEncoder.getByteBuffer, java.nio.ByteBuffer.clear, java.nio.ByteBuffer.capacity, org.apache.logging.log4j.core.layout.ByteBufferDestination.getByteBuffer, java.lang.Math.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void encodeWithThreadLocals(java.nio.charset.CharsetEncoder arg0, java.nio.CharBuffer arg1, java.nio.ByteBuffer arg2, java.lang.StringBuilder arg3, org.apache.logging.log4j.core.layout.ByteBufferDestination arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.logging.log4j.core.layout.TextEncoderHelper.encodeTextWithCopy, org.apache.logging.log4j.core.layout.StringBuilderEncoder.logEncodeTextException, org.apache.logging.log4j.core.layout.TextEncoderHelper.encodeTextFallBack
        // Доступ к полям: org.apache.logging.log4j.core.layout.StringBuilderEncoder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int estimateBytes(int arg0, float arg1) {
        // Байткод инструкций: 7
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void encodeSynchronized(java.nio.charset.CharsetEncoder arg0, java.nio.CharBuffer arg1, java.lang.StringBuilder arg2, org.apache.logging.log4j.core.layout.ByteBufferDestination arg3) {
        // Байткод инструкций: 40
        // Вызовы методов: org.apache.logging.log4j.core.layout.ByteBufferDestination.getByteBuffer, org.apache.logging.log4j.core.layout.TextEncoderHelper.encodeText, org.apache.logging.log4j.core.layout.StringBuilderEncoder.logEncodeTextException, org.apache.logging.log4j.core.layout.TextEncoderHelper.encodeTextFallBack
        // Доступ к полям: org.apache.logging.log4j.core.layout.StringBuilderEncoder.charset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.nio.charset.CharsetEncoder getCharsetEncoder() {
        // Байткод инструкций: 22
        // Вызовы методов: java.lang.ThreadLocal.get, java.nio.charset.Charset.newEncoder, java.nio.charset.CharsetEncoder.onMalformedInput, java.nio.charset.CharsetEncoder.onUnmappableCharacter, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.layout.StringBuilderEncoder.charsetEncoderThreadLocal, org.apache.logging.log4j.core.layout.StringBuilderEncoder.charset, java.nio.charset.CodingErrorAction.REPLACE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.CharBuffer getCharBuffer() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.ThreadLocal.get, java.nio.CharBuffer.wrap, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.layout.StringBuilderEncoder.charBufferThreadLocal, org.apache.logging.log4j.core.layout.StringBuilderEncoder.charBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.nio.ByteBuffer getByteBuffer() {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.ThreadLocal.get, java.nio.ByteBuffer.wrap, java.lang.ThreadLocal.set
        // Доступ к полям: org.apache.logging.log4j.core.layout.StringBuilderEncoder.byteBufferThreadLocal, org.apache.logging.log4j.core.layout.StringBuilderEncoder.byteBufferSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void logEncodeTextException(java.lang.Exception arg0, java.lang.StringBuilder arg1, org.apache.logging.log4j.core.layout.ByteBufferDestination arg2) {
        // Байткод инструкций: 7
        // Строковые константы: "Recovering from StringBuilderE..."
        // Вызовы методов: org.apache.logging.log4j.status.StatusLogger.getLogger, org.apache.logging.log4j.status.StatusLogger.error
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void encode(java.lang.Object arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.logging.log4j.core.layout.StringBuilderEncoder.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
