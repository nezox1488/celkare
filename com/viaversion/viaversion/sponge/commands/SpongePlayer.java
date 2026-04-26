package com.viaversion.viaversion.sponge.commands;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/sponge/commands/SpongePlayer.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SpongePlayer implements com.viaversion.viaversion.api.command.ViaCommandSender {

    // ========== ПОЛЯ ==========
    private final org.spongepowered.api.entity.living.player.server.ServerPlayer player;

    // ========== МЕТОДЫ ==========

    public SpongePlayer(org.spongepowered.api.entity.living.player.server.ServerPlayer arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.sponge.commands.SpongePlayer.player
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasPermission(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.spongepowered.api.entity.living.player.server.ServerPlayer.hasPermission
        // Доступ к полям: com.viaversion.viaversion.sponge.commands.SpongePlayer.player
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void sendMessage(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.deserialize, org.spongepowered.api.entity.living.player.server.ServerPlayer.sendMessage
        // Доступ к полям: com.viaversion.viaversion.sponge.commands.SpongePlayer.player, com.viaversion.viaversion.SpongePlugin.LEGACY_SERIALIZER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID getUUID() {
        // Байткод инструкций: 4
        // Вызовы методов: org.spongepowered.api.entity.living.player.server.ServerPlayer.uniqueId
        // Доступ к полям: com.viaversion.viaversion.sponge.commands.SpongePlayer.player
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 9
        // Вызовы методов: org.spongepowered.api.entity.living.player.server.ServerPlayer.friendlyIdentifier, org.spongepowered.api.entity.living.player.server.ServerPlayer.identifier, java.util.Optional.orElse
        // Доступ к полям: com.viaversion.viaversion.sponge.commands.SpongePlayer.player
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
