package joptsimple;

// Декомпилировано с демаппингом из: joptsimple/OptionDeclarer.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public abstract interface OptionDeclarer {

    // ========== МЕТОДЫ ==========

    public abstract joptsimple.OptionSpecBuilder accepts(java.lang.String arg0);

    public abstract joptsimple.OptionSpecBuilder accepts(java.lang.String arg0, java.lang.String arg1);

    public abstract joptsimple.OptionSpecBuilder acceptsAll(java.util.List arg0);

    public abstract joptsimple.OptionSpecBuilder acceptsAll(java.util.List arg0, java.lang.String arg1);

    public abstract joptsimple.NonOptionArgumentSpec nonOptions();

    public abstract joptsimple.NonOptionArgumentSpec nonOptions(java.lang.String arg0);

    public abstract void posixlyCorrect(boolean arg0);

    public abstract void allowsUnrecognizedOptions();

    public abstract void recognizeAlternativeLongOptions(boolean arg0);

}
