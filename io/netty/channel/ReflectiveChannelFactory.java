package io.netty.channel;

// Декомпилировано с демаппингом из: io/netty/channel/ReflectiveChannelFactory.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ReflectiveChannelFactory implements io.netty.channel.ChannelFactory {

    // ========== ПОЛЯ ==========
    private final java.lang.Class clazz;

    // ========== МЕТОДЫ ==========

    public ReflectiveChannelFactory(java.lang.Class arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "clazz"
        // Вызовы методов: java.lang.Object.<init>, java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.channel.ReflectiveChannelFactory.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.channel.Channel newChannel() {
        // Байткод инструкций: 28
        // Строковые константы: "Unable to create Channel from ..."
        // Вызовы методов: java.lang.Class.getConstructor, java.lang.reflect.Constructor.newInstance, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.ReflectiveChannelFactory.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 11
        // Строковые константы: ".class"
        // Вызовы методов: java.lang.StringBuilder.<init>, io.netty.util.internal.StringUtil.simpleClassName, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: io.netty.channel.ReflectiveChannelFactory.clazz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
