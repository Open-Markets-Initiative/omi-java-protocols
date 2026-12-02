package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v3_0_0.enums;

/**
 * Scope of the deletion request: P=Product (requires ProductID, InstrumentID must be 0), I=Instrument (requires InstrumentID, ProductID must be 0), F=Firm (ProductId and InstrumentId must be set to zero)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Scope {

    /**
     * Cancel all open orders for the specified FirmID/ProductID/InstrumentType
     */
    PRODUCT('P'),

    /**
     * Cancel all the open orders for the specified FirmID/InstrumentID
     */
    INSTRUMENT('I'),

    /**
     * Cancel all open orders for the specified FirmID/InstrumentType
     */
    FIRM('F');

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
