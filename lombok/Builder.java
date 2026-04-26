package lombok;

// Декомпилировано с демаппингом из: lombok/Builder.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public abstract interface Builder implements java.lang.annotation.Annotation {

    // ========== МЕТОДЫ ==========

    public abstract java.lang.String builderMethodName();

    public abstract java.lang.String buildMethodName();

    public abstract java.lang.String builderClassName();

    public abstract boolean toBuilder();

    public abstract lombok.AccessLevel access();

    public abstract java.lang.String setterPrefix();

}
