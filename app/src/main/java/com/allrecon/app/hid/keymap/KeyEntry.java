package com.allrecon.app.hid.keymap;
import com.allrecon.utils.AllReconLog;

import com.allrecon.app.hid.report.KeyReport;

public final class KeyEntry {

    public final int modifier;
    public final int keycode;

    public KeyEntry(int modifier, int keycode) {
        this.modifier = modifier;
        this.keycode = keycode;
    }

    public KeyReport toReport() {
        return KeyReport.singleKey(modifier, keycode);
    }
}
