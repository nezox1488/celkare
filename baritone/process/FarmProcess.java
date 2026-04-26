package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/FarmProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class FarmProcess extends baritone.utils.BaritoneProcessHelper implements baritone.api.process.IFarmProcess {

    // ========== ПОЛЯ ==========
    private static final java.util.List FARMLAND_PLANTABLE;
    private java.util.List locations;
    private switch.acA center;
    private boolean active;
    private int range;
    private static final java.util.List PICKUP_DROPPED;
    private int tickCount;

    // ========== МЕТОДЫ ==========

    private void lambda$onTick$0(java.util.ArrayList arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.cache.WorldScanner.scanChunkRadius
        // Доступ к полям: baritone.cache.WorldScanner.INSTANCE, baritone.process.FarmProcess.ctx, baritone.process.FarmProcess.locations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.String displayName0() {
        // Байткод инструкций: 2
        // Строковые константы: "Farming"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isActive() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.process.FarmProcess.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isNetherWart(switch.VB arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: switch.VB.case, switch.VB.package, java.lang.Object.equals
        // Доступ к полям: switch.sK.ef
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean readyForHarvest(switch.afp arg0, switch.acA arg1, switch.sP arg2) {
        // Байткод инструкций: 32
        // Вызовы методов: baritone.process.FarmProcess$Harvest.values, switch.sP.default, baritone.process.FarmProcess$Harvest.readyToHarvest
        // Доступ к полям: baritone.process.FarmProcess$Harvest.block
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean isPlantable(switch.VB arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: switch.VB.package, java.util.List.contains
        // Доступ к полям: baritone.process.FarmProcess.FARMLAND_PLANTABLE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void farm(int arg0, switch.acA arg1) {
        // Байткод инструкций: 24
        // Вызовы методов: baritone.Baritone.getPlayerContext, baritone.api.utils.IPlayerContext.playerFeet
        // Доступ к полям: baritone.process.FarmProcess.baritone, baritone.process.FarmProcess.center, baritone.process.FarmProcess.range, baritone.process.FarmProcess.active, baritone.process.FarmProcess.locations
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean isBoneMeal(switch.VB arg0) {
        // Байткод инструкций: 14
        // Вызовы методов: switch.VB.case, switch.VB.package, java.lang.Object.equals
        // Доступ к полям: switch.sK.cz
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1) {
        // Байткод инструкций: 658
        // Строковые константы: "Farm failed", "Farm failed"
        // Числовые константы: 0.5, 0.5, 0.1
        // Вызовы методов: java.util.ArrayList.<init>, baritone.process.FarmProcess$Harvest.values, java.util.ArrayList.add, baritone.Baritone.settings, java.lang.Boolean.booleanValue и другие...
        // Доступ к полям: baritone.process.FarmProcess$Harvest.block, baritone.api.Settings.replantCrops, baritone.api.Settings$Setting.value, switch.wy.iG, baritone.api.Settings.replantNetherWart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void onLostControl() {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.onLostControl
        // Доступ к полям: baritone.process.FarmProcess.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public FarmProcess(baritone.Baritone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
