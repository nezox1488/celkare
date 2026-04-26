package io.netty.handler.codec.http2;

// Декомпилировано с демаппингом из: io/netty/handler/codec/http2/DelegatingDecompressorFrameListener$ConsumedBytesConverter.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

final class DelegatingDecompressorFrameListener$ConsumedBytesConverter implements io.netty.handler.codec.http2.Http2LocalFlowController {

    // ========== ПОЛЯ ==========
    private final io.netty.handler.codec.http2.Http2LocalFlowController flowController;
    final io.netty.handler.codec.http2.DelegatingDecompressorFrameListener this$0;

    // ========== МЕТОДЫ ==========

    DelegatingDecompressorFrameListener$ConsumedBytesConverter(io.netty.handler.codec.http2.DelegatingDecompressorFrameListener arg0, io.netty.handler.codec.http2.Http2LocalFlowController arg1) {
        // Байткод инструкций: 12
        // Строковые константы: "flowController"
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.internal.ObjectUtil.checkNotNull
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.this$0, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.handler.codec.http2.Http2LocalFlowController frameWriter(io.netty.handler.codec.http2.Http2FrameWriter arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2LocalFlowController.frameWriter
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void channelHandlerContext(io.netty.channel.ChannelHandlerContext arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2LocalFlowController.channelHandlerContext
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void initialWindowSize(int arg0) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2LocalFlowController.initialWindowSize
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int initialWindowSize() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.codec.http2.Http2LocalFlowController.initialWindowSize
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int windowSize(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2LocalFlowController.windowSize
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void incrementWindowSize(io.netty.handler.codec.http2.Http2Stream arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.codec.http2.Http2LocalFlowController.incrementWindowSize
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void receiveFlowControlledFrame(io.netty.handler.codec.http2.Http2Stream arg0, io.netty.buffer.ByteBuf arg1, int arg2, boolean arg3) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 8
        // Вызовы методов: io.netty.handler.codec.http2.Http2LocalFlowController.receiveFlowControlledFrame
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean consumeBytes(io.netty.handler.codec.http2.Http2Stream arg0, int arg1) throws io.netty.handler.codec.http2.Http2Exception {
        // Байткод инструкций: 36
        // Строковые константы: "Error while returning bytes to..."
        // Вызовы методов: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener.decompressor, io.netty.handler.codec.http2.Http2Stream.id, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$Http2Decompressor.consumeBytes, io.netty.handler.codec.http2.Http2LocalFlowController.consumeBytes, io.netty.handler.codec.http2.Http2Exception.streamError
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.this$0, io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController, io.netty.handler.codec.http2.Http2Error.INTERNAL_ERROR
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public int unconsumedBytes(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2LocalFlowController.unconsumedBytes
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int initialWindowSize(io.netty.handler.codec.http2.Http2Stream arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.http2.Http2LocalFlowController.initialWindowSize
        // Доступ к полям: io.netty.handler.codec.http2.DelegatingDecompressorFrameListener$ConsumedBytesConverter.flowController
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
