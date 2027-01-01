package omi.flyweights.cboe.dxeequities.binaryorderentry.boe3.v1_3.enums;

/**
 * The CCP handling the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Ccp {

    /**
     * Cboe Clear
     */
    CBOE_CLEAR('E'),

    /**
     * LCH Ltd (London)
     */
    LCH_LTD('L'),

    /**
     * SIX x-clear
     */
    SIX_X_CLEAR('X'),

    /**
     * Clearing suppressed for self-match
     */
    NONE('N');

    private static final Ccp[] BY_WIRE = new Ccp[256];

    static {
        for (Ccp value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Ccp(char wire) {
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
    public static Ccp get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
