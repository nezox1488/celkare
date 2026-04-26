package io.netty.handler.flow;

// Декомпилировано с демаппингом из: io/netty/handler/flow/FlowControlHandler.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class FlowControlHandler extends io.netty.channel.ChannelDuplexHandler {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final boolean releaseMessages;
    private io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque queue;
    private io.netty.channel.ChannelConfig config;
    private boolean shouldConsume;

    // ========== МЕТОДЫ ==========

    public FlowControlHandler() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.flow.FlowControlHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FlowControlHandler(boolean arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelDuplexHandler.<init>
        // Доступ к полям: io.netty.handler.flow.FlowControlHandler.releaseMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    boolean isQueueEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.isEmpty
        // Доступ к полям: io.netty.handler.flow.FlowControlHandler.queue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void destroy() {
        // Байткод инструкций: 34
        // Строковые константы: "Non-empty queue: {}"
        // Вызовы методов: io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.isEmpty, io.netty.util.internal.logging.InternalLogger.trace, io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.poll, io.netty.util.ReferenceCountUtil.safeRelease, io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.recycle
        // Доступ к полям: io.netty.handler.flow.FlowControlHandler.queue, io.netty.handler.flow.FlowControlHandler.logger, io.netty.handler.flow.FlowControlHandler.releaseMessages
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handlerAdded(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.config
        // Доступ к полям: io.netty.handler.flow.FlowControlHandler.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelInactive(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: io.netty.handler.flow.FlowControlHandler.destroy, io.netty.channel.ChannelHandlerContext.fireChannelInactive
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void read(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 13
        // Вызовы методов: io.netty.handler.flow.FlowControlHandler.dequeue, io.netty.channel.ChannelHandlerContext.read
        // Доступ к полям: io.netty.handler.flow.FlowControlHandler.shouldConsume
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelRead(io.netty.channel.ChannelHandlerContext arg0, java.lang.Object arg1) throws java.lang.Exception {
        // Байткод инструкций: 30
        // Вызовы методов: io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.newInstance, io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.offer, io.netty.handler.flow.FlowControlHandler.dequeue
        // Доступ к полям: io.netty.handler.flow.FlowControlHandler.queue, io.netty.handler.flow.FlowControlHandler.shouldConsume
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void channelReadComplete(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int dequeue(io.netty.channel.ChannelHandlerContext arg0, int arg1) {
        // Байткод инструкций: 44
        // Вызовы методов: io.netty.channel.ChannelConfig.isAutoRead, io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.poll, io.netty.channel.ChannelHandlerContext.fireChannelRead, io.netty.handler.flow.FlowControlHandler$RecyclableArrayDeque.isEmpty, io.netty.channel.ChannelHandlerContext.fireChannelReadComplete
        // Доступ к полям: io.netty.handler.flow.FlowControlHandler.queue, io.netty.handler.flow.FlowControlHandler.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
