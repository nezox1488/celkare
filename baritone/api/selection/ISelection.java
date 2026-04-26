package baritone.api.selection;

// Декомпилировано с демаппингом из: baritone/api/selection/ISelection.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ISelection {

    // ========== МЕТОДЫ ==========

    public abstract baritone.api.selection.ISelection shift(switch.FV arg0, int arg1);

    public abstract switch.adv size();

    public abstract baritone.api.utils.BetterBlockPos pos1();

    public abstract baritone.api.selection.ISelection expand(switch.FV arg0, int arg1);

    public abstract baritone.api.utils.BetterBlockPos pos2();

    public abstract baritone.api.utils.BetterBlockPos max();

    public abstract baritone.api.selection.ISelection contract(switch.FV arg0, int arg1);

    public abstract baritone.api.utils.BetterBlockPos min();

    public abstract switch.acz aabb();

}
