package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * The field informing about the system of listing the instrument
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuotationSystem {

    /**
     * Not Applicable
     */
    NA((short) 1),

    /**
     * Single price quotation system with a single fixing
     */
    SINGLE_PRICE_SINGLE_FIXING((short) 2),

    /**
     * Continuous trading
     */
    CONTINUOUS_TRADING((short) 3),

    /**
     * Single price quotation system with two fixings
     */
    SINGLE_PRICE_TWO_FIXINGS((short) 4);

    private static final QuotationSystem[] BY_WIRE = new QuotationSystem[256];

    static {
        for (QuotationSystem value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuotationSystem(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuotationSystem get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
