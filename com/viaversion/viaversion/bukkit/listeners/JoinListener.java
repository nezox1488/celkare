package com.viaversion.viaversion.bukkit.listeners;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/listeners/JoinListener.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class JoinListener implements org.bukkit.event.Listener {

    // ========== ПОЛЯ ==========
    private static final java.lang.reflect.Method GET_HANDLE;
    private static final java.lang.reflect.Field CONNECTION;
    private static final java.lang.reflect.Field NETWORK_MANAGER;
    private static final java.lang.reflect.Field CHANNEL;

    // ========== МЕТОДЫ ==========

    public JoinListener() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.reflect.Field findField(java.lang.Class arg0, java.lang.String[] arg1) throws java.lang.NoSuchFieldException {
        // Байткод инструкций: 53
        // Вызовы методов: java.lang.Class.getDeclaredFields, java.lang.reflect.Field.getType, java.lang.Class.getSimpleName, java.lang.String.equals, java.lang.NoSuchFieldException.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onJoin(org.bukkit.event.player.PlayerJoinEvent arg0) {
        // Байткод инструкций: 61
        // Строковые константы: "Could not find UserConnection ..."
        // Вызовы методов: org.bukkit.event.player.PlayerJoinEvent.getPlayer, com.viaversion.viaversion.bukkit.listeners.JoinListener.getChannel, com.viaversion.viaversion.api.Via.getPlatform, com.viaversion.viaversion.api.platform.ViaPlatform.getLogger, java.util.logging.Logger.log и другие...
        // Доступ к полям: com.viaversion.viaversion.bukkit.listeners.JoinListener.CHANNEL, java.util.logging.Level.WARNING
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private com.viaversion.viaversion.api.connection.UserConnection getUserConnection(io.netty.channel.Channel arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: io.netty.channel.Channel.pipeline, io.netty.channel.ChannelPipeline.get, com.viaversion.viaversion.bukkit.handlers.BukkitEncodeHandler.connection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private io.netty.channel.Channel getChannel(org.bukkit.entity.Player arg0) throws java.lang.Exception {
        // Байткод инструкций: 19
        // Вызовы методов: java.lang.reflect.Method.invoke, java.lang.reflect.Field.get
        // Доступ к полям: com.viaversion.viaversion.bukkit.listeners.JoinListener.GET_HANDLE, com.viaversion.viaversion.bukkit.listeners.JoinListener.CONNECTION, com.viaversion.viaversion.bukkit.listeners.JoinListener.NETWORK_MANAGER, com.viaversion.viaversion.bukkit.listeners.JoinListener.CHANNEL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.lang.String lambda$onJoin$0(org.bukkit.entity.Player arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "Could not find Channel for log..."
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, org.bukkit.entity.Player.getUniqueId, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
