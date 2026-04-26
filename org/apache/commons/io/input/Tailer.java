package org.apache.commons.io.input;

// Декомпилировано с демаппингом из: org/apache/commons/io/input/Tailer.class
// Версия Java: 50
// Обфусцированные имена заменены на читаемые

public class Tailer implements java.lang.Runnable {

    // ========== ПОЛЯ ==========
    private static final int DEFAULT_DELAY_MILLIS = 1000;
    private static final java.lang.String RAF_MODE = "r";
    private static final int DEFAULT_BUFSIZE = 4096;
    private static final java.nio.charset.Charset DEFAULT_CHARSET;
    private final byte[] inbuf;
    private final java.io.File file;
    private final java.nio.charset.Charset cset;
    private final long delayMillis;
    private final boolean end;
    private final org.apache.commons.io.input.TailerListener listener;
    private final boolean reOpen;
    private volatile boolean run;

    // ========== МЕТОДЫ ==========

    public Tailer(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 1000
        // Вызовы методов: org.apache.commons.io.input.Tailer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Tailer(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1, long arg2) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.Tailer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Tailer(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1, long arg2, boolean arg3) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.input.Tailer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Tailer(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1, long arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.io.input.Tailer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Tailer(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1, long arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.io.input.Tailer.<init>
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Tailer(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1, long arg2, boolean arg3, boolean arg4, int arg5) {
        // Байткод инструкций: 10
        // Вызовы методов: org.apache.commons.io.input.Tailer.<init>
        // Доступ к полям: org.apache.commons.io.input.Tailer.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public Tailer(java.io.File arg0, java.nio.charset.Charset arg1, org.apache.commons.io.input.TailerListener arg2, long arg3, boolean arg4, boolean arg5, int arg6) {
        // Байткод инструкций: 31
        // Вызовы методов: java.lang.Object.<init>, org.apache.commons.io.input.TailerListener.init
        // Доступ к полям: org.apache.commons.io.input.Tailer.run, org.apache.commons.io.input.Tailer.file, org.apache.commons.io.input.Tailer.delayMillis, org.apache.commons.io.input.Tailer.end, org.apache.commons.io.input.Tailer.inbuf
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static org.apache.commons.io.input.Tailer create(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1, long arg2, boolean arg3, int arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.input.Tailer.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.input.Tailer create(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1, long arg2, boolean arg3, boolean arg4, int arg5) {
        // Байткод инструкций: 9
        // Вызовы методов: org.apache.commons.io.input.Tailer.create
        // Доступ к полям: org.apache.commons.io.input.Tailer.DEFAULT_CHARSET
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.input.Tailer create(java.io.File arg0, java.nio.charset.Charset arg1, org.apache.commons.io.input.TailerListener arg2, long arg3, boolean arg4, boolean arg5, int arg6) {
        // Байткод инструкций: 23
        // Вызовы методов: org.apache.commons.io.input.Tailer.<init>, java.lang.Thread.<init>, java.lang.Thread.setDaemon, java.lang.Thread.start
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.input.Tailer create(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1, long arg2, boolean arg3) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.Tailer.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.input.Tailer create(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1, long arg2, boolean arg3, boolean arg4) {
        // Байткод инструкций: 8
        // Вызовы методов: org.apache.commons.io.input.Tailer.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.input.Tailer create(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1, long arg2) {
        // Байткод инструкций: 6
        // Вызовы методов: org.apache.commons.io.input.Tailer.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static org.apache.commons.io.input.Tailer create(java.io.File arg0, org.apache.commons.io.input.TailerListener arg1) {
        // Байткод инструкций: 6
        // Числовые константы: 1000
        // Вызовы методов: org.apache.commons.io.input.Tailer.create
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.io.File getFile() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.Tailer.file
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    protected boolean getRun() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.Tailer.run
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public long getDelay() {
        // Байткод инструкций: 3
        // Доступ к полям: org.apache.commons.io.input.Tailer.delayMillis
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

    public void run() {
        // Байткод инструкций: 202
        // Строковые константы: "r", "r", "r"
        // Вызовы методов: org.apache.commons.io.input.Tailer.getRun, java.io.RandomAccessFile.<init>, org.apache.commons.io.input.TailerListener.fileNotFound, java.lang.Thread.sleep, java.io.File.length и другие...
        // Доступ к полям: org.apache.commons.io.input.Tailer.file, org.apache.commons.io.input.Tailer.listener, org.apache.commons.io.input.Tailer.delayMillis, org.apache.commons.io.input.Tailer.end, org.apache.commons.io.input.Tailer.reOpen
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void stop(java.lang.Exception arg0) {
        // Байткод инструкций: 7
        // Вызовы методов: org.apache.commons.io.input.TailerListener.handle, org.apache.commons.io.input.Tailer.stop
        // Доступ к полям: org.apache.commons.io.input.Tailer.listener
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void stop() {
        // Байткод инструкций: 4
        // Доступ к полям: org.apache.commons.io.input.Tailer.run
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private long readLines(java.io.RandomAccessFile arg0) throws java.io.IOException {
        // Байткод инструкций: 123
        // Вызовы методов: java.io.ByteArrayOutputStream.<init>, java.io.RandomAccessFile.getFilePointer, org.apache.commons.io.input.Tailer.getRun, java.io.RandomAccessFile.read, java.io.ByteArrayOutputStream.toByteArray и другие...
        // Доступ к полям: org.apache.commons.io.input.Tailer.inbuf, org.apache.commons.io.input.Tailer.listener, org.apache.commons.io.input.Tailer.cset
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0L;
    }

}
