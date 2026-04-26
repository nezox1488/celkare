package baritone.command.argument;

// Декомпилировано с демаппингом из: baritone/command/argument/ArgConsumer.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public class ArgConsumer implements baritone.api.command.argument.IArgConsumer {

    // ========== ПОЛЯ ==========
    private final java.util.Deque consumed;
    private final baritone.api.command.datatypes.IDatatypeContext context;
    private final java.util.LinkedList args;
    final baritone.api.command.manager.ICommandManager manager;

    // ========== МЕТОДЫ ==========

    public java.lang.Object getDatatypePost(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 37
        // Вызовы методов: baritone.api.command.datatypes.IDatatypePost.apply, baritone.Baritone.settings, java.lang.Boolean.booleanValue, java.lang.Exception.printStackTrace, baritone.command.argument.ArgConsumer.hasAny
        // Доступ к полям: baritone.command.argument.ArgConsumer.context, baritone.api.Settings.verboseCommandExceptions, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekDatatypeForOrDefault(java.lang.Class arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.copy, baritone.command.argument.ArgConsumer.peekDatatypeForOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public ArgConsumer(baritone.api.command.manager.ICommandManager arg0, java.util.List arg1) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.LinkedList.<init>, baritone.command.argument.ArgConsumer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object peekAsOrDefault(java.lang.Class arg0, java.lang.Object arg1, int arg2) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekAs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekAs(java.lang.Class arg0, int arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.peek, baritone.api.command.argument.ICommandArgument.getAs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String getString() throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.command.argument.ArgConsumer.get, baritone.api.command.argument.ICommandArgument.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekDatatypeOrNull(baritone.api.command.datatypes.IDatatypePost arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.copy, baritone.command.argument.ArgConsumer.getDatatypePostOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Enum getEnumOrDefault(java.lang.Class arg0, java.lang.Enum arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 14
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekEnum, baritone.command.argument.ArgConsumer.getEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Enum peekEnumOrNull(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekEnumOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String consumedString() {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.command.argument.ArgConsumer.consumed, baritone.api.command.argument.ICommandArgument.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean method1(java.lang.Class arg0, int arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.peek, baritone.api.command.argument.ICommandArgument.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object peekAsOrNull(java.lang.Class arg0, int arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekAsOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String peekJoinedStrings(java.lang.String arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekJoinedStrings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean has(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.LinkedList.size
        // Доступ к полям: baritone.command.argument.ArgConsumer.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getDatatypeForOrDefault(baritone.api.command.datatypes.IDatatypeFor arg0, java.lang.Object arg1) {
        // Байткод инструкций: 38
        // Вызовы методов: java.util.ArrayList.<init>, baritone.command.argument.ArgConsumer.getDatatypeFor, java.util.LinkedList.clear, java.util.LinkedList.addAll, java.util.Deque.clear
        // Доступ к полям: baritone.command.argument.ArgConsumer.args, baritone.command.argument.ArgConsumer.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekDatatypeFor(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.copy, baritone.command.argument.ArgConsumer.peekDatatypeFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekDatatypeOrNull(baritone.api.command.datatypes.IDatatypeFor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.copy, baritone.command.argument.ArgConsumer.getDatatypeForOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getDatatypeFor(baritone.api.command.datatypes.IDatatypeFor arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 36
        // Вызовы методов: baritone.api.command.datatypes.IDatatypeFor.get, baritone.Baritone.settings, java.lang.Boolean.booleanValue, java.lang.Exception.printStackTrace, baritone.command.argument.ArgConsumer.hasAny
        // Доступ к полям: baritone.command.argument.ArgConsumer.context, baritone.api.Settings.verboseCommandExceptions, baritone.api.Settings$Setting.value
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasAny() {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.command.argument.ArgConsumer.has
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String peekString() throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekString
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.argument.ICommandArgument get() throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 15
        // Вызовы методов: baritone.command.argument.ArgConsumer.requireMin, java.util.LinkedList.removeFirst, java.util.Deque.add
        // Доступ к полям: baritone.command.argument.ArgConsumer.args, baritone.command.argument.ArgConsumer.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Deque getConsumed() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.command.argument.ArgConsumer.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAsOrNull(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.getAsOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekDatatypePostOrDefault(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.command.argument.ArgConsumer.copy, baritone.command.argument.ArgConsumer.getDatatypePostOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasAtMost(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.LinkedList.size
        // Доступ к полям: baritone.command.argument.ArgConsumer.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean hasExactlyOne() {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.command.argument.ArgConsumer.hasExactly
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.String peekJoinedStrings(java.lang.String arg0, int arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 21
        // Вызовы методов: baritone.command.argument.ArgConsumer.requireMin, java.util.LinkedList.size, java.util.LinkedList.subList, java.util.List.stream, java.util.stream.Stream.map
        // Доступ к полям: baritone.command.argument.ArgConsumer.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekDatatype(baritone.api.command.datatypes.IDatatypeFor arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.copy, baritone.command.argument.ArgConsumer.getDatatypeFor
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekAsOrDefault(java.lang.Class arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekAsOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Enum peekEnum(java.lang.Class arg0) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasConsumed() {
        // Байткод инструкций: 10
        // Вызовы методов: java.util.Deque.isEmpty
        // Доступ к полям: baritone.command.argument.ArgConsumer.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Enum peekEnum(java.lang.Class arg0, int arg1) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.peek, baritone.api.command.argument.ICommandArgument.getEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.stream.Stream tabCompleteDatatype(baritone.api.command.datatypes.IDatatype arg0) {
        // Байткод инструкций: 13
        // Вызовы методов: baritone.api.command.datatypes.IDatatype.tabComplete, java.lang.Exception.printStackTrace, java.util.stream.Stream.empty
        // Доступ к полям: baritone.command.argument.ArgConsumer.context
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasAtMostOne() {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.command.argument.ArgConsumer.hasAtMost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void requireMin(int arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.LinkedList.size, java.util.Deque.size, baritone.api.command.exception.CommandNotEnoughArgumentsException.<init>
        // Доступ к полям: baritone.command.argument.ArgConsumer.args, baritone.command.argument.ArgConsumer.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private ArgConsumer(baritone.api.command.manager.ICommandManager arg0, java.util.Deque arg1, java.util.Deque arg2) {
        // Байткод инструкций: 24
        // Вызовы методов: java.lang.Object.<init>, baritone.command.argument.ArgConsumer$Context.<init>, java.util.LinkedList.<init>
        // Доступ к полям: baritone.command.argument.ArgConsumer.manager, baritone.command.argument.ArgConsumer.context, baritone.command.argument.ArgConsumer.args, baritone.command.argument.ArgConsumer.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object peekDatatypePostOrNull(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekDatatypePostOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.argument.ICommandArgument peek() throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 4
        // Вызовы методов: baritone.command.argument.ArgConsumer.peek
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekDatatypePost(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.copy, baritone.command.argument.ArgConsumer.getDatatypePost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Enum getEnumOrNull(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.getEnumOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.argument.ICommandArgument peek(int arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.command.argument.ArgConsumer.requireMin, java.util.LinkedList.get
        // Доступ к полям: baritone.command.argument.ArgConsumer.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekDatatype(baritone.api.command.datatypes.IDatatypePost arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekDatatype
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.argument.ICommandArgument consumed() {
        // Байткод инструкций: 13
        // Вызовы методов: java.util.Deque.size, java.util.Deque.getLast, baritone.command.argument.CommandArguments.unknown
        // Доступ к полям: baritone.command.argument.ArgConsumer.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasExactly(int arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: java.util.LinkedList.size
        // Доступ к полям: baritone.command.argument.ArgConsumer.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.lang.Object getAs(java.lang.Class arg0) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.get, baritone.api.command.argument.ICommandArgument.getAs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekAs(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekAs
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Enum getEnum(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.get, baritone.api.command.argument.ICommandArgument.getEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Enum peekEnumOrNull(java.lang.Class arg0, int arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 11
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekEnum
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.LinkedList getArgs() {
        // Байткод инструкций: 3
        // Доступ к полям: baritone.command.argument.ArgConsumer.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void requireExactly(int arg0) throws baritone.api.command.exception.CommandException {
        // Байткод инструкций: 7
        // Вызовы методов: baritone.command.argument.ArgConsumer.requireMin, baritone.command.argument.ArgConsumer.requireMax
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private static java.lang.String[] lambda$peekJoinedStrings$0(int arg0) {
        // Байткод инструкций: 3
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.api.command.argument.IArgConsumer copy() {
        // Байткод инструкций: 3
        // Вызовы методов: baritone.command.argument.ArgConsumer.copy
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String rawRest() {
        // Байткод инструкций: 14
        // Строковые константы: ""
        // Вызовы методов: java.util.LinkedList.size, java.util.LinkedList.getFirst, baritone.api.command.argument.ICommandArgument.getRawRest
        // Доступ к полям: baritone.command.argument.ArgConsumer.args
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekDatatypeForOrNull(java.lang.Class arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekDatatypeForOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekAsOrNull(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.peekAsOrNull
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object peekDatatype(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.copy, baritone.command.argument.ArgConsumer.getDatatypePost
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.String peekString(int arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.peek, baritone.api.command.argument.ICommandArgument.getValue
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getAsOrDefault(java.lang.Class arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 16
        // Вызовы методов: baritone.command.argument.ArgConsumer.peek, baritone.api.command.argument.ICommandArgument.getAs, baritone.command.argument.ArgConsumer.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean method1(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.is
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void requireMax(int arg0) throws baritone.api.command.exception.CommandTooManyArgumentsException {
        // Байткод инструкций: 16
        // Вызовы методов: java.util.LinkedList.size, java.util.Deque.size, baritone.api.command.exception.CommandTooManyArgumentsException.<init>
        // Доступ к полям: baritone.command.argument.ArgConsumer.args, baritone.command.argument.ArgConsumer.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getDatatypeForOrNull(baritone.api.command.datatypes.IDatatypeFor arg0) {
        // Байткод инструкций: 5
        // Вызовы методов: baritone.command.argument.ArgConsumer.getDatatypeForOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getDatatypePostOrNull(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1) {
        // Байткод инструкций: 6
        // Вызовы методов: baritone.command.argument.ArgConsumer.getDatatypePostOrDefault
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.lang.Object getDatatypePostOrDefault(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1, java.lang.Object arg2) {
        // Байткод инструкций: 39
        // Вызовы методов: java.util.ArrayList.<init>, baritone.command.argument.ArgConsumer.getDatatypePost, java.util.LinkedList.clear, java.util.LinkedList.addAll, java.util.Deque.clear
        // Доступ к полям: baritone.command.argument.ArgConsumer.args, baritone.command.argument.ArgConsumer.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public baritone.command.argument.ArgConsumer copy() {
        // Байткод инструкций: 10
        // Вызовы методов: baritone.command.argument.ArgConsumer.<init>
        // Доступ к полям: baritone.command.argument.ArgConsumer.manager, baritone.command.argument.ArgConsumer.args, baritone.command.argument.ArgConsumer.consumed
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
