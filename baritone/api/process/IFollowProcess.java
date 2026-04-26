package baritone.api.process;

// Декомпилировано с демаппингом из: baritone/api/process/IFollowProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IFollowProcess implements baritone.api.process.IBaritoneProcess {

    // ========== МЕТОДЫ ==========

    public void cancel() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.api.process.IFollowProcess.onLostControl
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public abstract void follow(java.util.function.Predicate arg0);

    public abstract java.util.function.Predicate currentFilter();

    public abstract java.util.List following();

}
