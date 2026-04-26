package com.viaversion.viaversion.velocity.command;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/velocity/command/VelocityCommandHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class VelocityCommandHandler extends com.viaversion.viaversion.commands.ViaCommandHandler implements com.velocitypowered.api.command.SimpleCommand {

    // ========== МЕТОДЫ ==========

    public VelocityCommandHandler() {
        // Байткод инструкций: 16
        // Вызовы методов: com.viaversion.viaversion.commands.ViaCommandHandler.<init>, com.viaversion.viaversion.velocity.command.subs.ProbeSubCmd.<init>, com.viaversion.viaversion.velocity.command.VelocityCommandHandler.registerSubCommand, java.lang.Exception.printStackTrace
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void execute(com.velocitypowered.api.command.SimpleCommand$Invocation arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.velocitypowered.api.command.SimpleCommand$Invocation.source, com.viaversion.viaversion.velocity.command.VelocityCommandSender.<init>, com.velocitypowered.api.command.SimpleCommand$Invocation.arguments, com.viaversion.viaversion.velocity.command.VelocityCommandHandler.onCommand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.List suggest(com.velocitypowered.api.command.SimpleCommand$Invocation arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.velocitypowered.api.command.SimpleCommand$Invocation.source, com.viaversion.viaversion.velocity.command.VelocityCommandSender.<init>, com.velocitypowered.api.command.SimpleCommand$Invocation.arguments, com.viaversion.viaversion.velocity.command.VelocityCommandHandler.onTabComplete
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasPermission(com.velocitypowered.api.command.SimpleCommand$Invocation arg0) {
        // Байткод инструкций: 5
        // Строковые константы: "viaversion.admin"
        // Вызовы методов: com.velocitypowered.api.command.SimpleCommand$Invocation.source, com.velocitypowered.api.command.CommandSource.hasPermission
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasPermission(com.velocitypowered.api.command.CommandInvocation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.velocity.command.VelocityCommandHandler.hasPermission
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.List suggest(com.velocitypowered.api.command.CommandInvocation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.velocity.command.VelocityCommandHandler.suggest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void execute(com.velocitypowered.api.command.CommandInvocation arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: com.viaversion.viaversion.velocity.command.VelocityCommandHandler.execute
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
