package com.allrecon.app.hid.ducky;
import com.allrecon.utils.AllReconLog;

import androidx.annotation.NonNull;

import java.util.Collections;
import java.util.List;

public final class Program {

    public final List<Step> steps;
    public final long defaultDelay;
    public final long defaultCharDelay;

    public Program(@NonNull List<Step> steps, long defaultDelay, long defaultCharDelay) {
        this.steps = Collections.unmodifiableList(steps);
        this.defaultDelay = defaultDelay;
        this.defaultCharDelay = defaultCharDelay;
    }
}
