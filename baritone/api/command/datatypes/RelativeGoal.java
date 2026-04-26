package baritone.api.command.datatypes;

// Декомпилировано с демаппингом из: baritone/api/command/datatypes/RelativeGoal.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final enum RelativeGoal extends java.lang.Enum implements baritone.api.command.datatypes.IDatatypePost {

    // ========== ПОЛЯ ==========
    private static final baritone.api.command.datatypes.RelativeGoal[] $VALUES;
    public static final baritone.api.command.datatypes.RelativeGoal INSTANCE;

    // ========== МЕТОДЫ ==========

    private static baritone.api.command.datatypes.RelativeGoal[] $values() {
        // Байткод инструкций: 7
        // Доступ к полям: baritone.api.command.datatypes.RelativeGoal.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.command.datatypes.RelativeGoal valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabComplete(baritone.api.command.datatypes.IDatatypeContext arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.command.datatypes.IDatatypeContext.getConsumer, baritone.api.command.argument.IArgConsumer.tabCompleteDatatype
        // Доступ к полям: baritone.api.command.datatypes.RelativeCoordinate.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object apply(baritone.api.command.datatypes.IDatatypeContext arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.api.command.datatypes.RelativeGoal.apply
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private RelativeGoal(java.lang.String arg0, int arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.pathing.goals.Goal apply(baritone.api.command.datatypes.IDatatypeContext arg0, baritone.api.utils.BetterBlockPos arg1) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 46
        // Вызовы методов: baritone.api.command.datatypes.IDatatypeContext.getConsumer, baritone.api.command.argument.IArgConsumer.peekDatatypePostOrNull, baritone.api.pathing.goals.GoalBlock.<init>
        // Доступ к полям: baritone.api.utils.BetterBlockPos.ORIGIN, baritone.api.command.datatypes.RelativeGoalBlock.INSTANCE, baritone.api.command.datatypes.RelativeGoalXZ.INSTANCE, baritone.api.command.datatypes.RelativeGoalYLevel.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static baritone.api.command.datatypes.RelativeGoal[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.api.command.datatypes.RelativeGoal;.clone
        // Доступ к полям: baritone.api.command.datatypes.RelativeGoal.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
