package com.sun.javafx.scene;

// Декомпилировано с демаппингом из: com/sun/javafx/scene/KeyboardShortcutsHandler.class
// Версия Java: 55
// Обфусцированные имена заменены на читаемые

public final class KeyboardShortcutsHandler extends com.sun.javafx.event.BasicEventDispatcher {

    // ========== ПОЛЯ ==========
    private javafx.collections.ObservableMap accelerators;
    private com.sun.javafx.scene.KeyboardShortcutsHandler$CopyOnWriteMap acceleratorsBackingMap;
    private javafx.collections.ObservableMap mnemonics;
    private boolean mnemonicsDisplayEnabled;

    // ========== МЕТОДЫ ==========

    public KeyboardShortcutsHandler() {
        // Байткод инструкций: 6
        // Вызовы методов: com.sun.javafx.event.BasicEventDispatcher.<init>
        // Доступ к полям: com.sun.javafx.scene.KeyboardShortcutsHandler.mnemonicsDisplayEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void addMnemonic(javafx.scene.input.Mnemonic arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.scene.KeyboardShortcutsHandler.getMnemonics, javafx.scene.input.Mnemonic.getKeyCombination, javafx.collections.ObservableMap.get, java.util.ArrayList.<init>, com.sun.javafx.collections.ObservableListWrapper.<init> и другие...
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void removeMnemonic(javafx.scene.input.Mnemonic arg0) {
        // Байткод инструкций: 33
        // Вызовы методов: com.sun.javafx.scene.KeyboardShortcutsHandler.getMnemonics, javafx.scene.input.Mnemonic.getKeyCombination, javafx.collections.ObservableMap.get, javafx.collections.ObservableList.size, javafx.collections.ObservableList.get
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.collections.ObservableMap getMnemonics() {
        // Байткод инструкций: 15
        // Вызовы методов: java.util.HashMap.<init>, com.sun.javafx.collections.ObservableMapWrapper.<init>
        // Доступ к полям: com.sun.javafx.scene.KeyboardShortcutsHandler.mnemonics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.collections.ObservableMap getAccelerators() {
        // Байткод инструкций: 19
        // Вызовы методов: com.sun.javafx.scene.KeyboardShortcutsHandler$CopyOnWriteMap.<init>, com.sun.javafx.collections.ObservableMapWrapper.<init>
        // Доступ к полям: com.sun.javafx.scene.KeyboardShortcutsHandler.accelerators, com.sun.javafx.scene.KeyboardShortcutsHandler.acceleratorsBackingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void traverse(javafx.event.Event arg0, javafx.scene.Node arg1, com.sun.javafx.scene.traversal.Direction arg2) {
        // Байткод инструкций: 8
        // Вызовы методов: com.sun.javafx.scene.NodeHelper.traverse, javafx.event.Event.consume
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void processTraversal(javafx.event.Event arg0) {
        // Байткод инструкций: 87
        // Вызовы методов: javafx.event.Event.getEventType, javafx.scene.input.KeyEvent.isMetaDown, javafx.scene.input.KeyEvent.isControlDown, javafx.scene.input.KeyEvent.isAltDown, javafx.event.Event.getTarget и другие...
        // Доступ к полям: javafx.scene.input.KeyEvent.KEY_PRESSED, com.sun.javafx.scene.KeyboardShortcutsHandler$1.$SwitchMap$javafx$scene$input$KeyCode, com.sun.javafx.scene.traversal.Direction.PREVIOUS, com.sun.javafx.scene.traversal.Direction.NEXT, com.sun.javafx.scene.traversal.Direction.UP
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public javafx.event.Event dispatchBubblingEvent(javafx.event.Event arg0) {
        // Байткод инструкций: 37
        // Вызовы методов: javafx.event.Event.getEventType, javafx.event.Event.isConsumed, com.sun.javafx.scene.KeyboardShortcutsHandler.processAccelerators, com.sun.javafx.scene.KeyboardShortcutsHandler.processTraversal
        // Доступ к полям: javafx.scene.input.KeyEvent.KEY_PRESSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    public javafx.event.Event dispatchCapturingEvent(javafx.event.Event arg0) {
        // Байткод инструкций: 118
        // Вызовы методов: javafx.event.Event.getEventType, com.sun.javafx.PlatformUtil.isMac, javafx.scene.input.KeyEvent.isMetaDown, com.sun.javafx.scene.KeyboardShortcutsHandler.processMnemonics, javafx.scene.input.KeyEvent.isAltDown и другие...
        // Доступ к полям: javafx.scene.input.KeyEvent.KEY_PRESSED, javafx.scene.input.KeyEvent.KEY_TYPED, javafx.scene.input.KeyEvent.KEY_RELEASED, javafx.scene.input.KeyCode.ESCAPE
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return null;
    }

    private void processMnemonics(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 236
        // Строковые константы: " "
        // Вызовы методов: javafx.scene.input.KeyEvent.getEventType, javafx.scene.input.KeyEvent.getTarget, javafx.scene.input.KeyEvent.getCharacter, javafx.scene.input.KeyCode.getKeyCode, javafx.scene.input.KeyEvent.isShiftDown и другие...
        // Доступ к полям: com.sun.javafx.scene.KeyboardShortcutsHandler.mnemonics, javafx.scene.input.KeyEvent.KEY_TYPED, javafx.scene.input.KeyEvent.KEY_PRESSED
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processAccelerators(javafx.scene.input.KeyEvent arg0) {
        // Байткод инструкций: 54
        // Вызовы методов: com.sun.javafx.scene.KeyboardShortcutsHandler$CopyOnWriteMap.lock, java.util.Map.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next и другие...
        // Доступ к полям: com.sun.javafx.scene.KeyboardShortcutsHandler.acceleratorsBackingMap, com.sun.javafx.scene.KeyboardShortcutsHandler$CopyOnWriteMap.backingMap
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    private void processMnemonicsKeyDisplay() {
        // Байткод инструкций: 47
        // Вызовы методов: javafx.collections.ObservableMap.entrySet, java.util.Set.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, java.util.Map$Entry.getValue
        // Доступ к полям: com.sun.javafx.scene.KeyboardShortcutsHandler.mnemonics, com.sun.javafx.scene.KeyboardShortcutsHandler.mnemonicsDisplayEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public boolean isMnemonicsDisplayEnabled() {
        // Байткод инструкций: 3
        // Доступ к полям: com.sun.javafx.scene.KeyboardShortcutsHandler.mnemonicsDisplayEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
        return false;
    }

    public void setMnemonicsDisplayEnabled(boolean arg0) {
        // Байткод инструкций: 11
        // Вызовы методов: com.sun.javafx.scene.KeyboardShortcutsHandler.processMnemonicsKeyDisplay
        // Доступ к полям: com.sun.javafx.scene.KeyboardShortcutsHandler.mnemonicsDisplayEnabled
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

    public void clearNodeMnemonics(javafx.scene.Node arg0) {
        // Байткод инструкций: 39
        // Вызовы методов: javafx.collections.ObservableMap.values, java.util.Collection.iterator, java.util.Iterator.hasNext, java.util.Iterator.next, javafx.collections.ObservableList.iterator
        // Доступ к полям: com.sun.javafx.scene.KeyboardShortcutsHandler.mnemonics
        // ПРИМЕЧАНИЕ: Для полной декомпиляции используйте JD-GUI или CFR
        // Этот декомпилятор показывает структуру и метаданные
    }

}
