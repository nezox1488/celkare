package baritone.command.defaults;

// Декомпилировано с демаппингом из: baritone/command/defaults/ExecutionControlCommands$1.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

class ExecutionControlCommands$1 implements baritone.api.process.IBaritoneProcess {

    // ========== ПОЛЯ ==========
    final boolean[] val$paused;
    final baritone.command.defaults.ExecutionControlCommands this$0;
    final baritone.api.IBaritone val$baritone;

    // ========== МЕТОДЫ ==========

    public java.lang.String displayName0() {
        // Байткод инструкций: 2
        // Строковые константы: "Pause/Resume Commands"
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double priority() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void onLostControl() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.process.PathingCommand onTick(boolean arg0, boolean arg1) {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.IBaritone.getInputOverrideHandler, baritone.api.utils.IInputOverrideHandler.clearAllKeys, baritone.api.process.PathingCommand.<init>
        // Доступ к полям: baritone.command.defaults.ExecutionControlCommands$1.val$baritone, baritone.api.process.PathingCommandType.REQUEST_PAUSE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    ExecutionControlCommands$1(baritone.command.defaults.ExecutionControlCommands arg0, boolean[] arg1, baritone.api.IBaritone arg2) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.command.defaults.ExecutionControlCommands$1.this$0, baritone.command.defaults.ExecutionControlCommands$1.val$paused, baritone.command.defaults.ExecutionControlCommands$1.val$baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isTemporary() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean isActive() {
        // Байткод инструкций: 5
        // Доступ к полям: baritone.command.defaults.ExecutionControlCommands$1.val$paused
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

}
