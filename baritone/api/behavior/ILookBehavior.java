package baritone.api.behavior;

// Декомпилировано с демаппингом из: baritone/api/behavior/ILookBehavior.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ILookBehavior implements baritone.api.behavior.IBehavior {

    // ========== МЕТОДЫ ==========

    public abstract baritone.api.behavior.look.IAimProcessor getAimProcessor();

    public abstract void updateTarget(baritone.api.utils.Rotation arg0, boolean arg1);

}
