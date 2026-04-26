package com.viaversion.viaversion.commands.defaultsubs;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/commands/defaultsubs/DisplayLeaksSubCmd.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DisplayLeaksSubCmd extends com.viaversion.viaversion.api.command.ViaSubCommand {

    // ========== МЕТОДЫ ==========

    public DisplayLeaksSubCmd() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.command.ViaSubCommand.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 2
        // Строковые константы: "displayleaks"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String description() {
        // Байткод инструкций: 2
        // Строковые константы: "Try to hunt memory leaks!"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean execute(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 28
        // Строковые константы: "&6Leak detector is now %s", "&aenabled", "&cdisabled"
        // Вызовы методов: io.netty.util.ResourceLeakDetector.getLevel, io.netty.util.ResourceLeakDetector.setLevel, com.viaversion.viaversion.commands.defaultsubs.DisplayLeaksSubCmd.sendMessage
        // Доступ к полям: io.netty.util.ResourceLeakDetector$Level.PARANOID, io.netty.util.ResourceLeakDetector$Level.DISABLED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
