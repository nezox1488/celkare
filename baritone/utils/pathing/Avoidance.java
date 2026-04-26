package baritone.utils.pathing;

// Декомпилировано с демаппингом из: baritone/utils/pathing/Avoidance.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class Avoidance {

    // ========== ПОЛЯ ==========
    private final int radius;
    private final int centerY;
    private final int centerX;
    private final int radiusSq;
    private final int centerZ;
    private final double coefficient;

    // ========== МЕТОДЫ ==========

    private static boolean lambda$create$3(switch.yL arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: switch.DH.AJ
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static void lambda$create$0(java.util.List arg0, double arg1, switch.acA arg2) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.Baritone.settings, java.lang.Integer.intValue, baritone.utils.pathing.Avoidance.<init>, java.util.List.add
        // Доступ к полям: baritone.api.Settings.mobSpawnerAvoidanceRadius, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static void lambda$create$5(java.util.List arg0, double arg1, switch.yL arg2) {
        // Байткод инструкций: 15
        // Вызовы методов: switch.yL.FR, baritone.Baritone.settings, java.lang.Integer.intValue, baritone.utils.pathing.Avoidance.<init>, java.util.List.add
        // Доступ к полям: baritone.api.Settings.mobAvoidanceRadius, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.List create(baritone.api.utils.IPlayerContext arg0) {
        // Байткод инструкций: 69
        // Строковые константы: "mob_spawner"
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, java.util.Collections.emptyList, java.util.ArrayList.<init>, java.lang.Double.doubleValue и другие...
        // Доступ к полям: baritone.api.Settings.avoidance, baritone.api.Settings$Setting.value, baritone.api.Settings.mobSpawnerAvoidanceCoefficient, baritone.api.Settings.mobAvoidanceCoefficient, baritone.api.utils.BetterBlockPos.x
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double coefficient(int arg0, int arg1, int arg2) {
        // Байткод инструкций: 36
        // Доступ к полям: baritone.utils.pathing.Avoidance.centerX, baritone.utils.pathing.Avoidance.centerY, baritone.utils.pathing.Avoidance.centerZ, baritone.utils.pathing.Avoidance.radiusSq, baritone.utils.pathing.Avoidance.coefficient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public Avoidance(switch.acA arg0, double arg1, int arg2) {
        // Байткод инструкций: 11
        // Вызовы методов: switch.acA.getX, switch.acA.getY, switch.acA.getZ, baritone.utils.pathing.Avoidance.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$create$4(switch.yL arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: switch.Tl.aD
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$create$2(baritone.api.utils.IPlayerContext arg0, switch.yL arg1) {
        // Байткод инструкций: 17
        // Числовые константы: 0.5
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.Ay.hs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public Avoidance(int arg0, int arg1, int arg2, double arg3, int arg4) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.utils.pathing.Avoidance.centerX, baritone.utils.pathing.Avoidance.centerY, baritone.utils.pathing.Avoidance.centerZ, baritone.utils.pathing.Avoidance.coefficient, baritone.utils.pathing.Avoidance.radius
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void applySpherical(it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap arg0) {
        // Байткод инструкций: 79
        // Вызовы методов: baritone.api.utils.BetterBlockPos.longHash, it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap.get, it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap.put и другие...
        // Доступ к полям: baritone.utils.pathing.Avoidance.radius, baritone.utils.pathing.Avoidance.centerX, baritone.utils.pathing.Avoidance.centerY, baritone.utils.pathing.Avoidance.centerZ, baritone.utils.pathing.Avoidance.coefficient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static boolean lambda$create$1(switch.yL arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
