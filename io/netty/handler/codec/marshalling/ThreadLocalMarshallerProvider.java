package io.netty.handler.codec.marshalling;

// Декомпилировано с демаппингом из: io/netty/handler/codec/marshalling/ThreadLocalMarshallerProvider.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ThreadLocalMarshallerProvider implements io.netty.handler.codec.marshalling.MarshallerProvider {

    // ========== ПОЛЯ ==========
    private final io.netty.util.concurrent.FastThreadLocal marshallers;
    private final org.jboss.marshalling.MarshallerFactory factory;
    private final org.jboss.marshalling.MarshallingConfiguration config;

    // ========== МЕТОДЫ ==========

    public ThreadLocalMarshallerProvider(org.jboss.marshalling.MarshallerFactory arg0, org.jboss.marshalling.MarshallingConfiguration arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Object.<init>, io.netty.util.concurrent.FastThreadLocal.<init>
        // Доступ к полям: io.netty.handler.codec.marshalling.ThreadLocalMarshallerProvider.marshallers, io.netty.handler.codec.marshalling.ThreadLocalMarshallerProvider.factory, io.netty.handler.codec.marshalling.ThreadLocalMarshallerProvider.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.jboss.marshalling.Marshaller getMarshaller(io.netty.channel.ChannelHandlerContext arg0) throws java.lang.Exception {
        // Байткод инструкций: 20
        // Вызовы методов: io.netty.util.concurrent.FastThreadLocal.get, org.jboss.marshalling.MarshallerFactory.createMarshaller, io.netty.util.concurrent.FastThreadLocal.set
        // Доступ к полям: io.netty.handler.codec.marshalling.ThreadLocalMarshallerProvider.marshallers, io.netty.handler.codec.marshalling.ThreadLocalMarshallerProvider.factory, io.netty.handler.codec.marshalling.ThreadLocalMarshallerProvider.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
