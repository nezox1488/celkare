package com.viaversion.viaversion.sponge.commands;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/sponge/commands/SpongeCommandHandler.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public class SpongeCommandHandler extends com.viaversion.viaversion.commands.ViaCommandHandler implements org.spongepowered.api.command.Command$Raw {

    // ========== МЕТОДЫ ==========

    public SpongeCommandHandler() {
        // Байткод инструкций: 3
        // Вызовы методов: com.viaversion.viaversion.commands.ViaCommandHandler.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public org.spongepowered.api.command.CommandResult process(org.spongepowered.api.command.CommandCause arg0, org.spongepowered.api.command.parameter.ArgumentReader$Mutable arg1) {
        // Байткод инструкций: 24
        // Строковые константы: " "
        // Вызовы методов: org.spongepowered.api.command.parameter.ArgumentReader$Mutable.input, java.lang.String.length, java.lang.String.split, com.viaversion.viaversion.sponge.commands.SpongeCommandSender.<init>, com.viaversion.viaversion.sponge.commands.SpongeCommandHandler.onCommand
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List complete(org.spongepowered.api.command.CommandCause arg0, org.spongepowered.api.command.parameter.ArgumentReader$Mutable arg1) {
        // Байткод инструкций: 20
        // Строковые константы: " "
        // Вызовы методов: org.spongepowered.api.command.parameter.ArgumentReader$Mutable.input, java.lang.String.split, com.viaversion.viaversion.sponge.commands.SpongeCommandSender.<init>, com.viaversion.viaversion.sponge.commands.SpongeCommandHandler.onTabComplete, java.util.List.stream
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean canExecute(org.spongepowered.api.command.CommandCause arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "viaversion.admin"
        // Вызовы методов: org.spongepowered.api.command.CommandCause.hasPermission
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Optional shortDescription(org.spongepowered.api.command.CommandCause arg0) {
        // Байткод инструкций: 4
        // Строковые константы: "Shows ViaVersion Version and m..."
        // Вызовы методов: net.kyori.adventure.text.Component.text, java.util.Optional.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional extendedDescription(org.spongepowered.api.command.CommandCause arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: com.viaversion.viaversion.sponge.commands.SpongeCommandHandler.shortDescription
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional help(org.spongepowered.api.command.CommandCause arg0) {
        // Байткод инструкций: 2
        // Вызовы методов: java.util.Optional.empty
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public net.kyori.adventure.text.Component usage(org.spongepowered.api.command.CommandCause arg0) {
        // Байткод инструкций: 3
        // Строковые константы: "Usage /viaversion"
        // Вызовы методов: net.kyori.adventure.text.Component.text
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
