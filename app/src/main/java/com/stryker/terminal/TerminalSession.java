package com.stryker.terminal;
public class TerminalSession {
    public void create() {}
    public void destroy() {}
    public boolean isCreated() { return false; }
    public void write(String data) {}
    public void setSize(int cols, int rows) {}
    public interface Callback {
        void onCreated(TerminalSession session);
        void onTextChanged(TerminalSession session);
        void onFinished(TerminalSession session);
    }
    public void addUpdateCallback(Callback cb) {}
    public void removeUpdateCallback(Callback cb) {}
}
