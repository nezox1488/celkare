package baritone.behavior.impl;

// Декомпилировано с демаппингом из: baritone/behavior/impl/InventoryBehavior.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class InventoryBehavior extends baritone.behavior.Behavior implements baritone.api.utils.Helper {

    // ========== ПОЛЯ ==========
    int[] lastTickRequestedMove;
    int ticksSinceLastInventoryMove;

    // ========== МЕТОДЫ ==========

    public boolean attemptToPutOnHotbar(int arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.behavior.impl.InventoryBehavior.getTempHotbarSlot, java.util.OptionalInt.isPresent, java.util.OptionalInt.getAsInt, baritone.behavior.impl.InventoryBehavior.requestSwapWithHotBar
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public InventoryBehavior(baritone.Baritone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.behavior.Behavior.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private int firstValidThrowaway() {
        // Байткод инструкций: 38
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.xT.size, baritone.Baritone.settings, switch.xT.get, switch.VB.package
        // Доступ к полям: baritone.behavior.impl.InventoryBehavior.ctx, switch.qs.this, switch.Ys.class, baritone.api.Settings.acceptableThrowawayItems, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean selectThrowawayForLocation(boolean arg0, int arg1, int arg2, int arg3) {
        // Байткод инструкций: 65
        // Вызовы методов: baritone.Baritone.getBuilderProcess, baritone.utils.BlockStateInterface.get0, baritone.process.BuilderProcess.placeAt, baritone.behavior.impl.InventoryBehavior.throwaway, baritone.Baritone.settings и другие...
        // Доступ к полям: baritone.behavior.impl.InventoryBehavior.baritone, baritone.Baritone.bsi, baritone.api.Settings.acceptableThrowawayItems, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$selectThrowawayForLocation$2(switch.sP arg0, switch.VB arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: switch.VB.package, switch.ho.transient, switch.sP.default, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void onTick(baritone.api.event.events.TickEvent arg0) {
        // Байткод инструкций: 89
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.api.event.events.TickEvent.getType, baritone.api.utils.IPlayerContext.player, baritone.behavior.impl.InventoryBehavior.firstValidThrowaway и другие...
        // Доступ к полям: baritone.api.Settings.allowInventory, baritone.api.Settings$Setting.value, baritone.api.event.events.TickEvent$Type.OUT, baritone.behavior.impl.InventoryBehavior.ctx, switch.qs.this
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean throwaway(boolean arg0, java.util.function.Predicate arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.Baritone.settings, java.lang.Boolean.booleanValue, baritone.behavior.impl.InventoryBehavior.throwaway
        // Доступ к полям: baritone.api.Settings.allowInventory, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean lambda$selectThrowawayForLocation$1(switch.sP arg0, switch.VB arg1) {
        // Байткод инструкций: 59
        // Вызовы методов: switch.VB.package, switch.ho.transient, baritone.api.utils.IPlayerContext.world, baritone.api.utils.IPlayerContext.player, switch.Ay.ai и другие...
        // Доступ к полям: baritone.behavior.impl.InventoryBehavior.ctx, switch.sM.class, switch.adt.float, switch.adt.volatile, switch.adt.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.OptionalInt getTempHotbarSlot(java.util.function.Predicate arg0) {
        // Байткод инструкций: 81
        // Вызовы методов: java.util.ArrayList.<init>, baritone.api.utils.IPlayerContext.player, switch.xT.get, switch.VB.case, java.lang.Integer.valueOf и другие...
        // Доступ к полям: baritone.behavior.impl.InventoryBehavior.ctx, switch.qs.this, switch.Ys.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean requestSwapWithHotBar(int arg0, int arg1) {
        // Байткод инструкций: 84
        // Строковые константы: "Inventory move requested but d..."
        // Вызовы методов: baritone.Baritone.settings, java.lang.Integer.intValue, baritone.behavior.impl.InventoryBehavior.logDebug, java.lang.Boolean.booleanValue, baritone.Baritone.getInventoryPauserProcess и другие...
        // Доступ к полям: baritone.behavior.impl.InventoryBehavior.lastTickRequestedMove, baritone.behavior.impl.InventoryBehavior.ticksSinceLastInventoryMove, baritone.api.Settings.ticksBetweenInventoryMoves, baritone.api.Settings$Setting.value, baritone.api.Settings.inventoryMoveOnlyIfStationary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$hasGenericThrowaway$0(switch.PM arg0, switch.VB arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: switch.VB.package, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean throwaway(boolean arg0, java.util.function.Predicate arg1, boolean arg2) {
        // Байткод инструкций: 146
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.xT.get, java.util.function.Predicate.test, java.lang.Integer.valueOf, switch.VB.case и другие...
        // Доступ к полям: baritone.behavior.impl.InventoryBehavior.ctx, switch.qs.this, switch.Ys.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasGenericThrowaway() {
        // Байткод инструкций: 27
        // Вызовы методов: baritone.Baritone.settings, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.behavior.impl.InventoryBehavior.throwaway
        // Доступ к полям: baritone.api.Settings.acceptableThrowawayItems, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static boolean lambda$selectThrowawayForLocation$3(switch.PM arg0, switch.VB arg1) {
        // Байткод инструкций: 5
        // Вызовы методов: switch.VB.package, java.lang.Object.equals
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private int bestToolAgainst(switch.zC arg0, java.lang.Class arg1) {
        // Байткод инструкций: 80
        // Числовые константы: -1.0
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.xT.size, switch.xT.get, switch.VB.case, baritone.Baritone.settings и другие...
        // Доступ к полям: baritone.behavior.impl.InventoryBehavior.ctx, switch.qs.this, switch.Ys.class, baritone.api.Settings.itemSaver, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

}
