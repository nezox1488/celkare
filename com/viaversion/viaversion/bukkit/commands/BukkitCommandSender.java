package com.viaversion.viaversion.bukkit.commands;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/bukkit/commands/BukkitCommandSender.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class BukkitCommandSender implements com.viaversion.viaversion.api.command.ViaCommandSender {

    // ========== ПОЛЯ ==========
    private final org.bukkit.command.CommandSender sender;

    // ========== МЕТОДЫ ==========

    public BukkitCommandSender(org.bukkit.command.CommandSender arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.viaversion.viaversion.bukkit.commands.BukkitCommandSender.sender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasPermission(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.bukkit.command.CommandSender.hasPermission
        // Доступ к полям: com.viaversion.viaversion.bukkit.commands.BukkitCommandSender.sender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void sendMessage(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: org.bukkit.command.CommandSender.sendMessage
        // Доступ к полям: com.viaversion.viaversion.bukkit.commands.BukkitCommandSender.sender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.UUID getUUID() {
        // Байткод инструкций: 14
        // Вызовы методов: org.bukkit.entity.Player.getUniqueId, com.viaversion.viaversion.bukkit.commands.BukkitCommandSender.getName, java.util.UUID.fromString
        // Доступ к полям: com.viaversion.viaversion.bukkit.commands.BukkitCommandSender.sender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getName() {
        // Байткод инструкций: 4
        // Вызовы методов: org.bukkit.command.CommandSender.getName
        // Доступ к полям: com.viaversion.viaversion.bukkit.commands.BukkitCommandSender.sender
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
