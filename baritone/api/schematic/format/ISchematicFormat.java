package baritone.api.schematic.format;

// Декомпилировано с демаппингом из: baritone/api/schematic/format/ISchematicFormat.class
// Версия Java: 60
// Обфусцированные имена заменены на читаемые

public abstract interface ISchematicFormat {

    // ========== МЕТОДЫ ==========

    public abstract boolean isFileType(java.io.File arg0);

    public abstract baritone.api.schematic.IStaticSchematic parse(java.io.InputStream arg0) throws java.io.IOException;

}
