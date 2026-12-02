package omi.flyweights.cboe.cboeeurope.tradereporting.boe.v2_0_40.enums;

/**
 * Reason for a Trade Capture Report reject or decline. See Reason Codes (§ 8, p. 73) for a list of possible reasons.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Reason {

    /**
     * Admin
     */
    ADMIN('A'),

    /**
     * Symbol Not Supported
     */
    SYMBOL_NOT_SUPPORTED('Y'),

    /**
     * Unforseen Reason
     */
    UNFORSEEN_REASON('Z');

    private static final Reason[] BY_WIRE = new Reason[256];

    static {
        for (Reason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Reason(char wire) {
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
    public static Reason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
