package baritone.pathing.calc.openset;

// Декомпилировано с демаппингом из: baritone/pathing/calc/openset/IOpenSet.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IOpenSet {

    // ========== МЕТОДЫ ==========

    public abstract baritone.pathing.calc.PathNode removeLowest();

    public abstract boolean isEmpty();

    public abstract void update(baritone.pathing.calc.PathNode arg0);

    public abstract void insert(baritone.pathing.calc.PathNode arg0);

}
