package baritone.process;

// Декомпилировано с демаппингом из: baritone/process/InventoryPauserProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class InventoryPauserProcess extends baritone.utils.BaritoneProcessHelper {

    // ========== ПОЛЯ ==========
    int ticksOfStationary;
    boolean safeToCancelLastTick;
    boolean pauseRequestedLastTick;

    // ========== МЕТОДЫ ==========

    public boolean stationaryForInventoryMove() {
        // Байткод инструкций: 16
        // Доступ к полям: baritone.process.InventoryPauserProcess.pauseRequestedLastTick, baritone.process.InventoryPauserProcess.safeToCancelLastTick, baritone.process.InventoryPauserProcess.ticksOfStationary
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private boolean stationaryNow() {
        // Байткод инструкций: 11
        // Числовые константы: 1.0E-5
        // Вызовы методов: baritone.process.InventoryPauserProcess.motion
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String displayName0() {
        // Байткод инструкций: 2
        // Строковые константы: "inventory pauser"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean isTemporary() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private double motion() {
        // Байткод инструкций: 18
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, switch.Ay.JZ, java.lang.Math.sqrt
        // Доступ к полям: baritone.process.InventoryPauserProcess.ctx, switch.adt.float, switch.adt.class
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double priority() {
        // Байткод инструкций: 2
        // Числовые константы: 5.1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1) {
        // Байткод инструкций: 35
        // Вызовы методов: baritone.process.InventoryPauserProcess.stationaryNow, baritone.api.process.PathingCommand.<init>
        // Доступ к полям: baritone.process.InventoryPauserProcess.safeToCancelLastTick, baritone.process.InventoryPauserProcess.pauseRequestedLastTick, baritone.process.InventoryPauserProcess.ticksOfStationary, baritone.api.process.PathingCommandType.REQUEST_PAUSE, baritone.api.process.PathingCommandType.DEFER
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public InventoryPauserProcess(baritone.Baritone arg0) {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.utils.BaritoneProcessHelper.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isActive() {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.api.utils.IPlayerContext.player, baritone.api.utils.IPlayerContext.world
        // Доступ к полям: baritone.process.InventoryPauserProcess.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
