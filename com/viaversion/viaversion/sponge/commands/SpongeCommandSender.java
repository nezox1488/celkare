package com.viaversion.viaversion.sponge.commands;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/sponge/commands/SpongeCommandSender.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SpongeCommandSender implements com.viaversion.viaversion.api.command.ViaCommandSender {

    // ========== ПОЛЯ ==========
    private final org.spongepowered.api.command.CommandCause source;

    // ========== МЕТОДЫ ==========

    public SpongeCommandSender(org.spongepowered.api.command.CommandCause arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.sponge.commands.SpongeCommandSender.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasPermission(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.spongepowered.api.command.CommandCause.hasPermission
        // Доступ к полям: com.viaversion.viaversion.sponge.commands.SpongeCommandSender.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void sendMessage(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: net.kyori.adventure.identity.Identity.nil, net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.deserialize, org.spongepowered.api.command.CommandCause.sendMessage
        // Доступ к полям: com.viaversion.viaversion.sponge.commands.SpongeCommandSender.source, com.viaversion.viaversion.SpongePlugin.LEGACY_SERIALIZER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID getUUID() {
        // Байткод инструкций: 14
        // Вызовы методов: org.spongepowered.api.util.Identifiable.uniqueId, com.viaversion.viaversion.sponge.commands.SpongeCommandSender.getName, java.util.UUID.fromString
        // Доступ к полям: com.viaversion.viaversion.sponge.commands.SpongeCommandSender.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 9
        // Вызовы методов: org.spongepowered.api.command.CommandCause.friendlyIdentifier, org.spongepowered.api.command.CommandCause.identifier, java.util.Optional.orElse
        // Доступ к полям: com.viaversion.viaversion.sponge.commands.SpongeCommandSender.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
