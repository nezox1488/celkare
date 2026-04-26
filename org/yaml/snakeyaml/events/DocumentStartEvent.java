package org.yaml.snakeyaml.events;

// Декомпилировано с демаппингом из: org/yaml/snakeyaml/events/DocumentStartEvent.class
// Версия Java: 51
// Обфусцированные имена заменены на читаемые

public final class DocumentStartEvent extends org.yaml.snakeyaml.events.Event {

    // ========== ПОЛЯ ==========
    private final boolean explicit;
    private final org.yaml.snakeyaml.DumperOptions$Version version;
    private final java.util.Map tags;

    // ========== МЕТОДЫ ==========

    public DocumentStartEvent(org.yaml.snakeyaml.error.Mark arg0, org.yaml.snakeyaml.error.Mark arg1, boolean arg2, org.yaml.snakeyaml.DumperOptions$Version arg3, java.util.Map arg4) {
        // Байткод инструкций: 14
        // Вызовы методов: org.yaml.snakeyaml.events.Event.<init>
        // Доступ к полям: org.yaml.snakeyaml.events.DocumentStartEvent.explicit, org.yaml.snakeyaml.events.DocumentStartEvent.version, org.yaml.snakeyaml.events.DocumentStartEvent.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean getExplicit() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.DocumentStartEvent.explicit
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public org.yaml.snakeyaml.DumperOptions$Version getVersion() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.DocumentStartEvent.version
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Map getTags() {
        // Байткод инструкций: 3
        // Доступ к полям: org.yaml.snakeyaml.events.DocumentStartEvent.tags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public org.yaml.snakeyaml.events.Event$ID getEventId() {
        // Байткод инструкций: 2
        // Доступ к полям: org.yaml.snakeyaml.events.Event$ID.DocumentStart
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
