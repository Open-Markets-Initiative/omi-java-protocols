package omi.flyweights.nyse.amexoptions.binarygateway.pillarstream.v3_28.enums;

/**
 * Contra side capacity
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ContraCustomerOrFirm {

    /**
     * Not Applicable
     */
    NOT_APPLICABLE((short) 0),

    /**
     * Customer
     */
    CUSTOMER((short) 1),

    /**
     * Firm
     */
    FIRM((short) 2),

    /**
     * Broker
     */
    BROKER((short) 3),

    /**
     * Market Maker
     */
    MARKET_MAKER((short) 4),

    /**
     * Away Market Maker
     */
    AWAY_MARKET_MAKER((short) 5),

    /**
     * Prof customer
     */
    PROF_CUSTOMER((short) 6);

    private static final ContraCustomerOrFirm[] BY_WIRE = new ContraCustomerOrFirm[256];

    static {
        for (ContraCustomerOrFirm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ContraCustomerOrFirm(short wire) {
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
    public static ContraCustomerOrFirm get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
