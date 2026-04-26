package com.viaversion.viaversion.velocity.command.subs;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/command/subs/ProbeSubCmd.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class ProbeSubCmd extends com.viaversion.viaversion.api.command.ViaSubCommand {

    // ========== МЕТОДЫ ==========

    public ProbeSubCmd() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.api.command.ViaSubCommand.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String name() {
        // Байткод инструкций: 2
        // Строковые константы: "probe"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String description() {
        // Байткод инструкций: 18
        // Строковые константы: "Forces ViaVersion to scan serv...", "", "(Also happens at an interval)"
        // Вызовы методов: java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, com.viaversion.viaversion.api.Via.getConfig, com.viaversion.viaversion.velocity.platform.VelocityViaConfig.getVelocityPingInterval, java.lang.StringBuilder.toString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean execute(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1) {
        // Байткод инструкций: 10
        // Строковые константы: "&6Started searching for protoc..."
        // Вызовы методов: com.viaversion.viaversion.api.Via.proxyPlatform, com.viaversion.viaversion.api.platform.ViaServerProxyPlatform.protocolDetectorService, com.viaversion.viaversion.api.platform.ProtocolDetectorService.probeAllServers, com.viaversion.viaversion.velocity.command.subs.ProbeSubCmd.sendMessage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
