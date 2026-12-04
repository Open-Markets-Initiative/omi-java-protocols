package omi.flyweights.cboe.edgxequities.tcpdepthofbook.asciipitch.v1_15_16.enums;

/**
 * Trading Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltStatus {

    /**
     * Accepting Orders For Queuing
     */
    ACCEPTING_ORDERS_FOR_QUEUING('A'),

    /**
     * Halted
     */
    HALTED('H'),

    /**
     * Quote Only Cboe Listings
     */
    QUOTE_ONLY_CBOE_LISTINGS('Q'),

    /**
     * Exchange Specific Suspension
     */
    EXCHANGE_SPECIFIC_SUSPENSION('S'),

    /**
     * Trading
     */
    TRADING('T');

    private static final HaltStatus[] BY_WIRE = new HaltStatus[256];

    static {
        for (HaltStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HaltStatus(char wire) {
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
    public static HaltStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
