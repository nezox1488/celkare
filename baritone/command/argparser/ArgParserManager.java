package baritone.command.argparser;

// Декомпилировано с демаппингом из: baritone/command/argparser/ArgParserManager.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum ArgParserManager extends java.lang.Enum implements baritone.api.command.argparser.IArgParserManager {

    // ========== ПОЛЯ ==========
    public final baritone.api.command.registry.Registry registry;
    public static final baritone.command.argparser.ArgParserManager INSTANCE;
    private static final baritone.command.argparser.ArgParserManager[] $VALUES;

    // ========== МЕТОДЫ ==========

    private static boolean lambda$getParserStateless$0(java.lang.Class arg0, baritone.api.command.argparser.IArgParser$Stateless arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.command.argparser.IArgParser$Stateless.getTarget, java.lang.Class.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$getParserStated$1(java.lang.Class arg0, baritone.api.command.argparser.IArgParser$Stated arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.command.argparser.IArgParser$Stated.getTarget, java.lang.Class.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static baritone.command.argparser.ArgParserManager[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.command.argparser.ArgParserManager;.clone
        // Доступ к полям: baritone.command.argparser.ArgParserManager.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.argparser.IArgParser$Stated getParserStated(java.lang.Class arg0, java.lang.Class arg1) {
        // Байткод инструкций: 32
        // Вызовы методов: baritone.api.command.registry.Registry.descendingStream, java.util.Objects.requireNonNull, java.util.stream.Stream.filter, java.util.stream.Stream.map, java.util.stream.Stream.findFirst
        // Доступ к полям: baritone.command.argparser.ArgParserManager.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseStated(java.lang.Class arg0, java.lang.Class arg1, baritone.api.command.argument.ICommandArgument arg2, java.lang.Object arg3) throws baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 28
        // Вызовы методов: baritone.command.argparser.ArgParserManager.getParserStated, baritone.api.command.exception.CommandNoParserForTypeException.<init>, baritone.api.command.argparser.IArgParser$Stated.parseArg, java.lang.Class.getSimpleName, baritone.api.command.exception.CommandInvalidTypeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.command.argparser.ArgParserManager[] $values() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.command.argparser.ArgParserManager.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.argparser.IArgParser$Stateless getParserStateless(java.lang.Class arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: baritone.api.command.registry.Registry.descendingStream, java.util.Objects.requireNonNull, java.util.stream.Stream.filter, java.util.stream.Stream.map, java.util.stream.Stream.findFirst
        // Доступ к полям: baritone.command.argparser.ArgParserManager.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private ArgParserManager(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Enum.<init>, baritone.api.command.registry.Registry.<init>, java.util.Objects.requireNonNull, java.util.List.forEach
        // Доступ к полям: baritone.command.argparser.ArgParserManager.registry, baritone.command.argparser.DefaultArgParsers.ALL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static baritone.command.argparser.ArgParserManager valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object parseStateless(java.lang.Class arg0, baritone.api.command.argument.ICommandArgument arg1) throws baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 26
        // Вызовы методов: baritone.command.argparser.ArgParserManager.getParserStateless, baritone.api.command.exception.CommandNoParserForTypeException.<init>, baritone.api.command.argparser.IArgParser$Stateless.parseArg, java.lang.Class.getSimpleName, baritone.api.command.exception.CommandInvalidTypeException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.registry.Registry getRegistry() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.command.argparser.ArgParserManager.registry
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static boolean lambda$getParserStated$2(java.lang.Class arg0, baritone.api.command.argparser.IArgParser$Stated arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.command.argparser.IArgParser$Stated.getStateType, java.lang.Class.isAssignableFrom
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
