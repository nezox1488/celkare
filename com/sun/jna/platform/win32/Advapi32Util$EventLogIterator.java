package com.sun.jna.platform.win32;

// Декомпилировано с демаппингом из: com/sun/jna/platform/win32/Advapi32Util$EventLogIterator.class
// Версия Java: 49
// Обфусцированные имена заменены на читаемые

public class Advapi32Util$EventLogIterator implements java.lang.Iterable, java.util.Iterator {

    // ========== ПОЛЯ ==========
    private com.sun.jna.platform.win32.WinNT$HANDLE field161;
    private com.sun.jna.Memory _buffer;
    private boolean _done;
    private int _dwRead;
    private com.sun.jna.Pointer _pevlr;
    private int _flags;

    // ========== МЕТОДЫ ==========

    public Advapi32Util$EventLogIterator(java.lang.String arg0) {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32Util$EventLogIterator.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Advapi32Util$EventLogIterator(java.lang.String arg0, java.lang.String arg1, int arg2) {
        // Байткод инструкций: 43
        // Числовые константы: 65536
        // Вызовы методов: java.lang.Object.<init>, com.sun.jna.Memory.<init>, com.sun.jna.platform.win32.Advapi32.OpenEventLog, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._h, com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._buffer, com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._done, com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._dwRead, com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._pevlr
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private boolean read() {
        // Байткод инструкций: 99
        // Вызовы методов: com.sun.jna.ptr.IntByReference.<init>, com.sun.jna.Memory.size, com.sun.jna.platform.win32.Advapi32.ReadEventLog, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.ptr.IntByReference.getValue и другие...
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._done, com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._dwRead, com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._h, com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._flags
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void close() {
        // Байткод инструкций: 23
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32.CloseEventLog, com.sun.jna.platform.win32.Kernel32.GetLastError, com.sun.jna.platform.win32.Win32Exception.<init>
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._done, com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._h, com.sun.jna.platform.win32.Advapi32.INSTANCE, com.sun.jna.platform.win32.Kernel32.INSTANCE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.util.Iterator iterator() {
        // Байткод инструкций: 2
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasNext() {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32Util$EventLogIterator.read
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._done
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public com.sun.jna.platform.win32.Advapi32Util$EventLogRecord next() {
        // Байткод инструкций: 26
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32Util$EventLogIterator.read, com.sun.jna.platform.win32.Advapi32Util$EventLogRecord.<init>, com.sun.jna.platform.win32.Advapi32Util$EventLogRecord.getLength, com.sun.jna.Pointer.share
        // Доступ к полям: com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._pevlr, com.sun.jna.platform.win32.Advapi32Util$EventLogIterator._dwRead
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void remove() {
        // Байткод инструкций: 1
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object next() {
        // Байткод инструкций: 3
        // Вызовы методов: com.sun.jna.platform.win32.Advapi32Util$EventLogIterator.next
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

}
