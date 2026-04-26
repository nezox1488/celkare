package baritone.api.process;

// Декомпилировано с демаппингом из: baritone/api/process/IBuilderProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IBuilderProcess implements baritone.api.process.IBaritoneProcess {

    // ========== МЕТОДЫ ==========

    public abstract void build(java.lang.String arg0, baritone.api.schematic.ISchematic arg1, switch.adv arg2);

    public abstract boolean isPaused();

    public abstract boolean build(java.lang.String arg0, java.io.File arg1, switch.adv arg2);

    public abstract void resume();

    public abstract void pause();

    public abstract void buildOpenLitematic(int arg0);

    public abstract java.util.List getApproxPlaceable();

    public abstract void buildOpenSchematic();

    public boolean build(java.lang.String arg0, switch.acA arg1) {
        // Байткод инструкций: 20
        // Строковые константы: "schematics"
        // Вызовы методов: switch.vm.ES, java.io.File.<init>, baritone.api.process.IBuilderProcess.build
        // Доступ к полям: switch.vm.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public abstract void clearArea(switch.acA arg0, switch.acA arg1);

}
