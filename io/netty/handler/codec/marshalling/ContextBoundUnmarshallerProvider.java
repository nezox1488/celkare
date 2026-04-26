package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/ContextBoundUnmarshallerProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ContextBoundUnmarshallerProvider extends io.netty.handler.codec.marshalling.DefaultUnmarshallerProvider {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.AttributeKey UNMARSHALLER;

    // ========== МЕТОДЫ ==========

    public ContextBoundUnmarshallerProvider(org.jboss.marshalling.MarshallerFactory arg0, org.jboss.marshalling.MarshallingConfiguration arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.handler.codec.marshalling.DefaultUnmarshallerProvider.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.jboss.marshalling.Unmarshaller getUnmarshaller(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 21
        // Вызовы методов: io.netty.channel.ChannelHandlerContext.channel, io.netty.channel.Channel.attr, io.netty.util.Attribute.get, io.netty.handler.codec.marshalling.DefaultUnmarshallerProvider.getUnmarshaller, io.netty.util.Attribute.set
        // Доступ к полям: io.netty.handler.codec.marshalling.ContextBoundUnmarshallerProvider.UNMARSHALLER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
