package omi.flyweights.nasdaq.nasdaqcanada.basic.itch.v1_6.enums;

/**
 * Used for Trade Attribute Information
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SaleConditionModifierLevel {

    /**
     * Regular Trade
     */
    REGULAR_TRADE(' '),

    /**
     * Bypass (Crosses Only)
     */
    BYPASS('B'),

    /**
     * M-ELO
     */
    M_ELO('L'),

    /**
     * CXD Pure Stream
     */
    CXD_PURE_STREAM('P');

    private static final SaleConditionModifierLevel[] BY_WIRE = new SaleConditionModifierLevel[256];

    static {
        for (SaleConditionModifierLevel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SaleConditionModifierLevel(char wire) {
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
    public static SaleConditionModifierLevel get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
