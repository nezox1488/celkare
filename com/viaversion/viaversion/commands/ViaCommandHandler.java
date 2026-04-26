package com.viaversion.viaversion.commands;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/commands/ViaCommandHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract class ViaCommandHandler implements com.viaversion.viaversion.api.command.ViaVersionCommand {

    // ========== ПОЛЯ ==========
    private final java.util.Map commandMap;

    // ========== МЕТОДЫ ==========

    protected ViaCommandHandler() {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, java.util.HashMap.<init>, com.viaversion.viaversion.commands.ViaCommandHandler.registerDefaults
        // Доступ к полям: com.viaversion.viaversion.commands.ViaCommandHandler.commandMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void registerSubCommand(com.viaversion.viaversion.api.command.ViaSubCommand arg0) {
        // Байткод инструкций: 46
        // Строковые константы: "^[a-z0-9_-]{3,15}$", " is not a valid sub-command na...", "ViaSubCommand " и еще 1
        // Вызовы методов: com.viaversion.viaversion.api.command.ViaSubCommand.name, java.lang.String.matches, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString
        // Доступ к полям: com.viaversion.viaversion.commands.ViaCommandHandler.commandMap, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hasSubCommand(java.lang.String arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.String.toLowerCase, java.util.Map.containsKey
        // Доступ к полям: com.viaversion.viaversion.commands.ViaCommandHandler.commandMap, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.viaversion.viaversion.api.command.ViaSubCommand getSubCommand(java.lang.String arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.String.toLowerCase, java.util.Map.get
        // Доступ к полям: com.viaversion.viaversion.commands.ViaCommandHandler.commandMap, java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean onCommand(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 72
        // Строковые константы: "&cThis command does not exist.", "&cYou are not allowed to use t...", "Usage: /viaversion "
        // Вызовы методов: com.viaversion.viaversion.commands.ViaCommandHandler.showHelp, com.viaversion.viaversion.commands.ViaCommandHandler.hasSubCommand, com.viaversion.viaversion.api.command.ViaSubCommand.color, com.viaversion.viaversion.api.command.ViaCommandSender.sendMessage, com.viaversion.viaversion.commands.ViaCommandHandler.getSubCommand и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List onTabComplete(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 110
        // Вызовы методов: com.viaversion.viaversion.commands.ViaCommandHandler.calculateAllowedCommands, java.util.ArrayList.<init>, java.lang.String.isEmpty, java.util.Set.iterator, java.util.Iterator.hasNext и другие...
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void showHelp(com.viaversion.viaversion.api.command.ViaCommandSender arg0) {
        // Байткод инструкций: 62
        // Строковые константы: "&cYou are not allowed to use t...", "&aViaVersion &c", "&6Commands:" и еще 1
        // Вызовы методов: com.viaversion.viaversion.commands.ViaCommandHandler.calculateAllowedCommands, java.util.Set.isEmpty, com.viaversion.viaversion.api.command.ViaSubCommand.color, com.viaversion.viaversion.api.command.ViaCommandSender.sendMessage, java.lang.StringBuilder.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.util.Set calculateAllowedCommands(com.viaversion.viaversion.api.command.ViaCommandSender arg0) {
        // Байткод инструкций: 32
        // Вызовы методов: java.util.HashSet.<init>, java.util.Map.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: com.viaversion.viaversion.commands.ViaCommandHandler.commandMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean hasPermission(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String arg1) {
        // Байткод инструкций: 13
        // Вызовы методов: com.viaversion.viaversion.api.command.ViaCommandSender.hasPermission
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void registerDefaults() {
        // Байткод инструкций: 46
        // Вызовы методов: com.viaversion.viaversion.commands.defaultsubs.ListSubCmd.<init>, com.viaversion.viaversion.commands.ViaCommandHandler.registerSubCommand, com.viaversion.viaversion.commands.defaultsubs.PPSSubCmd.<init>, com.viaversion.viaversion.commands.defaultsubs.DebugSubCmd.<init>, com.viaversion.viaversion.commands.defaultsubs.DumpSubCmd.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
