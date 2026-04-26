package baritone.api.command.argparser;

// Декомпилировано с демаппингом из: baritone/api/command/argparser/IArgParserManager.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface IArgParserManager {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.Object parseStateless(java.lang.Class arg0, baritone.api.command.argument.ICommandArgument arg1) throws baritone.api.command.exception.CommandInvalidTypeException;

    public abstract java.lang.Object parseStated(java.lang.Class arg0, java.lang.Class arg1, baritone.api.command.argument.ICommandArgument arg2, java.lang.Object arg3) throws baritone.api.command.exception.CommandInvalidTypeException;

    public abstract baritone.api.command.argparser.IArgParser$Stateless getParserStateless(java.lang.Class arg0);

    public abstract baritone.api.command.argparser.IArgParser$Stated getParserStated(java.lang.Class arg0, java.lang.Class arg1);

    public abstract baritone.api.command.registry.Registry getRegistry();

}
