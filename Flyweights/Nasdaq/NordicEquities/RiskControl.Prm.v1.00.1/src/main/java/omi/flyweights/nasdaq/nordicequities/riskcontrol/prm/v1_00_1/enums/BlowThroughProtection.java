package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums;

/**
 * Enable blow through protection, previous value kept if ?
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BlowThroughProtection {

    /**
     * Enabled
     */
    ENABLED('Y'),

    /**
     * Disabled
     */
    DISABLED('N'),

    /**
     * Previous Value Kept
     */
    PREVIOUS_VALUE_KEPT('?');

    private static final BlowThroughProtection[] BY_WIRE = new BlowThroughProtection[256];

    static {
        for (BlowThroughProtection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BlowThroughProtection(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BlowThroughProtection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
