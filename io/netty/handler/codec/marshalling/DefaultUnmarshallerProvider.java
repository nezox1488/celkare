package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/DefaultUnmarshallerProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultUnmarshallerProvider implements io.netty.handler.codec.marshalling.UnmarshallerProvider {

    // ========== ПОЛЯ ==========
    private final org.jboss.marshalling.MarshallerFactory factory;
    private final org.jboss.marshalling.MarshallingConfiguration config;

    // ========== МЕТОДЫ ==========

    public DefaultUnmarshallerProvider(org.jboss.marshalling.MarshallerFactory arg0, org.jboss.marshalling.MarshallingConfiguration arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.marshalling.DefaultUnmarshallerProvider.factory, io.netty.handler.codec.marshalling.DefaultUnmarshallerProvider.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.jboss.marshalling.Unmarshaller getUnmarshaller(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: org.jboss.marshalling.MarshallerFactory.createUnmarshaller
        // Доступ к полям: io.netty.handler.codec.marshalling.DefaultUnmarshallerProvider.factory, io.netty.handler.codec.marshalling.DefaultUnmarshallerProvider.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
