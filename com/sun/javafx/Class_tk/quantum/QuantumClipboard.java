package com.sun.javafx.tk.quantum;

// Декомпилировано с демаппингом из: com/sun/javafx/tk/quantum/QuantumClipboard.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

final class QuantumClipboard implements com.sun.javafx.tk.TKClipboard {

    // ========== ПОЛЯ ==========
    private com.sun.glass.ui.ClipboardAssistance systemAssistant;
    private java.security.AccessControlContext accessContext;
    private boolean isCaching;
    private java.util.List dataCache;
    private java.util.Set transferModesCache;
    private javafx.scene.image.Image dragImage;
    private double dragOffsetX;
    private double dragOffsetY;
    private static com.sun.glass.ui.ClipboardAssistance currentDragboard;
    private static final java.util.regex.Pattern findTagIMG;

    // ========== МЕТОДЫ ==========

    private QuantumClipboard() {
        // Байткод инструкций: 15
        // Вызовы методов: java.lang.Object.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.accessContext, com.sun.javafx.tk.quantum.QuantumClipboard.dragImage, com.sun.javafx.tk.quantum.QuantumClipboard.dragOffsetX, com.sun.javafx.tk.quantum.QuantumClipboard.dragOffsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setSecurityContext(java.security.AccessControlContext arg0) {
        // Байткод инструкций: 13
        // Строковые константы: "Clipboard security context has..."
        // Вызовы методов: java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.accessContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private java.security.AccessControlContext getAccessControlContext() {
        // Байткод инструкций: 12
        // Строковые константы: "Clipboard security context has..."
        // Вызовы методов: java.lang.RuntimeException.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.accessContext
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static com.sun.javafx.tk.quantum.QuantumClipboard getClipboardInstance(com.sun.glass.ui.ClipboardAssistance arg0) {
        // Байткод инструкций: 12
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumClipboard.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant, com.sun.javafx.tk.quantum.QuantumClipboard.isCaching
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static com.sun.glass.ui.ClipboardAssistance getCurrentDragboard() {
        // Байткод инструкций: 2
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.currentDragboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    static void releaseCurrentDragboard() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.currentDragboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static com.sun.javafx.tk.quantum.QuantumClipboard getDragboardInstance(com.sun.glass.ui.ClipboardAssistance arg0, boolean arg1) {
        // Байткод инструкций: 17
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumClipboard.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant, com.sun.javafx.tk.quantum.QuantumClipboard.isCaching, com.sun.javafx.tk.quantum.QuantumClipboard.currentDragboard
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public static int transferModesToClipboardActions(java.util.Set arg0) {
        // Байткод инструкций: 48
        // Числовые константы: 1073741824
        // Вызовы методов: java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.scene.input.TransferMode.ordinal, java.lang.IllegalArgumentException.<init>
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard$2.$SwitchMap$javafx$scene$input$TransferMode
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0;
    }

    public void setSupportedTransferMode(java.util.Set arg0) {
        // Байткод инструкций: 15
        // Вызовы методов: com.sun.javafx.tk.quantum.QuantumClipboard.transferModesToClipboardActions, com.sun.glass.ui.ClipboardAssistance.setSupportedActions
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.isCaching, com.sun.javafx.tk.quantum.QuantumClipboard.transferModesCache, com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public static java.util.Set clipboardActionsToTransferModes(int arg0) {
        // Байткод инструкций: 32
        // Числовые константы: 1073741824
        // Вызовы методов: java.util.EnumSet.noneOf, java.util.Set.add
        // Доступ к полям: javafx.scene.input.TransferMode.COPY, javafx.scene.input.TransferMode.MOVE, javafx.scene.input.TransferMode.LINK
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public java.util.Set getTransferModes() {
        // Байткод инструкций: 23
        // Вызовы методов: java.util.EnumSet.copyOf, com.sun.glass.ui.ClipboardAssistance.getSupportedSourceActions, com.sun.javafx.tk.quantum.QuantumClipboard.clipboardActionsToTransferModes
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.transferModesCache, com.sun.javafx.tk.quantum.QuantumClipboard.currentDragboard, com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public void setDragView(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dragImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDragViewOffsetX(double arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dragOffsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void setDragViewOffsetY(double arg0) {
        // Байткод инструкций: 4
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dragOffsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.scene.image.Image getDragView() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dragImage
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public double getDragViewOffsetX() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dragOffsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public double getDragViewOffsetY() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dragOffsetY
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return 0.0;
    }

    public void close() {
        // Байткод инструкций: 4
        // Вызовы методов: com.sun.glass.ui.ClipboardAssistance.close
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void flush() {
        // Байткод инструкций: 21
        // Вызовы методов: java.util.List.toArray, com.sun.javafx.tk.quantum.QuantumClipboard.putContentToPeer, com.sun.javafx.tk.quantum.QuantumClipboard.clearCache, com.sun.javafx.tk.quantum.QuantumClipboard.clearDragView, com.sun.glass.ui.ClipboardAssistance.flush
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.isCaching, com.sun.javafx.tk.quantum.QuantumClipboard.dataCache, com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public java.lang.Object getContent(javafx.scene.input.DataFormat arg0) {
        // Байткод инструкций: 150
        // Строковые константы: "text/uri-list", "application/x-java-file-list"
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.util.Pair.getKey, javafx.util.Pair.getValue и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dataCache, com.sun.javafx.tk.quantum.QuantumClipboard.currentDragboard, com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant, javafx.scene.input.DataFormat.IMAGE, javafx.scene.input.DataFormat.URL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static javafx.scene.image.Image convertObjectToImage(java.lang.Object arg0) {
        // Байткод инструкций: 61
        // Вызовы методов: java.nio.ByteBuffer.rewind, java.nio.ByteBuffer.getInt, com.sun.glass.ui.Application.GetApplication, java.nio.ByteBuffer.slice, com.sun.glass.ui.Application.createPixels и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private javafx.scene.image.Image readImage() {
        // Байткод инструкций: 141
        // Строковые константы: "application/x-java-rawimage", "text/html", "jar" и еще 6
        // Вызовы методов: com.sun.glass.ui.ClipboardAssistance.getData, com.sun.javafx.tk.quantum.QuantumClipboard.parseIMG, java.lang.System.getSecurityManager, com.sun.javafx.tk.quantum.QuantumClipboard.getAccessControlContext, java.net.URL.<init> и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.currentDragboard, com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private java.lang.String parseIMG(java.lang.Object arg0) {
        // Байткод инструкций: 28
        // Вызовы методов: java.util.regex.Pattern.matcher, java.util.regex.Matcher.find, java.util.regex.Matcher.group
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.findTagIMG
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean placeImage(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 42
        // Строковые константы: "application/x-java-rawimage", "text/uri-list"
        // Вызовы методов: javafx.scene.image.Image.getUrl, com.sun.javafx.tk.quantum.PixelUtils.supportedFormatType, com.sun.javafx.tk.Toolkit.getImageAccessor, com.sun.javafx.tk.Toolkit$ImageAccessor.getPlatformImage, com.sun.javafx.tk.quantum.PixelUtils.imageToPixels
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public java.util.Set getContentTypes() {
        // Байткод инструкций: 143
        // Строковые константы: "application/x-java-rawimage", "text/uri-list", "application/x-java-file-list" и еще 2
        // Вызовы методов: java.util.HashSet.<init>, java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.util.Pair.getKey и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dataCache, com.sun.javafx.tk.quantum.QuantumClipboard.currentDragboard, com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant, javafx.scene.input.DataFormat.IMAGE, javafx.scene.input.DataFormat.URL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public boolean hasContent(javafx.scene.input.DataFormat arg0) {
        // Байткод инструкций: 122
        // Строковые константы: "application/x-java-rawimage", "text/uri-list", "text/html" и еще 2
        // Вызовы методов: java.util.List.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.util.Pair.getKey, com.sun.glass.ui.ClipboardAssistance.getMimeTypes и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dataCache, com.sun.javafx.tk.quantum.QuantumClipboard.currentDragboard, com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant, javafx.scene.input.DataFormat.IMAGE, javafx.scene.input.DataFormat.URL
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private static java.nio.ByteBuffer prepareImage(javafx.scene.image.Image arg0) {
        // Байткод инструкций: 53
        // Вызовы методов: javafx.scene.image.Image.getPixelReader, javafx.scene.image.Image.getWidth, javafx.scene.image.Image.getHeight, javafx.scene.image.WritablePixelFormat.getByteBgraInstance, javafx.scene.image.PixelReader.getPixels и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private static java.nio.ByteBuffer prepareOffset(double arg0, double arg1) {
        // Байткод инструкций: 18
        // Вызовы методов: java.nio.ByteBuffer.allocate, java.nio.ByteBuffer.rewind, java.nio.ByteBuffer.putInt
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private boolean putContentToPeer(javafx.util.Pair[] arg0) {
        // Байткод инструкций: 274
        // Строковые константы: "text/uri-list", "text/rtf", "application/x-java-file-list" и еще 4
        // Вызовы методов: com.sun.glass.ui.ClipboardAssistance.emptyCache, javafx.util.Pair.getKey, javafx.util.Pair.getValue, com.sun.javafx.tk.quantum.QuantumClipboard.convertObjectToImage, com.sun.javafx.tk.quantum.QuantumClipboard.placeImage и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant, javafx.scene.input.DataFormat.IMAGE, javafx.scene.input.DataFormat.URL, javafx.scene.input.DataFormat.RTF, javafx.scene.input.DataFormat.FILES
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public boolean putContent(javafx.util.Pair[] arg0) {
        // Байткод инструкций: 94
        // Строковые константы: "Clipboard.putContent: null dat...", "Clipboard.putContent: null dat..."
        // Вызовы методов: javafx.util.Pair.getKey, javafx.util.Pair.getValue, java.lang.NullPointerException.<init>, java.util.ArrayList.<init>, java.util.List.add и другие...
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.isCaching, com.sun.javafx.tk.quantum.QuantumClipboard.dataCache, com.sun.javafx.tk.quantum.QuantumClipboard.systemAssistant
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    private void clearCache() {
        // Байткод инструкций: 7
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dataCache, com.sun.javafx.tk.quantum.QuantumClipboard.transferModesCache
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void clearDragView() {
        // Байткод инструкций: 10
        // Доступ к полям: com.sun.javafx.tk.quantum.QuantumClipboard.dragImage, com.sun.javafx.tk.quantum.QuantumClipboard.dragOffsetY, com.sun.javafx.tk.quantum.QuantumClipboard.dragOffsetX
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
