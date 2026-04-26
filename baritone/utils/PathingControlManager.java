package baritone.utils;

// Декомпилировано с демаппингом из: baritone/utils/PathingControlManager.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class PathingControlManager implements baritone.api.pathing.calc.IPathingControlManager {

    // ========== ПОЛЯ ==========
    private final java.util.HashSet processes;
    private final java.util.List active;
    private final baritone.Baritone baritone;
    private baritone.api.process.IBaritoneProcess inControlLastTick;
    private baritone.api.process.IBaritoneProcess inControlThisTick;
    private baritone.api.process.PathingCommand command;

    // ========== МЕТОДЫ ==========

    public void registerProcess(baritone.api.process.IBaritoneProcess arg0) {
        // Байткод инструкций: 8
        // Вызовы методов: baritone.api.process.IBaritoneProcess.onLostControl, java.util.HashSet.add
        // Доступ к полям: baritone.utils.PathingControlManager.processes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    void postTick() {
        // Байткод инструкций: 72
        // Вызовы методов: baritone.Baritone.getPathingBehavior, baritone.api.process.PathingCommandType.ordinal, baritone.utils.PathingControlManager.forceRevalidate, baritone.utils.PathingControlManager.revalidateGoal, baritone.behavior.impl.PathingBehavior.softCancelIfSafe и другие...
        // Доступ к полям: baritone.utils.PathingControlManager.command, baritone.utils.PathingControlManager.baritone, baritone.utils.PathingControlManager$2.$SwitchMap$baritone$api$process$PathingCommandType, baritone.api.process.PathingCommand.commandType, baritone.api.process.PathingCommand.goal
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.process.IBaritoneProcess getActiveProcess() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.HashSet.stream, java.util.stream.Stream.filter, java.util.stream.Stream.findFirst, java.util.Optional.orElse
        // Доступ к полям: baritone.utils.PathingControlManager.processes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean forceRevalidate(baritone.api.pathing.goals.Goal arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: baritone.Baritone.getPathingBehavior, baritone.behavior.impl.PathingBehavior.getCurrent, baritone.pathing.path.PathExecutor.getPath, baritone.api.pathing.calc.IPath.getDest, baritone.api.pathing.goals.Goal.isInGoal
        // Доступ к полям: baritone.utils.PathingControlManager.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Optional mostRecentCommand() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Optional.ofNullable
        // Доступ к полям: baritone.utils.PathingControlManager.command
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean revalidateGoal(baritone.api.pathing.goals.Goal arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: baritone.Baritone.getPathingBehavior, baritone.behavior.impl.PathingBehavior.getCurrent, baritone.pathing.path.PathExecutor.getPath, baritone.api.pathing.calc.IPath.getGoal, baritone.api.pathing.calc.IPath.getDest
        // Доступ к полям: baritone.utils.PathingControlManager.baritone
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public baritone.api.process.PathingCommand executeProcesses() {
        // Байткод инструкций: 109
        // Вызовы методов: java.util.HashSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.api.process.IBaritoneProcess.isActive, java.util.List.contains и другие...
        // Доступ к полям: baritone.utils.PathingControlManager.processes, baritone.utils.PathingControlManager.active, baritone.utils.PathingControlManager.inControlLastTick, baritone.utils.PathingControlManager.baritone, baritone.api.process.PathingCommand.commandType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void cancelEverything() {
        // Байткод инструкций: 42
        // Вызовы методов: java.util.List.clear, java.util.HashSet.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, baritone.api.process.IBaritoneProcess.onLostControl
        // Доступ к полям: baritone.utils.PathingControlManager.inControlLastTick, baritone.utils.PathingControlManager.inControlThisTick, baritone.utils.PathingControlManager.command, baritone.utils.PathingControlManager.active, baritone.utils.PathingControlManager.processes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.HashSet getAllProcesses() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.utils.PathingControlManager.processes
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Optional mostRecentInControl() {
        // Байткод инструкций: 4
        // Вызовы методов: java.util.Optional.ofNullable
        // Доступ к полям: baritone.utils.PathingControlManager.inControlThisTick
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void preTick() {
        // Байткод инструкций: 117
        // Вызовы методов: baritone.Baritone.getPathingBehavior, baritone.utils.PathingControlManager.executeProcesses, baritone.behavior.impl.PathingBehavior.cancelSegmentIfSafe, baritone.behavior.impl.PathingBehavior.secretInternalSetGoal, java.util.Objects.equals и другие...
        // Доступ к полям: baritone.utils.PathingControlManager.inControlThisTick, baritone.utils.PathingControlManager.inControlLastTick, baritone.utils.PathingControlManager.baritone, baritone.utils.PathingControlManager.command, baritone.api.process.PathingCommand.commandType
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public PathingControlManager(baritone.Baritone arg0) {
        // Байткод инструкций: 23
        // Вызовы методов: java.lang.Object.<init>, java.util.HashSet.<init>, java.util.ArrayList.<init>, baritone.Baritone.getGameEventHandler, baritone.utils.PathingControlManager$1.<init>
        // Доступ к полям: baritone.utils.PathingControlManager.baritone, baritone.utils.PathingControlManager.processes, baritone.utils.PathingControlManager.active
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
