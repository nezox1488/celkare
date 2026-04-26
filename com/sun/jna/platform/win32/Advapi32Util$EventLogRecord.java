package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Advapi32Util$EventLogRecord.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Advapi32Util$EventLogRecord {

    // ========== ПОЛЯ ==========
    private com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD _record;
    private java.lang.String _source;
    private byte[] _data;
    private java.lang.String[] _strings;

    // ========== МЕТОДЫ ==========

    public com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD getRecord() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._record
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getEventId() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.intValue
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._record, com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD.EventID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String getSource() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._source
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public int getStatusCode() {
        // Байткод инструкций: 7
        // Числовые константы: 65535
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.intValue
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._record, com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD.EventID
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getRecordNumber() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.intValue
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._record, com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD.RecordNumber
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public int getLength() {
        // Байткод инструкций: 5
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$DWORD.intValue
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._record, com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD.Length
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public java.lang.String[] getStrings() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._strings
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public com.sun.jna.platform.win32.Advapi32Util$EventLogType getType() {
        // Байткод инструкций: 36
        // Строковые константы: "Invalid type: "
        // Вызовы методов: com.sun.jna.platform.win32.WinDef$WORD.intValue, java.lang.StringBuilder.<init>, java.lang.StringBuilder.append, java.lang.StringBuilder.toString, java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._record, com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD.EventType, com.sun.jna.platform.win32.Advapi32Util$EventLogType.Informational, com.sun.jna.platform.win32.Advapi32Util$EventLogType.AuditFailure, com.sun.jna.platform.win32.Advapi32Util$EventLogType.AuditSuccess
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public byte[] getData() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public Advapi32Util$EventLogRecord(com.sun.jna.Pointer arg0) {
        // Байткод инструкций: 96
        // Вызовы методов: java.lang.Object.<init>, com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD.<init>, com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD.size, com.sun.jna.Pointer.getString, com.sun.jna.platform.win32.WinDef$DWORD.intValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._record, com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._source, com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD.DataLength, com.sun.jna.platform.win32.WinNT$EVENTLOGRECORD.DataOffset, com.sun.jna.platform.win32.Advapi32Util$EventLogRecord._data
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
