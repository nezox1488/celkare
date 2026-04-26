package com.viaversion.viaversion.commands.defaultsubs;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/commands/defaultsubs/DumpSubCmd.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class DumpSubCmd extends com.viaversion.viaversion.api.command.ViaSubCommand {

    // ========== МЕТОДЫ ==========

    public DumpSubCmd() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.command.ViaSubCommand.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 2
        // Строковые константы: "dump"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String description() {
        // Байткод инструкций: 2
        // Строковые константы: "Dump information about your se..."
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean execute(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 50
        // Строковые константы: "java.version", "os.name", "git-ViaVersion-4.5.1:58442ec1"
        // Вызовы методов: java.lang.System.getProperty, com.viaversion.viaversion.api.Via.getAPI, com.viaversion.viaversion.api.ViaAPI.getServerVersion, com.viaversion.viaversion.api.protocol.version.ServerProtocolVersion.lowestSupportedVersion, com.viaversion.viaversion.api.Via.getManager
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private java.lang.String getUrl(java.lang.String arg0) {
        // Байткод инструкций: 9
        // Строковые константы: "https://dump.viaversion.com/%s"
        // Вызовы методов: java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static java.lang.String access$000(com.viaversion.viaversion.commands.defaultsubs.DumpSubCmd arg0, java.lang.String arg1) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.commands.defaultsubs.DumpSubCmd.getUrl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
