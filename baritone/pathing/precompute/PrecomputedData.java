package baritone.pathing.precompute;

// Декомпилировано с демаппингом из: baritone/pathing/precompute/PrecomputedData.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class PrecomputedData {

    // ========== ПОЛЯ ==========
    private static final int COMPLETED_MASK = 1;
    private final int[] data;
    private static final int FULLY_PASSABLE_MASK = 32;
    private static final int CAN_WALK_THROUGH_SPECIAL_MASK = 16;
    private static final int CAN_WALK_ON_SPECIAL_MASK = 4;
    private static final int CAN_WALK_THROUGH_MASK = 8;
    private static final int CAN_WALK_ON_MASK = 2;
    private static final int FULLY_PASSABLE_SPECIAL_MASK = 64;

    // ========== МЕТОДЫ ==========

    public boolean fullyPassable(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 41
        // Вызовы методов: switch.Ie.class, baritone.pathing.precompute.PrecomputedData.fillData, baritone.pathing.movement.MovementHelper.fullyPassablePosition
        // Доступ к полям: switch.zC.interface, baritone.pathing.precompute.PrecomputedData.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int fillData(int arg0, switch.sP arg1) {
        // Байткод инструкций: 70
        // Вызовы методов: baritone.pathing.movement.MovementHelper.canWalkOnBlockState, baritone.pathing.movement.MovementHelper.canWalkThroughBlockState, baritone.pathing.movement.MovementHelper.fullyPassableBlockState и другие...
        // Доступ к полям: baritone.pathing.precompute.Ternary.YES, baritone.pathing.precompute.Ternary.MAYBE, baritone.pathing.precompute.PrecomputedData.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean canWalkOn(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 41
        // Вызовы методов: switch.Ie.class, baritone.pathing.precompute.PrecomputedData.fillData, baritone.pathing.movement.MovementHelper.canWalkOnPosition
        // Доступ к полям: switch.zC.interface, baritone.pathing.precompute.PrecomputedData.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean canWalkThrough(baritone.utils.BlockStateInterface arg0, int arg1, int arg2, int arg3, switch.sP arg4) {
        // Байткод инструкций: 41
        // Вызовы методов: switch.Ie.class, baritone.pathing.precompute.PrecomputedData.fillData, baritone.pathing.movement.MovementHelper.canWalkThroughPosition
        // Доступ к полям: switch.zC.interface, baritone.pathing.precompute.PrecomputedData.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public PrecomputedData() {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Object.<init>, switch.Ie.class
        // Доступ к полям: switch.zC.interface, baritone.pathing.precompute.PrecomputedData.data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
