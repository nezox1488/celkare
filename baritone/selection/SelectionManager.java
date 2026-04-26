package baritone.selection;

// Декомпилировано с демаппингом из: baritone/selection/SelectionManager.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class SelectionManager implements baritone.api.selection.ISelectionManager {

    // ========== ПОЛЯ ==========
    private final java.util.LinkedList selections;
    private baritone.api.selection.ISelection[] selectionsArr;

    // ========== МЕТОДЫ ==========

    public SelectionManager(baritone.Baritone arg0) {
        // Байткод инструкций: 18
        // Вызовы методов: java.lang.Object.<init>, java.util.LinkedList.<init>, baritone.selection.SelectionRenderer.<init>
        // Доступ к полям: baritone.selection.SelectionManager.selections, baritone.selection.SelectionManager.selectionsArr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public synchronized baritone.api.selection.ISelection[] removeAllSelections() {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.selection.SelectionManager.getSelections, java.util.LinkedList.clear, baritone.selection.SelectionManager.resetSelectionsArr
        // Доступ к полям: baritone.selection.SelectionManager.selections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.selection.ISelection getLastSelection() {
        // Байткод инструкций: 5
        // Вызовы методов: java.util.LinkedList.peekLast
        // Доступ к полям: baritone.selection.SelectionManager.selections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.selection.ISelection[] getSelections() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.selection.SelectionManager.selectionsArr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized baritone.api.selection.ISelection expand(baritone.api.selection.ISelection arg0, switch.FV arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.LinkedList.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.next, java.util.ListIterator.remove, baritone.api.selection.ISelection.expand
        // Доступ к полям: baritone.selection.SelectionManager.selections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized baritone.api.selection.ISelection shift(baritone.api.selection.ISelection arg0, switch.FV arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.LinkedList.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.next, java.util.ListIterator.remove, baritone.api.selection.ISelection.shift
        // Доступ к полям: baritone.selection.SelectionManager.selections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.selection.ISelection addSelection(baritone.api.utils.BetterBlockPos arg0, baritone.api.utils.BetterBlockPos arg1) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.selection.Selection.<init>, baritone.selection.SelectionManager.addSelection
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized baritone.api.selection.ISelection removeSelection(baritone.api.selection.ISelection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.LinkedList.remove, baritone.selection.SelectionManager.resetSelectionsArr
        // Доступ к полям: baritone.selection.SelectionManager.selections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized baritone.api.selection.ISelection contract(baritone.api.selection.ISelection arg0, switch.FV arg1, int arg2) {
        // Байткод инструкций: 34
        // Вызовы методов: java.util.LinkedList.listIterator, java.util.ListIterator.hasNext, java.util.ListIterator.next, java.util.ListIterator.remove, baritone.api.selection.ISelection.contract
        // Доступ к полям: baritone.selection.SelectionManager.selections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized baritone.api.selection.ISelection getOnlySelection() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.LinkedList.size, java.util.LinkedList.peekFirst
        // Доступ к полям: baritone.selection.SelectionManager.selections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public synchronized baritone.api.selection.ISelection addSelection(baritone.api.selection.ISelection arg0) {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.LinkedList.add, baritone.selection.SelectionManager.resetSelectionsArr
        // Доступ к полям: baritone.selection.SelectionManager.selections
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void resetSelectionsArr() {
        // Байткод инструкций: 9
        // Вызовы методов: java.util.LinkedList.toArray
        // Доступ к полям: baritone.selection.SelectionManager.selections, baritone.selection.SelectionManager.selectionsArr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
