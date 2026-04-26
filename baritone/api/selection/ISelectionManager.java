package baritone.api.selection;

// Декомпилировано с демаппингом из: baritone/api/selection/ISelectionManager.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ISelectionManager {

    // ========== МЕТОДЫ ==========

    public abstract baritone.api.selection.ISelection getOnlySelection();

    public abstract baritone.api.selection.ISelection shift(baritone.api.selection.ISelection arg0, switch.FV arg1, int arg2);

    public abstract baritone.api.selection.ISelection addSelection(baritone.api.selection.ISelection arg0);

    public abstract baritone.api.selection.ISelection[] removeAllSelections();

    public abstract baritone.api.selection.ISelection getLastSelection();

    public abstract baritone.api.selection.ISelection addSelection(baritone.api.utils.BetterBlockPos arg0, baritone.api.utils.BetterBlockPos arg1);

    public abstract baritone.api.selection.ISelection expand(baritone.api.selection.ISelection arg0, switch.FV arg1, int arg2);

    public abstract baritone.api.selection.ISelection removeSelection(baritone.api.selection.ISelection arg0);

    public abstract baritone.api.selection.ISelection contract(baritone.api.selection.ISelection arg0, switch.FV arg1, int arg2);

    public abstract baritone.api.selection.ISelection[] getSelections();

}
