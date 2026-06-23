package com.shaurya.elytratoggle;

public class ElytraToggle implements IElytraToggle {
    private boolean enabled = true;

    @Override
    public boolean isEnabled() { return enabled; }

    @Override
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
}
