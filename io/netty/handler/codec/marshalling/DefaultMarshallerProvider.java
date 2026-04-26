package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/DefaultMarshallerProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class DefaultMarshallerProvider implements io.netty.handler.codec.marshalling.MarshallerProvider {

    // ========== ПОЛЯ ==========
    private final org.jboss.marshalling.MarshallerFactory factory;
    private final org.jboss.marshalling.MarshallingConfiguration config;

    // ========== МЕТОДЫ ==========

    public DefaultMarshallerProvider(org.jboss.marshalling.MarshallerFactory arg0, org.jboss.marshalling.MarshallingConfiguration arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: io.netty.handler.codec.marshalling.DefaultMarshallerProvider.factory, io.netty.handler.codec.marshalling.DefaultMarshallerProvider.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.jboss.marshalling.Marshaller getMarshaller(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 6
        // Вызовы методов: org.jboss.marshalling.MarshallerFactory.createMarshaller
        // Доступ к полям: io.netty.handler.codec.marshalling.DefaultMarshallerProvider.factory, io.netty.handler.codec.marshalling.DefaultMarshallerProvider.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
