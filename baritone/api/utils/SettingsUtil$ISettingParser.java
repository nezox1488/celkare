package baritone.api.utils;

// Декомпилировано с демаппингом из: baritone/api/utils/SettingsUtil$ISettingParser.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

abstract interface SettingsUtil$ISettingParser {

    // ========== МЕТОДЫ ==========

    public abstract boolean accepts(java.lang.reflect.Type arg0);

    public abstract java.lang.String toString(baritone.api.utils.SettingsUtil$ParserContext arg0, java.lang.Object arg1);

    public abstract java.lang.Object parse(baritone.api.utils.SettingsUtil$ParserContext arg0, java.lang.String arg1);

}
