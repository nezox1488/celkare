package com.viaversion.viaversion.sponge.platform;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/sponge/platform/SpongeViaInjector.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SpongeViaInjector extends com.viaversion.viaversion.platform.LegacyViaInjector {

    // ========== МЕТОДЫ ==========

    public SpongeViaInjector() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.platform.LegacyViaInjector.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getServerProtocolVersion() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 16
        // Строковые константы: "getProtocol"
        // Вызовы методов: org.spongepowered.api.Sponge.platform, org.spongepowered.api.Platform.minecraftVersion, java.lang.Object.getClass, java.lang.Class.getDeclaredMethod, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    protected java.lang.Object getServerConnection() throws java.lang.ReflectiveOperationException {
        // Байткод инструкций: 13
        // Строковые константы: "net.minecraft.server.Minecraft...", "getConnection"
        // Вызовы методов: java.lang.Class.forName, java.lang.Class.getDeclaredMethod, org.spongepowered.api.Sponge.server, java.lang.reflect.Method.invoke
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected com.viaversion.viaversion.platform.WrappedChannelInitializer createChannelInitializer(io.netty.channel.ChannelInitializer arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.sponge.handlers.SpongeChannelInitializer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected void blame(io.netty.channel.ChannelHandler arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Unable to find core component ..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.Object.getClass, java.lang.Class.getName, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String getEncoderName() {
        // Байткод инструкций: 2
        // Строковые константы: "encoder"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getDecoderName() {
        // Байткод инструкций: 2
        // Строковые константы: "decoder"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
