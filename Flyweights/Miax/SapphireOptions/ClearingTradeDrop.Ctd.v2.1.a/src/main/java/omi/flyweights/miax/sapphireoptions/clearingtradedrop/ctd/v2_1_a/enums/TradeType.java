package omi.flyweights.miax.sapphireoptions.clearingtradedrop.ctd.v2_1_a.enums;

/**
 * Trade Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TradeType {

    /**
     * Automatic execution by the system
     */
    AUTOMATIC('A'),

    /**
     * Manual trade that Traders requested Sapphire personnel to enter
     */
    MANUAL('M');

    private static final TradeType[] BY_WIRE = new TradeType[256];

    static {
        for (TradeType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TradeType(char wire) {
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
    public static TradeType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
