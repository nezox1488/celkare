package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/OptionDescriptor.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface OptionDescriptor {

    // ========== МЕТОДЫ ==========

    public abstract java.util.List options();

    public abstract java.lang.String description();

    public abstract java.util.List defaultValues();

    public abstract boolean isRequired();

    public abstract boolean acceptsArguments();

    public abstract boolean requiresArgument();

    public abstract java.lang.String argumentDescription();

    public abstract java.lang.String argumentTypeIndicator();

    public abstract boolean representsNonOptions();

}
