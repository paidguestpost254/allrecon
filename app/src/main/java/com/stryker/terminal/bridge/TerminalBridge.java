package com.stryker.terminal.bridge;
import android.content.Context;
public class TerminalBridge {
    public TerminalBridge(Context ctx) {}
    public static TerminalBridge init(Context ctx) { return new TerminalBridge(ctx); }
    public void start() {}
    public void stop() {}
    public boolean isRunning() { return false; }
    public Object getSession() { return null; }
}
