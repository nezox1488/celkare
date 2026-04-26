package com.viaversion.viaversion.commands.defaultsubs;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/commands/defaultsubs/DebugSubCmd.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DebugSubCmd extends com.viaversion.viaversion.api.command.ViaSubCommand {

    // ========== МЕТОДЫ ==========

    public DebugSubCmd() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.command.ViaSubCommand.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 2
        // Строковые константы: "debug"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String description() {
        // Байткод инструкций: 2
        // Строковые константы: "Toggle debug mode"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean execute(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 154
        // Строковые константы: "&6Debug mode is now %s", "&aenabled", "&cdisabled" и еще 10
        // Вызовы методов: com.viaversion.viaversion.api.Via.getManager, com.viaversion.viaversion.api.ViaManager.debugHandler, com.viaversion.viaversion.api.debug.DebugHandler.enabled, com.viaversion.viaversion.api.debug.DebugHandler.setEnabled, com.viaversion.viaversion.commands.defaultsubs.DebugSubCmd.sendMessage и другие...
        // Доступ к полям: java.util.Locale.ROOT
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List onTabComplete(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 27
        // Строковые константы: "clear", "logposttransform", "add" и еще 1
        // Вызовы методов: java.util.Arrays.asList, java.util.Collections.emptyList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
