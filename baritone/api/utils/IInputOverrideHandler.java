package baritone.api.utils;

// Декомпилировано с демаппингом из: baritone/api/utils/IInputOverrideHandler.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IInputOverrideHandler implements baritone.api.behavior.IBehavior {

    // ========== МЕТОДЫ ==========

    public abstract void clearAllKeys();

    public abstract void setInputForceState(baritone.api.utils.input.Input arg0, boolean arg1);

    public abstract boolean isInputForcedDown(baritone.api.utils.input.Input arg0);

}
