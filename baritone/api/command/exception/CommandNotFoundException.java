package baritone.api.command.exception;

// Декомпилировано с демаппингом из: baritone/api/command/exception/CommandNotFoundException.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class CommandNotFoundException extends baritone.api.command.exception.CommandException {

    // ========== ПОЛЯ ==========
    public final java.lang.String command;

    // ========== МЕТОДЫ ==========

    public CommandNotFoundException(java.lang.String arg0) {
        // Байткод инструкций: 14
        // Строковые константы: "Команда не найдена: %s"
        // Вызовы методов: java.lang.String.format, baritone.api.command.exception.CommandException.<init>
        // Доступ к полям: baritone.api.command.exception.CommandNotFoundException.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void handle(baritone.api.command.ICommand arg0, java.util.List arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.command.exception.CommandNotFoundException.getMessage, baritone.api.utils.Helper.logDirect
        // Доступ к полям: baritone.api.utils.Helper.HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
