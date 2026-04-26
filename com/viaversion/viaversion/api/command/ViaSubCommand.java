package com.viaversion.viaversion.api.command;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/command/ViaSubCommand.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ViaSubCommand {

    // ========== МЕТОДЫ ==========

    public ViaSubCommand() {
        // Байткод инструкций: 3
        // Вызовы методов: java.lang.Object.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract java.lang.String name();

    public abstract java.lang.String description();

    public java.lang.String usage() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.command.ViaSubCommand.name
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String permission() {
        // Байткод инструкций: 2
        // Строковые константы: "viaversion.admin"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract boolean execute(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1);

    public java.util.List onTabComplete(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static java.lang.String color(java.lang.String arg0) {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.util.ChatColorUtil.translateAlternateColorCodes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static void sendMessage(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String arg1, java.lang.Object[] arg2) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.String.format, com.viaversion.viaversion.api.command.ViaSubCommand.color, com.viaversion.viaversion.api.command.ViaCommandSender.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
