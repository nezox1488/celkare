package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DefaultHttp2FrameReader.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultHttp2FrameReader implements io.netty.handler.codec.http2.Http2FrameReader, io.netty.handler.codec.http2.Http2FrameSizePolicy, io.netty.handler.codec.http2.Http2FrameReader$Configuration {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2HeadersDecoder headersDecoder;
    private boolean readingHeaders;
    private boolean readError;
    private byte frameType;
    private int streamId;
    private io.netty.handler.codec.http2.Http2Flags flags;
    private int payloadLength;
    private io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation headersContinuation;
    private int maxFrameSize;

    // ========== МЕТОДЫ ==========

    public DefaultHttp2FrameReader() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2FrameReader(boolean arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2HeadersDecoder.<init>, io.netty.handler.codec.http2.DefaultHttp2FrameReader.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public DefaultHttp2FrameReader(io.netty.handler.codec.http2.Http2HeadersDecoder arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.readingHeaders, io.netty.handler.codec.http2.DefaultHttp2FrameReader.headersDecoder, io.netty.handler.codec.http2.DefaultHttp2FrameReader.maxFrameSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2HeadersDecoder$Configuration headersConfiguration() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2HeadersDecoder.configuration
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.headersDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2FrameReader$Configuration configuration() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.handler.codec.http2.Http2FrameSizePolicy frameSizePolicy() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void maxFrameSize(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 21
        // Строковые константы: "Invalid MAX_FRAME_SIZE specifi..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil.isMaxFrameSizeValid, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.streamError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR, io.netty.handler.codec.http2.DefaultHttp2FrameReader.maxFrameSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int maxFrameSize() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.maxFrameSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void close() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.closeHeadersContinuation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void closeHeadersContinuation() {
        // Байткод инструкций: 11
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.close
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.headersContinuation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void readFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 68
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.skipBytes, io.netty.handler.codec.http2.DefaultHttp2FrameReader.processHeaderState, io.netty.handler.codec.http2.DefaultHttp2FrameReader.processPayloadState, io.netty.buffer.ByteBuf.isReadable и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.readError, io.netty.handler.codec.http2.DefaultHttp2FrameReader.readingHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processHeaderState(io.netty.buffer.ByteBuf arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 100
        // Строковые константы: "Frame length: %d exceeds maxim..."
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readUnsignedMedium, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.buffer.ByteBuf.readByte и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.DefaultHttp2FrameReader.maxFrameSize, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR, io.netty.handler.codec.http2.DefaultHttp2FrameReader.frameType, io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processPayloadState(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 95
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readSlice, io.netty.handler.codec.http2.DefaultHttp2FrameReader.readDataFrame, io.netty.handler.codec.http2.DefaultHttp2FrameReader.readHeadersFrame, io.netty.handler.codec.http2.DefaultHttp2FrameReader.readPriorityFrame и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.DefaultHttp2FrameReader.readingHeaders, io.netty.handler.codec.http2.DefaultHttp2FrameReader.frameType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyDataFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 30
        // Строковые константы: "Frame length %d too small."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyAssociatedWithAStream, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyNotProcessingHeaders, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyPayloadLength, io.netty.handler.codec.http2.Http2Flags.getPaddingPresenceFieldLength, java.lang.Integer.valueOf
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags, io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyHeadersFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 38
        // Строковые константы: "Frame length too small."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyAssociatedWithAStream, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyNotProcessingHeaders, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyPayloadLength, io.netty.handler.codec.http2.Http2Flags.getPaddingPresenceFieldLength, io.netty.handler.codec.http2.Http2Flags.getNumPriorityBytes
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags, io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyPriorityFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 24
        // Строковые константы: "Invalid frame length %d."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyAssociatedWithAStream, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyNotProcessingHeaders, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.streamError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyRstStreamFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 22
        // Строковые константы: "Invalid frame length %d."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyAssociatedWithAStream, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyNotProcessingHeaders, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifySettingsFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 49
        // Строковые константы: "A stream ID must be zero.", "Ack settings frame must have a...", "Frame length %d invalid."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyNotProcessingHeaders, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyPayloadLength, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.Http2Flags.ack, java.lang.Integer.valueOf
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyPushPromiseFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 32
        // Строковые константы: "Frame length %d too small."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyNotProcessingHeaders, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyPayloadLength, io.netty.handler.codec.http2.Http2Flags.getPaddingPresenceFieldLength, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.streamError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags, io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyPingFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 30
        // Строковые константы: "A stream ID must be zero.", "Frame length %d incorrect size..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyNotProcessingHeaders, io.netty.handler.codec.http2.Http2Exception.connectionError, java.lang.Integer.valueOf
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyGoAwayFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 34
        // Строковые константы: "A stream ID must be zero.", "Frame length %d too small."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyNotProcessingHeaders, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyPayloadLength, io.netty.handler.codec.http2.Http2Exception.connectionError, java.lang.Integer.valueOf
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyWindowUpdateFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 24
        // Строковые константы: "Stream ID", "Invalid frame length %d."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyNotProcessingHeaders, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyStreamOrConnectionId, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.Http2Error.FRAME_SIZE_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyContinuationFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 70
        // Строковые константы: "Received %s frame but not curr...", "Continuation stream ID does no...", "Frame length %d too small for ..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyAssociatedWithAStream, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyPayloadLength, java.lang.Byte.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.getStreamId и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.DefaultHttp2FrameReader.headersContinuation, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2FrameReader.frameType, io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyUnknownFrame() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyNotProcessingHeaders
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readDataFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 33
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.readPadding, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyPadding, io.netty.buffer.ByteBuf.readableBytes, io.netty.handler.codec.http2.DefaultHttp2FrameReader.lengthWithoutTrailingPadding, io.netty.buffer.ByteBuf.readSlice
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readHeadersFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 122
        // Строковые константы: "A stream cannot depend on itse..."
        // Числовые константы: 2147483648, 2147483647
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.readPadding, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyPadding, io.netty.handler.codec.http2.Http2Flags.priorityPresent, io.netty.buffer.ByteBuf.readUnsignedInt, io.netty.handler.codec.http2.Http2Exception.streamError и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2FrameReader.headersContinuation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void resetHeadersContinuationIfEnd(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.closeHeadersContinuation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readPriorityFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 48
        // Строковые константы: "A stream cannot depend on itse..."
        // Числовые константы: 2147483648, 2147483647
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedInt, io.netty.handler.codec.http2.Http2Exception.streamError, io.netty.buffer.ByteBuf.readUnsignedByte, io.netty.handler.codec.http2.Http2FrameListener.onPriorityRead
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readRstStreamFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 10
        // Вызовы методов: io.netty.buffer.ByteBuf.readUnsignedInt, io.netty.handler.codec.http2.Http2FrameListener.onRstStreamRead
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readSettingsFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 81
        // Вызовы методов: io.netty.handler.codec.http2.Http2Flags.ack, io.netty.handler.codec.http2.Http2FrameListener.onSettingsAckRead, io.netty.handler.codec.http2.Http2Settings.<init>, io.netty.buffer.ByteBuf.readUnsignedShort, io.netty.buffer.ByteBuf.readUnsignedInt и другие...
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags, io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.Http2Error.FLOW_CONTROL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readPushPromiseFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.readPadding, io.netty.handler.codec.http2.DefaultHttp2FrameReader.verifyPadding, io.netty.handler.codec.http2.Http2CodecUtil.readUnsignedInt, io.netty.handler.codec.http2.DefaultHttp2FrameReader$3.<init>, io.netty.buffer.ByteBuf.readableBytes
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader.headersContinuation, io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readPingFrame(io.netty.channel.ChannelHandlerContext arg0, long arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.handler.codec.http2.Http2Flags.ack, io.netty.handler.codec.http2.Http2FrameListener.onPingAckRead, io.netty.handler.codec.http2.Http2FrameListener.onPingRead
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void readGoAwayFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 18
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil.readUnsignedInt, io.netty.buffer.ByteBuf.readUnsignedInt, io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readSlice, io.netty.handler.codec.http2.Http2FrameListener.onGoAwayRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readWindowUpdateFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 27
        // Строковые константы: "Received WINDOW_UPDATE with de..."
        // Вызовы методов: io.netty.handler.codec.http2.Http2CodecUtil.readUnsignedInt, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.streamError, io.netty.handler.codec.http2.Http2FrameListener.onWindowUpdateRead
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readContinuationFrame(io.netty.buffer.ByteBuf arg0, io.netty.handler.codec.http2.Http2FrameListener arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readSlice, io.netty.handler.codec.http2.Http2Flags.endOfHeaders, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.processFragment, io.netty.handler.codec.http2.DefaultHttp2FrameReader.resetHeadersContinuationIfEnd
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.headersContinuation, io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void readUnknownFrame(io.netty.channel.ChannelHandlerContext arg0, io.netty.buffer.ByteBuf arg1, io.netty.handler.codec.http2.Http2FrameListener arg2) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 16
        // Вызовы методов: io.netty.buffer.ByteBuf.readableBytes, io.netty.buffer.ByteBuf.readSlice, io.netty.handler.codec.http2.Http2FrameListener.onUnknownFrame
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.frameType, io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int readPadding(io.netty.buffer.ByteBuf arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: io.netty.handler.codec.http2.Http2Flags.paddingPresent, io.netty.buffer.ByteBuf.readUnsignedByte
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void verifyPadding(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 15
        // Строковые константы: "Frame payload too small for pa..."
        // Вызовы методов: io.netty.handler.codec.http2.DefaultHttp2FrameReader.lengthWithoutTrailingPadding, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.payloadLength, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static int lengthWithoutTrailingPadding(int arg0, int arg1) {
        // Байткод инструкций: 12
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    private void verifyNotProcessingHeaders() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 24
        // Строковые константы: "Received frame of type %s whil..."
        // Вызовы методов: java.lang.Byte.valueOf, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation.getStreamId, java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.headersContinuation, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2FrameReader.frameType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyPayloadLength(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 17
        // Строковые константы: "Total payload length %d exceed..."
        // Вызовы методов: java.lang.Integer.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.maxFrameSize, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void verifyAssociatedWithAStream() throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 17
        // Строковые константы: "Frame of type %s must be assoc..."
        // Вызовы методов: java.lang.Byte.valueOf, io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId, io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR, io.netty.handler.codec.http2.DefaultHttp2FrameReader.frameType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void verifyStreamOrConnectionId(int arg0, java.lang.String arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 14
        // Строковые константы: "%s must be >= 0"
        // Вызовы методов: io.netty.handler.codec.http2.Http2Exception.connectionError
        // Доступ к полям: io.netty.handler.codec.http2.Http2Error.PROTOCOL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    static io.netty.handler.codec.http2.Http2HeadersDecoder access$100(io.netty.handler.codec.http2.DefaultHttp2FrameReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.headersDecoder
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static int access$200(io.netty.handler.codec.http2.DefaultHttp2FrameReader arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.streamId
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    static io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation access$302(io.netty.handler.codec.http2.DefaultHttp2FrameReader arg0, io.netty.handler.codec.http2.DefaultHttp2FrameReader$HeadersContinuation arg1) {
        // Байткод инструкций: 5
        // Доступ к полям: io.netty.handler.codec.http2.DefaultHttp2FrameReader.headersContinuation
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
