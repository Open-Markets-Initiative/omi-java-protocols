package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.enums;

/**
 * Scope of the deletion request: FirmID/ProductID/InstrumentType (requires ProductID). InstrumentID must be set to 0.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentType {

    /**
     * All
     */
    ALL('A'),

    /**
     * Simple Instrument
     */
    SIMPLE_INSTRUMENT('O'),

    /**
     * Standard Combination
     */
    STANDARD_COMBINATION('C'),

    /**
     * Stock Combination
     */
    STOCK_COMBINATION('S');

    private static final InstrumentType[] BY_WIRE = new InstrumentType[256];

    static {
        for (InstrumentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    InstrumentType(char wire) {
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
    public static InstrumentType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
