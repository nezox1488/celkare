package baritone.api.process;

// Декомпилировано с демаппингом из: baritone/api/process/IBaritoneProcess.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IBaritoneProcess {

    // ========== ПОЛЯ ==========
    public static final double DEFAULT_PRIORITY = -1.0;

    // ========== МЕТОДЫ ==========

    public double priority() {
        // Байткод инструкций: 2
        // Числовые константы: -1.0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public abstract baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1);

    public abstract java.lang.String displayName0();

    public abstract boolean isTemporary();

    public abstract boolean isActive();

    public java.lang.String displayName() {
        // Байткод инструкций: 9
        // Строковые константы: "INACTIVE"
        // Вызовы методов: baritone.api.process.IBaritoneProcess.isActive, baritone.api.process.IBaritoneProcess.displayName0
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public abstract void onLostControl();

}
