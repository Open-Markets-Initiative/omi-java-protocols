package omi.flyweights.nasdaq.psxequities.lastsale.itch.v2_1_2026.enums;

/**
 * Sale Condition Modifier Level 3 value
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleConditionModifierLevel3 {

    /**
     * Extended Hours Trade
     */
    EXTENDED_HOURS_TRADE('T'),

    /**
     * Extended Hours Trade - Reported Late or Out of Sequence
     */
    REPORTED_LATE_OR_OUT_OF_SEQUENCE('U'),

    /**
     * Sold Last – Reported Late But In Sequence
     */
    REPORTED_LATE_BUT_IN_SEQUENCE('L'),

    /**
     * Sold – Out of Sequence
     */
    SOLD_OUT_OF_SEQUENCE('Z'),

    /**
     * Not applicable
     */
    NOT_APPLICABLE(' ');

    private static final SaleConditionModifierLevel3[] BY_WIRE = new SaleConditionModifierLevel3[256];

    static {
        for (SaleConditionModifierLevel3 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleConditionModifierLevel3(char wire) {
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
    public static SaleConditionModifierLevel3 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
