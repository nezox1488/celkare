package baritone.api.command.argument;

// Декомпилировано с демаппингом из: baritone/api/command/argument/IArgConsumer.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IArgConsumer {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object peekDatatype(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException;

    public abstract void requireExactly(int arg0) throws baritone.api.command.exception.CommandException;

    public abstract java.util.LinkedList getArgs();

    public abstract java.lang.Object peekDatatypeForOrDefault(java.lang.Class arg0, java.lang.Object arg1);

    public abstract java.lang.Object peekDatatypePostOrNull(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1);

    public abstract java.lang.String consumedString();

    public abstract boolean has(int arg0);

    public abstract java.lang.Enum getEnumOrDefault(java.lang.Class arg0, java.lang.Enum arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object peekDatatypePostOrDefault(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract java.lang.Object getAsOrNull(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract boolean hasExactlyOne();

    public abstract boolean method1(java.lang.Class arg0, int arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract baritone.api.command.argument.ICommandArgument peek() throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Enum getEnum(java.lang.Class arg0) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object peekAs(java.lang.Class arg0, int arg1) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract boolean hasAtMost(int arg0);

    public abstract java.lang.Enum peekEnum(java.lang.Class arg0, int arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException;

    public abstract baritone.api.command.argument.ICommandArgument peek(int arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract void requireMax(int arg0) throws baritone.api.command.exception.CommandTooManyArgumentsException;

    public abstract baritone.api.command.argument.IArgConsumer copy();

    public abstract java.lang.Object peekDatatype(baritone.api.command.datatypes.IDatatypePost arg0) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract void requireMin(int arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.String peekString(int arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object getDatatypePostOrNull(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1);

    public abstract boolean hasExactly(int arg0);

    public abstract java.lang.Object peekAs(java.lang.Class arg0) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Enum getEnumOrNull(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object peekAsOrDefault(java.lang.Class arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object peekDatatypeOrNull(baritone.api.command.datatypes.IDatatypeFor arg0);

    public abstract java.lang.Object getDatatypePostOrDefault(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1, java.lang.Object arg2);

    public abstract java.lang.Object getDatatypeFor(baritone.api.command.datatypes.IDatatypeFor arg0) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object getAs(java.lang.Class arg0) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract boolean hasAtMostOne();

    public abstract java.lang.Object getAsOrDefault(java.lang.Class arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object getDatatypePost(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract boolean hasAny();

    public abstract java.lang.Object peekDatatypePost(baritone.api.command.datatypes.IDatatypePost arg0, java.lang.Object arg1) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object peekDatatypeOrNull(baritone.api.command.datatypes.IDatatypePost arg0);

    public abstract java.lang.Object getDatatypeForOrDefault(baritone.api.command.datatypes.IDatatypeFor arg0, java.lang.Object arg1);

    public abstract java.lang.String rawRest();

    public abstract java.lang.Object peekDatatypeForOrNull(java.lang.Class arg0);

    public abstract java.lang.String peekJoinedStrings(java.lang.String arg0, int arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.String getString() throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.String peekJoinedStrings(java.lang.String arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract baritone.api.command.argument.ICommandArgument consumed();

    public abstract java.lang.String peekString() throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.util.Deque getConsumed();

    public abstract java.lang.Object getDatatypeForOrNull(baritone.api.command.datatypes.IDatatypeFor arg0);

    public abstract java.lang.Object peekAsOrNull(java.lang.Class arg0, int arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object peekDatatypeFor(java.lang.Class arg0);

    public abstract boolean method1(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object peekDatatype(baritone.api.command.datatypes.IDatatypeFor arg0) throws baritone.api.command.exception.CommandInvalidTypeException, baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Enum peekEnumOrNull(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Enum peekEnum(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException, baritone.api.command.exception.CommandInvalidTypeException;

    public abstract boolean hasConsumed();

    public abstract java.lang.Object peekAsOrDefault(java.lang.Class arg0, java.lang.Object arg1, int arg2) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Object peekAsOrNull(java.lang.Class arg0) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.util.stream.Stream tabCompleteDatatype(baritone.api.command.datatypes.IDatatype arg0);

    public abstract baritone.api.command.argument.ICommandArgument get() throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

    public abstract java.lang.Enum peekEnumOrNull(java.lang.Class arg0, int arg1) throws baritone.api.command.exception.CommandNotEnoughArgumentsException;

}
