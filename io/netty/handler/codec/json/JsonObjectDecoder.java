package io.netty.handler.codec.json;

// Декомпилировано с демаппингом из: io/netty/handler/codec/json/JsonObjectDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class JsonObjectDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private static final int ST_CORRUPTED = -1;
    private static final int ST_INIT = 0;
    private static final int ST_DECODING_NORMAL = 1;
    private static final int ST_DECODING_ARRAY_STREAM = 2;
    private int openBraces;
    private int idx;
    private int lastReaderIndex;
    private int state;
    private boolean insideString;
    private final int maxObjectLength;
    private final boolean streamArrayElements;

    // ========== МЕТОДЫ ==========

    public JsonObjectDecoder() {
        // Байткод инструкций: 4
        // Числовые константы: 1048576
        // Вызовы методов: io.netty.handler.codec.json.JsonObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonObjectDecoder(int arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.json.JsonObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonObjectDecoder(boolean arg0) {
        // Байткод инструкций: 5
        // Числовые константы: 1048576
        // Вызовы методов: io.netty.handler.codec.json.JsonObjectDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public JsonObjectDecoder(int arg0, boolean arg1) {
        // Байткод инструкций: 18
        // Строковые константы: "maxObjectLength must be a posi..."
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: io.netty.handler.codec.json.JsonObjectDecoder.maxObjectLength, io.netty.handler.codec.json.JsonObjectDecoder.streamArrayElements
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 282
        // Строковые константы: "object length exceeds ", ": ", " bytes discarded" и еще 2
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.buffer.ByteBuf.writerIndex, io.netty.handler.codec.json.JsonObjectDecoder.reset и другие...
        // Доступ к полям: io.netty.handler.codec.json.JsonObjectDecoder.state, io.netty.handler.codec.json.JsonObjectDecoder.idx, io.netty.handler.codec.json.JsonObjectDecoder.lastReaderIndex, io.netty.handler.codec.json.JsonObjectDecoder.maxObjectLength, io.netty.handler.codec.json.JsonObjectDecoder.openBraces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf extractObject(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.retainedSlice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void decodeByte(byte arg0, io.netty.buffer.ByteBuf arg1, int arg2) {
        // Байткод инструкций: 71
        // Вызовы методов: io.netty.buffer.ByteBuf.getByte и другие...
        // Доступ к полям: io.netty.handler.codec.json.JsonObjectDecoder.insideString, io.netty.handler.codec.json.JsonObjectDecoder.openBraces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void initDecoding(byte arg0) {
        // Байткод инструкций: 19
        // Доступ к полям: io.netty.handler.codec.json.JsonObjectDecoder.openBraces, io.netty.handler.codec.json.JsonObjectDecoder.streamArrayElements, io.netty.handler.codec.json.JsonObjectDecoder.state
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void reset() {
        // Байткод инструкций: 10
        // Доступ к полям: io.netty.handler.codec.json.JsonObjectDecoder.insideString, io.netty.handler.codec.json.JsonObjectDecoder.state, io.netty.handler.codec.json.JsonObjectDecoder.openBraces
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
