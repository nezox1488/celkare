package baritone.api.pathing.movement;

// Декомпилировано с демаппингом из: baritone/api/pathing/movement/IMovement.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IMovement {

    // ========== МЕТОДЫ ==========

    public abstract boolean safeToCancel();

    public abstract baritone.api.pathing.movement.MovementStatus update();

    public abstract baritone.api.utils.BetterBlockPos getDest();

    public abstract switch.acA getDirection();

    public abstract boolean calculatedWhileLoaded();

    public abstract double getCost();

    public abstract void reset();

    public abstract baritone.api.utils.BetterBlockPos getSrc();

    public abstract void resetBlockCache();

}
