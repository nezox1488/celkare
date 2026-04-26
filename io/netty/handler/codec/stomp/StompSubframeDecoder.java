package io.netty.handler.codec.stomp;

// Декомпилировано с демаппингом из: io/netty/handler/codec/stomp/StompSubframeDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class StompSubframeDecoder extends io.netty.handler.codec.ReplayingDecoder {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_CHUNK_SIZE = 8132;
    private static final int DEFAULT_MAX_LINE_LENGTH = 1024;
    private final int maxLineLength;
    private final int maxChunkSize;
    private final boolean validateHeaders;
    private int alreadyReadChunkSize;
    private io.netty.handler.codec.stomp.LastStompContentSubframe lastContent;
    private long contentLength;

    // ========== МЕТОДЫ ==========

    public StompSubframeDecoder() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StompSubframeDecoder(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StompSubframeDecoder(int arg0, int arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public StompSubframeDecoder(int arg0, int arg1, boolean arg2) {
        // Байткод инструкций: 46
        // Строковые константы: "maxLineLength must be a positi...", "maxChunkSize must be a positiv..."
        // Числовые константы: -1
        // Вызовы методов: io.netty.handler.codec.ReplayingDecoder.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.stomp.StompSubframeDecoder$State.SKIP_CONTROL_CHARACTERS, io.netty.handler.codec.stomp.StompSubframeDecoder.contentLength, io.netty.handler.codec.stomp.StompSubframeDecoder.maxChunkSize, io.netty.handler.codec.stomp.StompSubframeDecoder.maxLineLength, io.netty.handler.codec.stomp.StompSubframeDecoder.validateHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 261
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeDecoder.state, io.netty.handler.codec.stomp.StompSubframeDecoder$State.ordinal, io.netty.handler.codec.stomp.StompSubframeDecoder.skipControlCharacters, io.netty.handler.codec.stomp.StompSubframeDecoder.checkpoint, io.netty.handler.codec.stomp.StompSubframeDecoder.readCommand и другие...
        // Доступ к полям: io.netty.handler.codec.stomp.StompSubframeDecoder$1.$SwitchMap$io$netty$handler$codec$stomp$StompSubframeDecoder$State, io.netty.handler.codec.stomp.StompSubframeDecoder$State.READ_HEADERS, io.netty.handler.codec.stomp.StompCommand.UNKNOWN, io.netty.handler.codec.stomp.StompSubframeDecoder$State.BAD_FRAME, io.netty.handler.codec.stomp.StompSubframeDecoder.maxChunkSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private io.netty.handler.codec.stomp.StompCommand readCommand(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 41
        // Строковые константы: "failed to read command from ch..."
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeDecoder.readLine, io.netty.handler.codec.stomp.StompCommand.valueOf, java.lang.String.toUpperCase, io.netty.handler.codec.DecoderException.<init>
        // Доступ к полям: java.util.Locale.US
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.handler.codec.stomp.StompSubframeDecoder$State readHeaders(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.stomp.StompHeaders arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.<init>, io.netty.handler.codec.stomp.StompSubframeDecoder.readHeader, io.netty.handler.codec.stomp.StompHeaders.contains, io.netty.handler.codec.stomp.StompSubframeDecoder.getContentLength
        // Доступ к полям: io.netty.handler.codec.stomp.StompHeaders.CONTENT_LENGTH, io.netty.handler.codec.stomp.StompSubframeDecoder.contentLength, io.netty.handler.codec.stomp.StompSubframeDecoder$State.FINALIZE_FRAME_READ, io.netty.handler.codec.stomp.StompSubframeDecoder$State.READ_CONTENT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static long getContentLength(io.netty.handler.codec.stomp.StompHeaders arg0, long arg1) {
        // Байткод инструкций: 24
        // Строковые константы: " must be non-negative"
        // Вызовы методов: io.netty.handler.codec.stomp.StompHeaders.getLong, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.DecoderException.<init>
        // Доступ к полям: io.netty.handler.codec.stomp.StompHeaders.CONTENT_LENGTH
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private static void skipNullCharacter(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 21
        // Строковые константы: "unexpected byte in buffer ", " while expecting NULL byte"
        // Вызовы методов: io.netty.buffer.ByteBuf.readByte, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalStateException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void skipControlCharacters(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.buffer.ByteBuf.readByte, io.netty.buffer.ByteBuf.readerIndex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.lang.String readLine(io.netty.buffer.ByteBuf arg0, int arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.<init>, io.netty.buffer.ByteBuf.readByte, io.netty.util.internal.AppendableCharSequence.toString, io.netty.handler.codec.stomp.StompSubframeDecoder.invalidLineLength, io.netty.util.internal.AppendableCharSequence.append
        // Доступ к полям: io.netty.handler.codec.stomp.StompSubframeDecoder.maxLineLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean readHeader(io.netty.handler.codec.stomp.StompHeaders arg0, io.netty.util.internal.AppendableCharSequence arg1, io.netty.buffer.ByteBuf arg2) {
        // Байткод инструкций: 86
        // Вызовы методов: io.netty.util.internal.AppendableCharSequence.reset, io.netty.buffer.ByteBuf.readByte, io.netty.util.internal.AppendableCharSequence.toString, io.netty.handler.codec.stomp.StompHeaders.add, io.netty.handler.codec.stomp.StompSubframeDecoder.invalidHeader и другие...
        // Доступ к полям: io.netty.handler.codec.stomp.StompSubframeDecoder.validateHeaders, io.netty.handler.codec.stomp.StompSubframeDecoder.maxLineLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void invalidHeader(java.lang.String arg0, java.lang.String arg1) {
        // Байткод инструкций: 29
        // Строковые константы: ":", "a header value or name contain..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.IllegalArgumentException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void invalidLineLength() {
        // Байткод инструкций: 15
        // Строковые константы: "An STOMP line is larger than ", " bytes."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.TooLongFrameException.<init>
        // Доступ к полям: io.netty.handler.codec.stomp.StompSubframeDecoder.maxLineLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetDecoder() {
        // Байткод инструкций: 13
        // Числовые константы: -1
        // Вызовы методов: io.netty.handler.codec.stomp.StompSubframeDecoder.checkpoint
        // Доступ к полям: io.netty.handler.codec.stomp.StompSubframeDecoder$State.SKIP_CONTROL_CHARACTERS, io.netty.handler.codec.stomp.StompSubframeDecoder.contentLength, io.netty.handler.codec.stomp.StompSubframeDecoder.alreadyReadChunkSize, io.netty.handler.codec.stomp.StompSubframeDecoder.lastContent
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
