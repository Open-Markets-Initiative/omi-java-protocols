package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_18.enums;

/**
 * Corresponds to LegPositionEffect (564) in Cboe FIX. Indicates status of client position in option for this leg. O = Open C = Close N = None Orders must specify LegPositionEffect. How- ever, orders with AccountType value of 3 (House Trader) may specify a value of “N” for each leg. For House Trader, this repeating group is only needed if a non-zero value of NoLegs is used.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LegPositionEffect {

    /**
     * Open
     */
    OPEN('O'),

    /**
     * Close
     */
    CLOSE('C'),

    /**
     * None Orders must specify LegPositionEffect. How- ever, orders with AccountType value of 3 (House Trader) may specify a value of “N” for each leg. For House Trader, this repeating group is only needed if a non-zero value of NoLegs is used.
     */
    NONE('N');

    private static final LegPositionEffect[] BY_WIRE = new LegPositionEffect[256];

    static {
        for (LegPositionEffect value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LegPositionEffect(char wire) {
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
    public static LegPositionEffect get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
