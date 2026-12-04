package omi.flyweights.siac.cqs.snapshot.cta.v2_1_hft.enums;

/**
 * Identifies the instrument type relevant to the quote
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum InstrumentType {

    /**
     * Cta Eligible Equity
     */
    CTA_ELIGIBLE_EQUITY('0'),

    /**
     * Local Issue
     */
    LOCAL_ISSUE('1'),

    /**
     * Corporate Bond
     */
    CORPORATE_BOND('2'),

    /**
     * Government Bond
     */
    GOVERNMENT_BOND('3');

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
