package baritone.api.command.exception;

// Декомпилировано с демаппингом из: baritone/api/command/exception/CommandInvalidArgumentException.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract class CommandInvalidArgumentException extends baritone.api.command.exception.CommandErrorMessageException {

    // ========== ПОЛЯ ==========
    public final baritone.api.command.argument.ICommandArgument arg;

    // ========== МЕТОДЫ ==========

    protected CommandInvalidArgumentException(baritone.api.command.argument.ICommandArgument arg0, java.lang.String arg1, java.lang.Throwable arg2) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.command.exception.CommandInvalidArgumentException.formatMessage, baritone.api.command.exception.CommandErrorMessageException.<init>
        // Доступ к полям: baritone.api.command.exception.CommandInvalidArgumentException.arg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    protected CommandInvalidArgumentException(baritone.api.command.argument.ICommandArgument arg0, java.lang.String arg1) {
        // Байткод инструкций: 9
        // Вызовы методов: baritone.api.command.exception.CommandInvalidArgumentException.formatMessage, baritone.api.command.exception.CommandErrorMessageException.<init>
        // Доступ к полям: baritone.api.command.exception.CommandInvalidArgumentException.arg
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String formatMessage(baritone.api.command.argument.ICommandArgument arg0, java.lang.String arg1) {
        // Байткод инструкций: 25
        // Строковые константы: "Ошибка при аргументе #%s: %s", "<unknown>"
        // Вызовы методов: baritone.api.command.argument.ICommandArgument.getIndex, java.lang.Integer.toString, java.lang.String.format
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
