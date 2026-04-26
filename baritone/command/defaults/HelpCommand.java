package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/HelpCommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class HelpCommand extends baritone.api.command.Command {

    // ========== МЕТОДЫ ==========

    public java.lang.String getShortDesc() {
        // Байткод инструкций: 2
        // Строковые константы: "Просмотр всех команд"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.List getLongDesc() {
        // Байткод инструкций: 20
        // Строковые константы: "С помощью этой команды вы може...", "Использование:", "> help - Перечисляет все коман..." и еще 1
        // Вызовы методов: java.util.Arrays.asList
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void lambda$execute$0(baritone.api.command.ICommand arg0) {
        // Байткод инструкций: 116
        // Строковые константы: "/", "", "\n"
        // Вызовы методов: baritone.api.command.ICommand.hiddenFromHelp, baritone.api.command.ICommand.getNames, java.lang.String.join, java.util.List.get, baritone.api.command.ICommand.getShortDesc и другие...
        // Доступ к полям: switch.aek.protected, switch.aek.catch, switch.aek.native, switch.aeq$class.volatile, switch.aep$class.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hiddenFromHelp() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 50
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.command.argument.IArgConsumer.hasAny, baritone.api.command.argument.IArgConsumer.is, baritone.api.IBaritone.getCommandManager, baritone.api.command.manager.ICommandManager.getRegistry
        // Доступ к полям: baritone.command.defaults.HelpCommand.baritone, baritone.api.Settings.prefix, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.hasExactlyOne, baritone.api.command.helpers.TabCompleteHelper.<init>, baritone.api.IBaritone.getCommandManager, baritone.api.command.helpers.TabCompleteHelper.addCommands, baritone.api.command.argument.IArgConsumer.getString
        // Доступ к полям: baritone.command.defaults.HelpCommand.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public HelpCommand(baritone.api.IBaritone arg0) {
        // Байткод инструкций: 10
        // Строковые константы: "help"
        // Вызовы методов: baritone.api.command.Command.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
