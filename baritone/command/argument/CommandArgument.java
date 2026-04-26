package baritone.command.argument;

// Декомпилировано с демаппингом из: baritone/command/argument/CommandArgument.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

class CommandArgument implements baritone.api.command.argument.ICommandArgument {

    // ========== ПОЛЯ ==========
    private final java.lang.String rawRest;
    private final int index;
    private final java.lang.String value;

    // ========== МЕТОДЫ ==========

    public java.lang.String getValue() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.command.argument.CommandArgument.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAs(java.lang.Class arg0, java.lang.Class arg1, java.lang.Object arg2) throws baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.command.argparser.ArgParserManager.parseStated
        // Доступ к полям: baritone.command.argparser.ArgParserManager.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getIndex() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.command.argument.CommandArgument.index
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean method1(java.lang.Class arg0, java.lang.Class arg1, java.lang.Object arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.command.argument.CommandArgument.getAs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    CommandArgument(int arg0, java.lang.String arg1, java.lang.String arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.command.argument.CommandArgument.index, baritone.command.argument.CommandArgument.value, baritone.command.argument.CommandArgument.rawRest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getAs(java.lang.Class arg0) throws baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argparser.ArgParserManager.parseStateless
        // Доступ к полям: baritone.command.argparser.ArgParserManager.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private baritone.api.command.exception.CommandInvalidTypeException lambda$getEnum$1(java.lang.Class arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: java.lang.Class.getSimpleName, baritone.api.command.exception.CommandInvalidTypeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Enum getEnum(java.lang.Class arg0) throws baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 14
        // Вызовы методов: java.lang.Class.getEnumConstants, java.util.stream.Stream.of, java.util.stream.Stream.filter, java.util.stream.Stream.findFirst, java.util.Optional.orElseThrow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getRawRest() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.command.argument.CommandArgument.rawRest
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean method1(java.lang.Class arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.command.argument.CommandArgument.getAs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean lambda$getEnum$0(java.lang.Enum arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: java.lang.Enum.name, java.lang.String.equalsIgnoreCase
        // Доступ к полям: baritone.command.argument.CommandArgument.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
