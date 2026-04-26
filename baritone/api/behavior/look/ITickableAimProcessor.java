package baritone.api.behavior.look;

// Декомпилировано с демаппингом из: baritone/api/behavior/look/ITickableAimProcessor.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ITickableAimProcessor implements baritone.api.behavior.look.IAimProcessor {

    // ========== МЕТОДЫ ==========

    public abstract baritone.api.utils.Rotation nextRotation(baritone.api.utils.Rotation arg0);

    public abstract void advance(int arg0);

    public abstract void tick();

}
