package baritone.api.pathing.movement;

// Декомпилировано с демаппингом из: baritone/api/pathing/movement/ActionCosts.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ActionCosts {

    // ========== ПОЛЯ ==========
    public static final double FALL_0_25_BLOCKS_COST;
    public static final double LADDER_UP_ONE_COST = 8.51063829787234;
    public static final double FALL_1_25_BLOCKS_COST;
    public static final double SPRINT_ONE_BLOCK_COST = 3.563791874554526;
    public static final double CENTER_AFTER_FALL_COST = 0.9265693768820937;
    public static final double SNEAK_ONE_BLOCK_COST = 15.384615384615383;
    public static final double COST_INF = 1000000.0;
    public static final double[] FALL_N_BLOCKS_COST;
    public static final double WALK_OFF_BLOCK_COST = 3.7062775075283763;
    public static final double WALK_ONE_BLOCK_COST = 4.63284688441047;
    public static final double JUMP_ONE_BLOCK_COST;
    public static final double LADDER_DOWN_ONE_COST = 6.666666666666667;
    public static final double SPRINT_MULTIPLIER = 0.7692444761225944;
    public static final double WALK_ONE_OVER_SOUL_SAND_COST = 9.26569376882094;
    public static final double WALK_ONE_IN_WATER_COST = 9.09090909090909;

    // ========== МЕТОДЫ ==========

    public static double velocity(int arg0) {
        // Байткод инструкций: 9
        // Числовые константы: 0.98, -3.92
        // Вызовы методов: java.lang.Math.pow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double[] generateFallNBlocksCost() {
        // Байткод инструкций: 20
        // Вызовы методов: baritone.api.pathing.movement.ActionCosts.distanceToTicks
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static double distanceToTicks(double arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: baritone.api.pathing.movement.ActionCosts.velocity
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public static double oldFormula(double arg0) {
        // Байткод инструкций: 14
        // Числовые константы: -3.92, 99.0, 49.5, 0.98
        // Вызовы методов: java.lang.Math.pow
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

}
