package com.example.whackamole;

public class Mole {
    private int holeIndex;
    private boolean visible;
    private long appearTime;

    public Mole(int holeIndex) {
        this.holeIndex = holeIndex;
        this.visible = false;
    }

    public int getHoleIndex() { return holeIndex; }
    public boolean isVisible() { return visible; }
    public void setVisible(boolean visible) { this.visible = visible; }
    public long getAppearTime() { return appearTime; }
    public void setAppearTime(long appearTime) { this.appearTime = appearTime; }
}
