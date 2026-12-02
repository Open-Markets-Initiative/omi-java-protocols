package omi.flyweights.cboe.cedxderivatives.multicastdepthofbook.pitch.v1_11.enums;

/**
 * MMT Level 3.4
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ModificationIndicator {

    /**
     * Indicates A Modification Of A Previously Reported Trade
     */
    INDICATES_A_MODIFICATION_OF_A_PREVIOUSLY_REPORTED_TRADE('A'),

    /**
     * Indicates A Cancellation Of A Previously Reported Trade
     */
    INDICATES_A_CANCELLATION_OF_A_PREVIOUSLY_REPORTED_TRADE('C'),

    /**
     * Not Specified
     */
    NOT_SPECIFIED('-');

    private static final ModificationIndicator[] BY_WIRE = new ModificationIndicator[256];

    static {
        for (ModificationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ModificationIndicator(char wire) {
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
    public static ModificationIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
