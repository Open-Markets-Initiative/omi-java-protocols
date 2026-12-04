package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums;

/**
 * Scope of the deletion request: specified FirmID/ProductID/InstrumentType (requires ProductID). InstrumentID must be set to 0. for the specified FirmID/InstrumentID (requires InstrumentID). ProductID must be set to 0. specified FirmID/InstrumentType. ProductId and InstrumentId must be set to zero(0).
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Scope {

    /**
     * Product - Cancel all open orders for the
     */
    PRODUCT_CANCEL_ALL_OPEN_ORDERS_FOR_THE('P'),

    /**
     * Instrument - Cancel all the open orders
     */
    INSTRUMENT_CANCEL_ALL_THE_OPEN_ORDERS('I'),

    /**
     * Firm - Cancel all open orders for the
     */
    FIRM_CANCEL_ALL_OPEN_ORDERS_FOR_THE('F');

    private static final Scope[] BY_WIRE = new Scope[256];

    static {
        for (Scope value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Scope(char wire) {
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
    public static Scope get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
