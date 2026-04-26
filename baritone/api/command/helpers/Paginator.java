package baritone.api.command.helpers;

// Декомпилировано с демаппингом из: baritone/api/command/helpers/Paginator.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class Paginator implements baritone.api.utils.Helper {

    // ========== ПОЛЯ ==========
    public final java.util.List entries;
    public int page;
    public int pageSize;

    // ========== МЕТОДЫ ==========

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, java.util.List arg1, java.util.function.Function arg2, java.lang.String arg3) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.command.helpers.Paginator.<init>, baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, baritone.api.command.helpers.Paginator arg1, java.util.function.Function arg2) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, java.lang.Object[] arg1, java.lang.Runnable arg2, java.util.function.Function arg3, java.lang.String arg4) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.asList, baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, java.lang.Object[] arg1, java.lang.Runnable arg2, java.util.function.Function arg3) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.asList, baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void display(java.util.function.Function arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.api.command.helpers.Paginator.display
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public int getMaxPage() {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.List.size
        // Доступ к полям: baritone.api.command.helpers.Paginator.entries, baritone.api.command.helpers.Paginator.pageSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public boolean validPage(int arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: baritone.api.command.helpers.Paginator.getMaxPage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, baritone.api.command.helpers.Paginator arg1, java.lang.Runnable arg2, java.util.function.Function arg3) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, baritone.api.command.helpers.Paginator arg1, java.lang.Runnable arg2, java.util.function.Function arg3, java.lang.String arg4) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 55
        // Строковые константы: "действительная страница (1-%d)"
        // Вызовы методов: baritone.api.command.argument.IArgConsumer.requireMax, baritone.api.command.argument.IArgConsumer.hasAny, baritone.api.command.argument.IArgConsumer.getAs, java.lang.Integer.intValue, baritone.api.command.helpers.Paginator.validPage и другие...
        // Доступ к полям: baritone.api.command.helpers.Paginator.page
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, java.lang.Object[] arg1, java.util.function.Function arg2) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.asList, baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void display(java.util.function.Function arg0, java.lang.String arg1) {
        // Байткод инструкций: 226
        // Строковые константы: "«", "%s %d", "Нажмите для просмотра предыдущ..." и еще 6
        // Вызовы методов: java.util.List.size, java.util.List.get, java.util.function.Function.apply, baritone.api.command.helpers.Paginator.logDirect, baritone.api.command.helpers.Paginator.validPage и другие...
        // Доступ к полям: baritone.api.command.helpers.Paginator.page, baritone.api.command.helpers.Paginator.pageSize, baritone.api.command.helpers.Paginator.entries, switch.aep$class.protected, switch.aeq$class.volatile
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Paginator(java.lang.Object[] arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: java.lang.Object.<init>, java.util.Arrays.asList
        // Доступ к полям: baritone.api.command.helpers.Paginator.pageSize, baritone.api.command.helpers.Paginator.page, baritone.api.command.helpers.Paginator.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, java.lang.Object[] arg1, java.util.function.Function arg2, java.lang.String arg3) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 8
        // Вызовы методов: java.util.Arrays.asList, baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, java.util.List arg1, java.util.function.Function arg2) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.command.helpers.Paginator.<init>, baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, java.util.List arg1, java.lang.Runnable arg2, java.util.function.Function arg3) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.command.helpers.Paginator.<init>, baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, baritone.api.command.helpers.Paginator arg1, java.util.function.Function arg2, java.lang.String arg3) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static void paginate(baritone.api.command.argument.IArgConsumer arg0, java.util.List arg1, java.lang.Runnable arg2, java.util.function.Function arg3, java.lang.String arg4) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.api.command.helpers.Paginator.<init>, baritone.api.command.helpers.Paginator.paginate
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public baritone.api.command.helpers.Paginator setPageSize(int arg0) {
        // Байткод инструкций: 5
        // Доступ к полям: baritone.api.command.helpers.Paginator.pageSize
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.helpers.Paginator skipPages(int arg0) {
        // Байткод инструкций: 8
        // Доступ к полям: baritone.api.command.helpers.Paginator.page
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Paginator(java.util.List arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: baritone.api.command.helpers.Paginator.pageSize, baritone.api.command.helpers.Paginator.page, baritone.api.command.helpers.Paginator.entries
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
