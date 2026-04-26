package io.netty.bootstrap;

// Декомпилировано с демаппингом из: io/netty/bootstrap/ServerBootstrap.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class ServerBootstrap extends io.netty.bootstrap.AbstractBootstrap {

    // ========== ПОЛЯ ==========
    private static final io.netty.util.internal.logging.InternalLogger logger;
    private final java.util.Map childOptions;
    private final java.util.Map childAttrs;
    private final io.netty.bootstrap.ServerBootstrapConfig config;
    private volatile io.netty.channel.EventLoopGroup childGroup;
    private volatile io.netty.channel.ChannelHandler childHandler;

    // ========== МЕТОДЫ ==========

    public ServerBootstrap() {
        // Байткод инструкций: 19
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.<init>, java.util.LinkedHashMap.<init>, io.netty.bootstrap.ServerBootstrapConfig.<init>
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childOptions, io.netty.bootstrap.ServerBootstrap.childAttrs, io.netty.bootstrap.ServerBootstrap.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ServerBootstrap(io.netty.bootstrap.ServerBootstrap arg0) {
        // Байткод инструкций: 74
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.<init>, java.util.LinkedHashMap.<init>, io.netty.bootstrap.ServerBootstrapConfig.<init>, java.util.Map.putAll и другие...
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childOptions, io.netty.bootstrap.ServerBootstrap.childAttrs, io.netty.bootstrap.ServerBootstrap.config, io.netty.bootstrap.ServerBootstrap.childGroup, io.netty.bootstrap.ServerBootstrap.childHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.bootstrap.ServerBootstrap group(io.netty.channel.EventLoopGroup arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.ServerBootstrap group(io.netty.channel.EventLoopGroup arg0, io.netty.channel.EventLoopGroup arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "childGroup", "childGroup set already"
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.group, java.lang.NullPointerException.<init>, java.lang.IllegalStateException.<init>
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.ServerBootstrap childOption(io.netty.channel.ChannelOption arg0, java.lang.Object arg1) {
        // Байткод инструкций: 61
        // Строковые константы: "childOption"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.remove, java.util.Map.put и другие...
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.ServerBootstrap childAttr(io.netty.util.AttributeKey arg0, java.lang.Object arg1) {
        // Байткод инструкций: 26
        // Строковые константы: "childKey"
        // Вызовы методов: java.lang.NullPointerException.<init>, java.util.Map.remove, java.util.Map.put
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childAttrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.ServerBootstrap childHandler(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "childHandler"
        // Вызовы методов: java.lang.NullPointerException.<init>
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    void init(io.netty.channel.Channel arg0) throws java.lang.Exception {
        // Байткод инструкций: 150
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap.options0, io.netty.bootstrap.ServerBootstrap.setChannelOptions, io.netty.bootstrap.ServerBootstrap.attrs0, java.util.Map.entrySet, java.util.Set.iterator и другие...
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.logger, io.netty.bootstrap.ServerBootstrap.childGroup, io.netty.bootstrap.ServerBootstrap.childHandler, io.netty.bootstrap.ServerBootstrap.childOptions, io.netty.bootstrap.ServerBootstrap.childAttrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public io.netty.bootstrap.ServerBootstrap validate() {
        // Байткод инструкций: 26
        // Строковые константы: "childHandler not set", "childGroup is not set. Using p..."
        // Вызовы методов: io.netty.bootstrap.AbstractBootstrap.validate, java.lang.IllegalStateException.<init>, io.netty.util.internal.logging.InternalLogger.warn, io.netty.bootstrap.ServerBootstrapConfig.group
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childHandler, io.netty.bootstrap.ServerBootstrap.childGroup, io.netty.bootstrap.ServerBootstrap.logger, io.netty.bootstrap.ServerBootstrap.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map$Entry[] newAttrArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.util.Map$Entry[] newOptionArray(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.ServerBootstrap clone() {
        // Байткод инструкций: 5
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.channel.EventLoopGroup childGroup() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childGroup
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final io.netty.channel.ChannelHandler childHandler() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childHandler
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.util.Map childOptions() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap.copiedMap
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childOptions
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    final java.util.Map childAttrs() {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap.copiedMap
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.childAttrs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final io.netty.bootstrap.ServerBootstrapConfig config() {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrapConfig config() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap clone() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap validate() {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap.validate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public io.netty.bootstrap.AbstractBootstrap group(io.netty.channel.EventLoopGroup arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap.group
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
        // Байткод инструкций: 3
        // Вызовы методов: io.netty.bootstrap.ServerBootstrap.clone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.bootstrap.ServerBootstrapConfig access$000(io.netty.bootstrap.ServerBootstrap arg0) {
        // Байткод инструкций: 3
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.config
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static io.netty.util.internal.logging.InternalLogger access$100() {
        // Байткод инструкций: 2
        // Доступ к полям: io.netty.bootstrap.ServerBootstrap.logger
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
