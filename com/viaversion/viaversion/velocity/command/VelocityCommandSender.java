package com.viaversion.viaversion.velocity.command;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/command/VelocityCommandSender.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityCommandSender implements com.viaversion.viaversion.api.command.ViaCommandSender {

    // ========== ПОЛЯ ==========
    private final com.velocitypowered.api.command.CommandSource source;

    // ========== МЕТОДЫ ==========

    public VelocityCommandSender(com.velocitypowered.api.command.CommandSource arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.velocity.command.VelocityCommandSender.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasPermission(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.velocitypowered.api.command.CommandSource.hasPermission
        // Доступ к полям: com.viaversion.viaversion.velocity.command.VelocityCommandSender.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void sendMessage(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.deserialize, com.velocitypowered.api.command.CommandSource.sendMessage
        // Доступ к полям: com.viaversion.viaversion.velocity.command.VelocityCommandSender.source, com.viaversion.viaversion.VelocityPlugin.COMPONENT_SERIALIZER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID getUUID() {
        // Байткод инструкций: 14
        // Вызовы методов: com.velocitypowered.api.proxy.Player.getUniqueId, com.viaversion.viaversion.velocity.command.VelocityCommandSender.getName, java.util.UUID.fromString
        // Доступ к полям: com.viaversion.viaversion.velocity.command.VelocityCommandSender.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 12
        // Строковые константы: "?"
        // Вызовы методов: com.velocitypowered.api.proxy.Player.getUsername
        // Доступ к полям: com.viaversion.viaversion.velocity.command.VelocityCommandSender.source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
