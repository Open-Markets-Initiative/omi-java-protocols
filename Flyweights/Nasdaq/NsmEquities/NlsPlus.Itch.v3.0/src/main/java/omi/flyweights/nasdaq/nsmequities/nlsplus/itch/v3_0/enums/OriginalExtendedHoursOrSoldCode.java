package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v3_0.enums;

/**
 * Used for Extended Hours or Sold codes
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginalExtendedHoursOrSoldCode {

    /**
     * Extended Hours Trade
     */
    EXTENDED_HOURS_TRADE('T'),

    /**
     * Extended Hours Trade, Reported Late or Out of Sequence
     */
    EXTENDED_HOURS_TRADE_REPORTED_LATE('U'),

    /**
     * Sold Last, Reported Late But In Sequence
     */
    SOLD_LAST('L'),

    /**
     * Sold, Out of Sequence
     */
    SOLD_OUT_OF_SEQUENCE('Z'),

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' ');

    private static final OriginalExtendedHoursOrSoldCode[] BY_WIRE = new OriginalExtendedHoursOrSoldCode[256];

    static {
        for (OriginalExtendedHoursOrSoldCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginalExtendedHoursOrSoldCode(char wire) {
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
    public static OriginalExtendedHoursOrSoldCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
