package baritone.utils;

// Декомпилировано с демаппингом из: baritone/utils/BaritoneProcessHelper.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract class BaritoneProcessHelper implements baritone.api.process.IBaritoneProcess, baritone.api.utils.Helper {

    // ========== ПОЛЯ ==========
    public final baritone.api.utils.IPlayerContext ctx;
    public final baritone.Baritone baritone;

    // ========== МЕТОДЫ ==========

    public BaritoneProcessHelper(baritone.Baritone arg0) {
        // Байткод инструкций: 10
        // Вызовы методов: java.lang.Object.<init>, baritone.Baritone.getPlayerContext
        // Доступ к полям: baritone.utils.BaritoneProcessHelper.baritone, baritone.utils.BaritoneProcessHelper.ctx
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTemporary() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void onLostControl() {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.Baritone.getGameEventHandler, baritone.api.event.listener.IEventBus.onCancelProcesses
        // Доступ к полям: baritone.utils.BaritoneProcessHelper.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
