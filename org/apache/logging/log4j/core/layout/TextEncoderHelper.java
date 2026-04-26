package org.apache.logging.log4j.core.layout;

// Декомпилировано с демаппингом из: org/apache/logging/log4j/core/layout/TextEncoderHelper.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public class TextEncoderHelper {

    // ========== МЕТОДЫ ==========

    private TextEncoderHelper() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void encodeTextFallBack(java.nio.charset.Charset arg0, java.lang.StringBuilder arg1, org.apache.logging.log4j.core.layout.ByteBufferDestination arg2) {
        // Байткод инструкций: 60
        // Вызовы методов: java.lang.StringBuilder.toString, java.lang.String.getBytes, org.apache.logging.log4j.core.layout.ByteBufferDestination.getByteBuffer, java.nio.ByteBuffer.remaining, java.lang.Math.min и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void encodeTextWithCopy(java.nio.charset.CharsetEncoder arg0, java.nio.CharBuffer arg1, java.nio.ByteBuffer arg2, java.lang.StringBuilder arg3, org.apache.logging.log4j.core.layout.ByteBufferDestination arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.logging.log4j.core.layout.TextEncoderHelper.encodeText, org.apache.logging.log4j.core.layout.TextEncoderHelper.copyDataToDestination
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void copyDataToDestination(java.nio.ByteBuffer arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1) {
        // Байткод инструкций: 45
        // Вызовы методов: org.apache.logging.log4j.core.layout.ByteBufferDestination.getByteBuffer, java.nio.ByteBuffer.flip, java.nio.ByteBuffer.remaining, org.apache.logging.log4j.core.layout.ByteBufferDestination.drain, java.nio.ByteBuffer.put
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static void encodeText(java.nio.charset.CharsetEncoder arg0, java.nio.CharBuffer arg1, java.nio.ByteBuffer arg2, java.lang.StringBuilder arg3, org.apache.logging.log4j.core.layout.ByteBufferDestination arg4) {
        // Байткод инструкций: 50
        // Вызовы методов: java.nio.charset.CharsetEncoder.reset, java.lang.StringBuilder.length, java.nio.CharBuffer.clear, org.apache.logging.log4j.core.layout.TextEncoderHelper.copy, java.nio.CharBuffer.flip
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void encodeText(java.nio.charset.CharsetEncoder arg0, java.nio.CharBuffer arg1, org.apache.logging.log4j.core.layout.ByteBufferDestination arg2) {
        // Байткод инструкций: 31
        // Вызовы методов: java.nio.charset.CharsetEncoder.reset, org.apache.logging.log4j.core.layout.ByteBufferDestination.getByteBuffer, org.apache.logging.log4j.core.layout.TextEncoderHelper.encode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.nio.ByteBuffer encode(java.nio.charset.CharsetEncoder arg0, java.nio.CharBuffer arg1, boolean arg2, org.apache.logging.log4j.core.layout.ByteBufferDestination arg3, java.nio.ByteBuffer arg4) {
        // Байткод инструкций: 27
        // Вызовы методов: org.apache.logging.log4j.core.layout.TextEncoderHelper.encodeAsMuchAsPossible, org.apache.logging.log4j.core.layout.TextEncoderHelper.flushRemainingBytes, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer encodeAsMuchAsPossible(java.nio.charset.CharsetEncoder arg0, java.nio.CharBuffer arg1, boolean arg2, org.apache.logging.log4j.core.layout.ByteBufferDestination arg3, java.nio.ByteBuffer arg4) throws java.nio.charset.CharacterCodingException {
        // Байткод инструкций: 23
        // Вызовы методов: java.nio.charset.CharsetEncoder.encode, org.apache.logging.log4j.core.layout.TextEncoderHelper.drainIfByteBufferFull, java.nio.charset.CoderResult.isOverflow, java.nio.charset.CoderResult.isUnderflow, java.nio.charset.CoderResult.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer drainIfByteBufferFull(org.apache.logging.log4j.core.layout.ByteBufferDestination arg0, java.nio.ByteBuffer arg1, java.nio.charset.CoderResult arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: java.nio.charset.CoderResult.isOverflow, org.apache.logging.log4j.core.layout.ByteBufferDestination.getByteBuffer, java.nio.ByteBuffer.flip, java.nio.ByteBuffer.put, java.nio.ByteBuffer.clear
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer flushRemainingBytes(java.nio.charset.CharsetEncoder arg0, org.apache.logging.log4j.core.layout.ByteBufferDestination arg1, java.nio.ByteBuffer arg2) throws java.nio.charset.CharacterCodingException {
        // Байткод инструкций: 21
        // Вызовы методов: java.nio.charset.CharsetEncoder.flush, org.apache.logging.log4j.core.layout.TextEncoderHelper.drainIfByteBufferFull, java.nio.charset.CoderResult.isOverflow, java.nio.charset.CoderResult.isUnderflow, java.nio.charset.CoderResult.throwException
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int copy(java.lang.StringBuilder arg0, int arg1, java.nio.CharBuffer arg2) {
        // Байткод инструкций: 30
        // Вызовы методов: java.lang.StringBuilder.length, java.nio.CharBuffer.remaining, java.lang.Math.min, java.nio.CharBuffer.array, java.nio.CharBuffer.position
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
