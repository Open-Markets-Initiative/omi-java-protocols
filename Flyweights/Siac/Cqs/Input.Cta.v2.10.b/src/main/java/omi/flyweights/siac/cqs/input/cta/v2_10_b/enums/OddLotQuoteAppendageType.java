package omi.flyweights.siac.cqs.input.cta.v2_10_b.enums;

/**
 * Identifies the type of Odd Lot Quote appendage on a Partial Reject Message (Short, Long, or Extended)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OddLotQuoteAppendageType {

    /**
     * Odd Lot Quote Short Appendage
     */
    ODD_LOT_QUOTE_SHORT_APPENDAGE('S'),

    /**
     * Odd Lot Quote Long Appendage
     */
    ODD_LOT_QUOTE_LONG_APPENDAGE('L'),

    /**
     * Odd Lot Quote Extended Appendage
     */
    ODD_LOT_QUOTE_EXTENDED_APPENDAGE('E');

    private static final OddLotQuoteAppendageType[] BY_WIRE = new OddLotQuoteAppendageType[256];

    static {
        for (OddLotQuoteAppendageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OddLotQuoteAppendageType(char wire) {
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
    public static OddLotQuoteAppendageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
