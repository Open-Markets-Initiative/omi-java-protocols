package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

/**
 * Used for Board Lot Eligibility Information
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SalesConditionModifierLevel4 {

    /**
     * Odd Lot
     */
    ODD_LOT('A'),

    /**
     * Board Lot or Larger
     */
    BOARD_LOT_OR_LARGER('B');

    private static final SalesConditionModifierLevel4[] BY_WIRE = new SalesConditionModifierLevel4[256];

    static {
        for (SalesConditionModifierLevel4 value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SalesConditionModifierLevel4(char wire) {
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
    public static SalesConditionModifierLevel4 get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
