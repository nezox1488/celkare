package baritone.api.command.datatypes;

// Декомпилировано с демаппингом из: baritone/api/command/datatypes/RelativeCoordinate.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum RelativeCoordinate extends java.lang.Enum implements baritone.api.command.datatypes.IDatatypePost {

    // ========== ПОЛЯ ==========
    private static final baritone.api.command.datatypes.RelativeCoordinate[] $VALUES;
    private static java.lang.String ScalesAliasRegex;
    private static java.util.regex.Pattern PATTERN;
    public static final baritone.api.command.datatypes.RelativeCoordinate INSTANCE;

    // ========== МЕТОДЫ ==========

    public java.lang.Object apply(baritone.api.command.datatypes.IDatatypeContext arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.command.datatypes.RelativeCoordinate.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RelativeCoordinate(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.stream.Stream tabComplete(baritone.api.command.datatypes.IDatatypeContext arg0) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 18
        // Строковые константы: "^(~|$)", "~"
        // Вызовы методов: baritone.api.command.datatypes.IDatatypeContext.getConsumer, baritone.api.command.argument.IArgConsumer.has, baritone.api.command.argument.IArgConsumer.getString, java.lang.String.matches, java.util.stream.Stream.of
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.command.datatypes.RelativeCoordinate valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.command.datatypes.RelativeCoordinate[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.api.command.datatypes.RelativeCoordinate;.clone
        // Доступ к полям: baritone.api.command.datatypes.RelativeCoordinate.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Double apply(baritone.api.command.datatypes.IDatatypeContext arg0, java.lang.Double arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 85
        // Строковые константы: "pattern doesn't match", "", "k" и еще 1
        // Числовые константы: 1000.0, 1000000.0
        // Вызовы методов: java.lang.Double.valueOf, baritone.api.command.datatypes.IDatatypeContext.getConsumer, baritone.api.command.argument.IArgConsumer.getString, java.util.regex.Pattern.matcher, java.util.regex.Matcher.matches и другие...
        // Доступ к полям: baritone.api.command.datatypes.RelativeCoordinate.PATTERN, baritone.api.command.datatypes.RelativeCoordinate.ScalesAliasRegex
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static baritone.api.command.datatypes.RelativeCoordinate[] $values() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.api.command.datatypes.RelativeCoordinate.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
