package baritone.selection;

// Декомпилировано с демаппингом из: baritone/selection/Selection.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class Selection implements baritone.api.selection.ISelection {

    // ========== ПОЛЯ ==========
    private final baritone.api.utils.BetterBlockPos pos1;
    private final baritone.api.utils.BetterBlockPos min;
    private final switch.acz aabb;
    private final switch.adv size;
    private final baritone.api.utils.BetterBlockPos max;
    private final baritone.api.utils.BetterBlockPos pos2;

    // ========== МЕТОДЫ ==========

    public Selection(baritone.api.utils.BetterBlockPos arg0, baritone.api.utils.BetterBlockPos arg1) {
        // Байткод инструкций: 94
        // Вызовы методов: java.lang.Object.<init>, java.lang.Math.min, baritone.api.utils.BetterBlockPos.<init>, java.lang.Math.max, switch.adv.<init> и другие...
        // Доступ к полям: baritone.selection.Selection.pos1, baritone.selection.Selection.pos2, baritone.api.utils.BetterBlockPos.x, baritone.api.utils.BetterBlockPos.y, baritone.api.utils.BetterBlockPos.z
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public switch.acz aabb() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.selection.Selection.aabb
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.selection.ISelection contract(switch.FV arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: baritone.selection.Selection.isPos2, baritone.api.utils.BetterBlockPos.offset, baritone.selection.Selection.<init>
        // Доступ к полям: baritone.selection.Selection.pos1, baritone.selection.Selection.pos2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean isPos2(switch.FV arg0) {
        // Байткод инструкций: 70
        // Строковые константы: "Bad Direction.Axis"
        // Вызовы методов: switch.FV.while, switch.FV$volatile.volatile, switch.FV.super, switch.FV$class.ordinal, java.lang.IllegalStateException.<init> и другие...
        // Доступ к полям: baritone.selection.Selection$1.$SwitchMap$net$minecraft$util$Direction$Axis, baritone.selection.Selection.pos2, baritone.api.utils.BetterBlockPos.x, baritone.selection.Selection.pos1, baritone.api.utils.BetterBlockPos.y
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.utils.BetterBlockPos min() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.selection.Selection.min
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int hashCode() {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.api.utils.BetterBlockPos.hashCode
        // Доступ к полям: baritone.selection.Selection.pos1, baritone.selection.Selection.pos2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String toString() {
        // Байткод инструкций: 15
        // Строковые константы: "Selection{pos1=%s,pos2=%s}"
        // Вызовы методов: java.lang.String.format
        // Доступ к полям: baritone.selection.Selection.pos1, baritone.selection.Selection.pos2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.selection.ISelection expand(switch.FV arg0, int arg1) {
        // Байткод инструкций: 27
        // Вызовы методов: baritone.selection.Selection.isPos2, baritone.api.utils.BetterBlockPos.offset, baritone.selection.Selection.<init>
        // Доступ к полям: baritone.selection.Selection.pos1, baritone.selection.Selection.pos2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.BetterBlockPos max() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.selection.Selection.max
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.BetterBlockPos pos1() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.selection.Selection.pos1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.utils.BetterBlockPos pos2() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.selection.Selection.pos2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.selection.ISelection shift(switch.FV arg0, int arg1) {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.api.utils.BetterBlockPos.offset, baritone.selection.Selection.<init>
        // Доступ к полям: baritone.selection.Selection.pos1, baritone.selection.Selection.pos2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public switch.adv size() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.selection.Selection.size
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
