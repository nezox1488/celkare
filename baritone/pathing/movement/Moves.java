package baritone.pathing.movement;

// Декомпилировано с демаппингом из: baritone/pathing/movement/Moves.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract enum Moves extends java.lang.Enum {

    // ========== ПОЛЯ ==========
    public static final baritone.pathing.movement.Moves TRAVERSE_WEST;
    public final int xOffset;
    public static final baritone.pathing.movement.Moves DIAGONAL_SOUTHWEST;
    public static final baritone.pathing.movement.Moves TRAVERSE_NORTH;
    public static final baritone.pathing.movement.Moves PILLAR;
    public static final baritone.pathing.movement.Moves DESCEND_EAST;
    public static final baritone.pathing.movement.Moves PARKOUR_EAST;
    public final int yOffset;
    public static final baritone.pathing.movement.Moves DIAGONAL_NORTHEAST;
    public static final baritone.pathing.movement.Moves DIAGONAL_SOUTHEAST;
    private static final baritone.pathing.movement.Moves[] $VALUES;
    public final boolean dynamicXZ;
    public final int zOffset;
    public static final baritone.pathing.movement.Moves PARKOUR_NORTH;
    public static final baritone.pathing.movement.Moves TRAVERSE_SOUTH;
    public static final baritone.pathing.movement.Moves ASCEND_WEST;
    public static final baritone.pathing.movement.Moves DESCEND_SOUTH;
    public static final baritone.pathing.movement.Moves DOWNWARD;
    public static final baritone.pathing.movement.Moves DESCEND_NORTH;
    public static final baritone.pathing.movement.Moves PARKOUR_SOUTH;
    public static final baritone.pathing.movement.Moves PARKOUR_WEST;
    public static final baritone.pathing.movement.Moves ASCEND_NORTH;
    public final boolean dynamicY;
    public static final baritone.pathing.movement.Moves DESCEND_WEST;
    public static final baritone.pathing.movement.Moves ASCEND_SOUTH;
    public static final baritone.pathing.movement.Moves DIAGONAL_NORTHWEST;
    public static final baritone.pathing.movement.Moves ASCEND_EAST;
    public static final baritone.pathing.movement.Moves TRAVERSE_EAST;

    // ========== МЕТОДЫ ==========

    public static baritone.pathing.movement.Moves valueOf(java.lang.String arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: java.lang.Enum.valueOf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void apply(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3, baritone.utils.pathing.MutableMoveResult arg4) {
        // Байткод инструкций: 39
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>, baritone.pathing.movement.Moves.cost
        // Доступ к полям: baritone.pathing.movement.Moves.dynamicXZ, baritone.pathing.movement.Moves.dynamicY, baritone.pathing.movement.Moves.xOffset, baritone.utils.pathing.MutableMoveResult.x, baritone.pathing.movement.Moves.yOffset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static baritone.pathing.movement.Moves[] $values() {
        // Байткод инструкций: 91
        // Доступ к полям: baritone.pathing.movement.Moves.DOWNWARD, baritone.pathing.movement.Moves.PILLAR, baritone.pathing.movement.Moves.TRAVERSE_NORTH, baritone.pathing.movement.Moves.TRAVERSE_SOUTH, baritone.pathing.movement.Moves.TRAVERSE_EAST
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract baritone.pathing.movement.Movement apply0(baritone.pathing.movement.CalculationContext arg0, baritone.api.utils.BetterBlockPos arg1);

    Moves(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.pathing.movement.Moves.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double cost(baritone.pathing.movement.CalculationContext arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 4
        // Вызовы методов: java.lang.UnsupportedOperationException.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static baritone.pathing.movement.Moves[] values() {
        // Байткод инструкций: 4
        // Вызовы методов: [Lbaritone.pathing.movement.Moves;.clone
        // Доступ к полям: baritone.pathing.movement.Moves.$VALUES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    Moves(java.lang.String arg0, int arg1, int arg2, int arg3, int arg4, boolean arg5, boolean arg6) {
        // Байткод инструкций: 20
        // Вызовы методов: java.lang.Enum.<init>
        // Доступ к полям: baritone.pathing.movement.Moves.xOffset, baritone.pathing.movement.Moves.yOffset, baritone.pathing.movement.Moves.zOffset, baritone.pathing.movement.Moves.dynamicXZ, baritone.pathing.movement.Moves.dynamicY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
