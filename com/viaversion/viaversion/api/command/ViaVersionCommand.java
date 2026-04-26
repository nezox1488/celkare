package com.viaversion.viaversion.api.command;

// Декомпилировано с демаппингом из: com/viaversion/viaversion/api/command/ViaVersionCommand.class
// Версия Java: 52
// Обфусцированные имена заменены на читаемые

public abstract interface ViaVersionCommand {

    // ========== МЕТОДЫ ==========

    public abstract void registerSubCommand(com.viaversion.viaversion.api.command.ViaSubCommand arg0) throws java.lang.Exception;

    public abstract boolean hasSubCommand(java.lang.String arg0);

    public abstract com.viaversion.viaversion.api.command.ViaSubCommand getSubCommand(java.lang.String arg0);

    public abstract boolean onCommand(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1);

    public abstract java.util.List onTabComplete(com.viaversion.viaversion.api.command.ViaCommandSender arg0, java.lang.String[] arg1);

    public abstract void showHelp(com.viaversion.viaversion.api.command.ViaCommandSender arg0);

}
