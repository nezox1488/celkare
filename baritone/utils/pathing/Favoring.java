package baritone.utils.pathing;

// Декомпилировано с демаппингом из: baritone/utils/pathing/Favoring.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class Favoring {

    // ========== ПОЛЯ ==========
    private final it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap favorings;

    // ========== МЕТОДЫ ==========

    public Favoring(baritone.api.pathing.calc.IPath arg0, baritone.pathing.movement.CalculationContext arg1) {
        // Байткод инструкций: 28
        // Вызовы методов: java.lang.Object.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap.<init>, it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap.defaultReturnValue, baritone.api.pathing.calc.IPath.positions, java.util.List.forEach
        // Доступ к полям: baritone.utils.pathing.Favoring.favorings, baritone.pathing.movement.CalculationContext.backtrackCostFavoringCoefficient
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public double calculate(long arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap.get
        // Доступ к полям: baritone.utils.pathing.Favoring.favorings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public Favoring(baritone.api.utils.IPlayerContext arg0, baritone.api.pathing.calc.IPath arg1, baritone.pathing.movement.CalculationContext arg2) {
        // Байткод инструкций: 29
        // Вызовы методов: baritone.utils.pathing.Favoring.<init>, baritone.utils.pathing.Avoidance.create, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next
        // Доступ к полям: baritone.utils.pathing.Favoring.favorings, baritone.api.utils.Helper.HELPER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isEmpty() {
        // Байткод инструкций: 4
        // Вызовы методов: it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap.isEmpty
        // Доступ к полям: baritone.utils.pathing.Favoring.favorings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void lambda$new$0(double arg0, baritone.api.utils.BetterBlockPos arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.api.utils.BetterBlockPos.longHash, it.unimi.dsi.fastutil.longs.Long2DoubleOpenHashMap.put
        // Доступ к полям: baritone.utils.pathing.Favoring.favorings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
