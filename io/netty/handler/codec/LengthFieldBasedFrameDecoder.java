package io.netty.handler.codec;

// Декомпилировано с демаппингом из: io/netty/handler/codec/LengthFieldBasedFrameDecoder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class LengthFieldBasedFrameDecoder extends io.netty.handler.codec.ByteToMessageDecoder {

    // ========== ПОЛЯ ==========
    private final java.nio.ByteOrder byteOrder;
    private final int maxFrameLength;
    private final int lengthFieldOffset;
    private final int lengthFieldLength;
    private final int lengthFieldEndOffset;
    private final int lengthAdjustment;
    private final int initialBytesToStrip;
    private final boolean failFast;
    private boolean discardingTooLongFrame;
    private long tooLongFrameLength;
    private long bytesToDiscard;

    // ========== МЕТОДЫ ==========

    public LengthFieldBasedFrameDecoder(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.LengthFieldBasedFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LengthFieldBasedFrameDecoder(int arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: io.netty.handler.codec.LengthFieldBasedFrameDecoder.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LengthFieldBasedFrameDecoder(int arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.handler.codec.LengthFieldBasedFrameDecoder.<init>
        // Доступ к полям: java.nio.ByteOrder.BIG_ENDIAN
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public LengthFieldBasedFrameDecoder(java.nio.ByteOrder arg0, int arg1, int arg2, int arg3, int arg4, int arg5, boolean arg6) {
        // Байткод инструкций: 110
        // Строковые константы: "byteOrder", "maxFrameLength must be a posit...", "lengthFieldOffset must be a no..." и еще 5
        // Вызовы методов: io.netty.handler.codec.ByteToMessageDecoder.<init>, java.lang.NullPointerException.<init>, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString и другие...
        // Доступ к полям: io.netty.handler.codec.LengthFieldBasedFrameDecoder.byteOrder, io.netty.handler.codec.LengthFieldBasedFrameDecoder.maxFrameLength, io.netty.handler.codec.LengthFieldBasedFrameDecoder.lengthFieldOffset, io.netty.handler.codec.LengthFieldBasedFrameDecoder.lengthFieldLength, io.netty.handler.codec.LengthFieldBasedFrameDecoder.lengthAdjustment
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected final void decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, java.util.List arg2) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.codec.LengthFieldBasedFrameDecoder.decode, java.util.List.add
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void discardingTooLongFrame(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 26
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, java.lang.Math.min, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.LengthFieldBasedFrameDecoder.failIfNecessary
        // Доступ к полям: io.netty.handler.codec.LengthFieldBasedFrameDecoder.bytesToDiscard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void failOnNegativeLengthField(io.netty.buffer.ByteBuf arg0, long arg1, int arg2) {
        // Байткод инструкций: 16
        // Строковые константы: "negative pre-adjustment length..."
        // Вызовы методов: io.netty.buffer.ByteBuf.skipBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.CorruptedFrameException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void failOnFrameLengthLessThanLengthFieldEndOffset(io.netty.buffer.ByteBuf arg0, long arg1, int arg2) {
        // Байткод инструкций: 20
        // Строковые константы: "Adjusted frame length (", ") is less than lengthFieldEndO..."
        // Вызовы методов: io.netty.buffer.ByteBuf.skipBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.CorruptedFrameException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void exceededFrameLength(io.netty.buffer.ByteBuf arg0, long arg1) {
        // Байткод инструкций: 36
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.LengthFieldBasedFrameDecoder.failIfNecessary
        // Доступ к полям: io.netty.handler.codec.LengthFieldBasedFrameDecoder.tooLongFrameLength, io.netty.handler.codec.LengthFieldBasedFrameDecoder.discardingTooLongFrame, io.netty.handler.codec.LengthFieldBasedFrameDecoder.bytesToDiscard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void failOnFrameLengthLessThanInitialBytesToStrip(io.netty.buffer.ByteBuf arg0, long arg1, int arg2) {
        // Байткод инструкций: 21
        // Строковые константы: "Adjusted frame length (", ") is less than initialBytesToS..."
        // Вызовы методов: io.netty.buffer.ByteBuf.skipBytes, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.CorruptedFrameException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected java.lang.Object decode(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1) throws java.lang.Exception {
        // Байткод инструкций: 122
        // Вызовы методов: io.netty.handler.codec.LengthFieldBasedFrameDecoder.discardingTooLongFrame, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readerIndex, io.netty.handler.codec.LengthFieldBasedFrameDecoder.getUnadjustedFrameLength, io.netty.handler.codec.LengthFieldBasedFrameDecoder.failOnNegativeLengthField и другие...
        // Доступ к полям: io.netty.handler.codec.LengthFieldBasedFrameDecoder.discardingTooLongFrame, io.netty.handler.codec.LengthFieldBasedFrameDecoder.lengthFieldEndOffset, io.netty.handler.codec.LengthFieldBasedFrameDecoder.lengthFieldOffset, io.netty.handler.codec.LengthFieldBasedFrameDecoder.lengthFieldLength, io.netty.handler.codec.LengthFieldBasedFrameDecoder.byteOrder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected long getUnadjustedFrameLength(io.netty.buffer.ByteBuf arg0, int arg1, int arg2, java.nio.ByteOrder arg3) {
        // Байткод инструкций: 58
        // Строковые константы: "unsupported lengthFieldLength:...", " (expected: 1, 2, 3, 4, or 8)"
        // Вызовы методов: io.netty.buffer.ByteBuf.order, io.netty.buffer.ByteBuf.getUnsignedByte, io.netty.buffer.ByteBuf.getUnsignedShort, io.netty.buffer.ByteBuf.getUnsignedMedium, io.netty.buffer.ByteBuf.getUnsignedInt и другие...
        // Доступ к полям: io.netty.handler.codec.LengthFieldBasedFrameDecoder.lengthFieldLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    private void failIfNecessary(boolean arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: io.netty.handler.codec.LengthFieldBasedFrameDecoder.fail
        // Доступ к полям: io.netty.handler.codec.LengthFieldBasedFrameDecoder.bytesToDiscard, io.netty.handler.codec.LengthFieldBasedFrameDecoder.tooLongFrameLength, io.netty.handler.codec.LengthFieldBasedFrameDecoder.discardingTooLongFrame, io.netty.handler.codec.LengthFieldBasedFrameDecoder.failFast
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected io.netty.buffer.ByteBuf extractFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, int arg2, int arg3) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.buffer.ByteBuf.retainedSlice
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void fail(long arg0) {
        // Байткод инструкций: 39
        // Строковые константы: "Adjusted frame length exceeds ", ": ", " - discarded" и еще 2
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, io.netty.handler.codec.TooLongFrameException.<init>
        // Доступ к полям: io.netty.handler.codec.LengthFieldBasedFrameDecoder.maxFrameLength
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
