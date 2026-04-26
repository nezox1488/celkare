package baritone.utils;

// Декомпилировано с демаппингом из: baritone/utils/InputOverrideHandler.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public final class InputOverrideHandler extends baritone.behavior.Behavior implements baritone.api.utils.IInputOverrideHandler {

    // ========== ПОЛЯ ==========
    private final baritone.utils.BlockBreakHelper blockBreakHelper;
    private final java.util.Map inputForceStateMap;
    private final baritone.utils.BlockPlaceHelper blockPlaceHelper;

    // ========== МЕТОДЫ ==========

    private boolean inControl() {
        // Байткод инструкций: 63
        // Вызовы методов: baritone.utils.InputOverrideHandler.isInputForcedDown, baritone.Baritone.getPathingBehavior, baritone.behavior.impl.PathingBehavior.isPathing, baritone.api.BaritoneAPI.getProvider, baritone.api.IBaritoneProvider.getPrimaryBaritone и другие...
        // Доступ к полям: baritone.api.utils.input.Input.MOVE_FORWARD, baritone.api.utils.input.Input.MOVE_BACK, baritone.api.utils.input.Input.MOVE_LEFT, baritone.api.utils.input.Input.MOVE_RIGHT, baritone.api.utils.input.Input.SNEAK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public final void onTick(baritone.api.event.events.TickEvent arg0) {
        // Байткод инструкций: 82
        // Вызовы методов: baritone.api.event.events.TickEvent.getType, baritone.utils.InputOverrideHandler.isInputForcedDown, baritone.utils.InputOverrideHandler.setInputForceState, baritone.utils.BlockBreakHelper.tick, baritone.utils.BlockPlaceHelper.tick и другие...
        // Доступ к полям: baritone.api.event.events.TickEvent$Type.OUT, baritone.api.utils.input.Input.CLICK_LEFT, baritone.api.utils.input.Input.CLICK_RIGHT, baritone.utils.InputOverrideHandler.blockBreakHelper, baritone.utils.InputOverrideHandler.blockPlaceHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public InputOverrideHandler(baritone.Baritone arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: baritone.behavior.Behavior.<init>, java.util.HashMap.<init>, baritone.Baritone.getPlayerContext, baritone.utils.BlockBreakHelper.<init>, baritone.utils.BlockPlaceHelper.<init>
        // Доступ к полям: baritone.utils.InputOverrideHandler.inputForceStateMap, baritone.utils.InputOverrideHandler.blockBreakHelper, baritone.utils.InputOverrideHandler.blockPlaceHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final void clearAllKeys() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Map.clear
        // Доступ к полям: baritone.utils.InputOverrideHandler.inputForceStateMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public final boolean isInputForcedDown(baritone.api.utils.input.Input arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Boolean.valueOf, java.util.Map.getOrDefault, java.lang.Boolean.booleanValue
        // Доступ к полям: baritone.utils.InputOverrideHandler.inputForceStateMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.utils.BlockBreakHelper getBlockBreakHelper() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.InputOverrideHandler.blockBreakHelper
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public final void setInputForceState(baritone.api.utils.input.Input arg0, boolean arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: java.lang.Boolean.valueOf, java.util.Map.put
        // Доступ к полям: baritone.utils.InputOverrideHandler.inputForceStateMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
