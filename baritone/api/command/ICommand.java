package baritone.api.command;

// Декомпилировано с демаппингом из: baritone/api/command/ICommand.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ICommand implements baritone.api.utils.Helper {

    // ========== МЕТОДЫ ==========

    public abstract java.util.List getNames();

    public abstract java.util.stream.Stream tabComplete(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException;

    public void onClickEvent() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean hiddenFromHelp() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract java.lang.String getShortDesc();

    public abstract void execute(java.lang.String arg0, baritone.api.command.argument.IArgConsumer arg1) throws baritone.api.command.exception.CommandException;

    public abstract java.util.List getLongDesc();

    public abstract baritone.api.command.exception.CommandException executeTest();

}
