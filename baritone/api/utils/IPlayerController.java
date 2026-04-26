package baritone.api.utils;

// Декомпилировано с демаппингом из: baritone/api/utils/IPlayerController.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IPlayerController {

    // ========== МЕТОДЫ ==========

    public abstract switch.aeS getGameType();

    public abstract switch.Bh processRightClick(switch.sM arg0);

    public abstract boolean clickBlock(switch.acA arg0, switch.FV arg1);

    public double getBlockReachDistance() {
        // Байткод инструкций: 15
        // Числовые константы: 5.0
        // Вызовы методов: baritone.api.utils.IPlayerController.getGameType, switch.aeS.instanceof, baritone.api.BaritoneAPI.getSettings, java.lang.Float.floatValue
        // Доступ к полям: baritone.api.Settings.blockReachDistance, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public abstract switch.VB windowClick(int arg0, int arg1, int arg2, switch.qH arg3, switch.qs arg4);

    public abstract boolean onPlayerDamageBlock(switch.acA arg0, switch.FV arg1);

    public abstract void syncHeldItem();

    public abstract switch.Bh processRightClickBlock(switch.Ay arg0, switch.afp arg1, switch.sM arg2, switch.acC arg3);

    public abstract void setHittingBlock(boolean arg0);

    public abstract boolean hasBrokenBlock();

    public abstract void resetBlockRemoving();

}
