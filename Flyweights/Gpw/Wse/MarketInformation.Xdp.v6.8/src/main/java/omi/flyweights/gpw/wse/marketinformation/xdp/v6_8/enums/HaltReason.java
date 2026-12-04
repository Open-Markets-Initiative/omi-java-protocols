package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums;

/**
 * Indicates the origin of halting for an instrument
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum HaltReason {

    /**
     * Halted No Liquidity Provider
     */
    HALTED_NO_LIQUIDITY_PROVIDER('R'),

    /**
     * Trade Price Outside Dynamic Collars
     */
    TRADE_PRICE_OUTSIDE_DYNAMIC_COLLARS('C'),

    /**
     * Manual Halting By Market Operations
     */
    MANUAL_HALTING_BY_MARKET_OPERATIONS('M'),

    /**
     * Regulatory Halting Deactivating Barrier Reached
     */
    REGULATORY_HALTING_DEACTIVATING_BARRIER_REACHED('W'),

    /**
     * Regulatory Halting Underlying Halted
     */
    REGULATORY_HALTING_UNDERLYING_HALTED('X'),

    /**
     * Regulatory Halting By Mo
     */
    REGULATORY_HALTING_BY_MO('G'),

    /**
     * Trade Price Outside Static Collars
     */
    TRADE_PRICE_OUTSIDE_STATIC_COLLARS('S'),

    /**
     * Number Of Orders Alert
     */
    NUMBER_OF_ORDERS_ALERT('A'),

    /**
     * Instrument Not Halted Or Information Not Available
     */
    INSTRUMENT_NOT_HALTED_OR_INFORMATION_NOT_AVAILABLE(' ');

    private static final HaltReason[] BY_WIRE = new HaltReason[256];

    static {
        for (HaltReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    HaltReason(char wire) {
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
    public static HaltReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
