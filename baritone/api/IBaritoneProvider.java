package baritone.api;

// Декомпилировано с демаппингом из: baritone/api/IBaritoneProvider.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IBaritoneProvider {

    // ========== МЕТОДЫ ==========

    public baritone.api.IBaritone getBaritoneForPlayer(switch.Ay arg0) {
        // Байткод инструкций: 25
        // Вызовы методов: baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.api.IBaritone.getPlayerContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract baritone.api.schematic.ISchematicSystem getSchematicSystem();

    public abstract java.util.List getAllBaritones();

    public baritone.api.IBaritone getBaritone() {
        // Байткод инструкций: 29
        // Вызовы методов: baritone.api.IBaritoneProvider.getAllBaritones, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.api.IBaritone.getPlayerContext
        // Доступ к полям: baritone.api.utils.Helper.mc, switch.vm.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract baritone.api.IBaritone getPrimaryBaritone();

    public abstract baritone.api.command.ICommandSystem getCommandSystem();

    public abstract baritone.api.cache.IWorldScanner getWorldScanner();

    public boolean isBaritoneActive() {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.api.IBaritoneProvider.getBaritone, baritone.api.IBaritone.getPathingControlManager, baritone.api.pathing.calc.IPathingControlManager.getActiveProcess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
