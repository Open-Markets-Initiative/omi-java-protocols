package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Type of exemption
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExemptionSituation {

    /**
     * Specialists Non Exempted
     */
    SPECIALISTS_NON_EXEMPTED('0'),

    /**
     * Specialists Exempted In The Buy Side
     */
    SPECIALISTS_EXEMPTED_IN_THE_BUY_SIDE('1'),

    /**
     * Specialists Exempted In The Sell Side
     */
    SPECIALISTS_EXEMPTED_IN_THE_SELL_SIDE('2'),

    /**
     * Specialists Exempted In Both Sides Buy And Sell
     */
    SPECIALISTS_EXEMPTED_IN_BOTH_SIDES_BUY_AND_SELL('3');

    private static final ExemptionSituation[] BY_WIRE = new ExemptionSituation[256];

    static {
        for (ExemptionSituation value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExemptionSituation(char wire) {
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
    public static ExemptionSituation get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
