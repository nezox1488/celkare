package baritone.api.command.argument;

// Декомпилировано с демаппингом из: baritone/api/command/argument/ICommandArgument.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ICommandArgument {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object getAs(java.lang.Class arg0) throws baritone.api.command.exception.CommandInvalidTypeException;

    public abstract java.lang.Object getAs(java.lang.Class arg0, java.lang.Class arg1, java.lang.Object arg2) throws baritone.api.command.exception.CommandInvalidTypeException;

    public abstract boolean method1(java.lang.Class arg0);

    public abstract boolean method1(java.lang.Class arg0, java.lang.Class arg1, java.lang.Object arg2);

    public abstract java.lang.Enum getEnum(java.lang.Class arg0) throws baritone.api.command.exception.CommandInvalidTypeException;

    public abstract int getIndex();

    public abstract java.lang.String getRawRest();

    public abstract java.lang.String getValue();

}
