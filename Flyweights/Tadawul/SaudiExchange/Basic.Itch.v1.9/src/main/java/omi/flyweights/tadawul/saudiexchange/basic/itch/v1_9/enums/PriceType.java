package omi.flyweights.tadawul.saudiexchange.basic.itch.v1_9.enums;

/**
 * Orderbook Price Types
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceType {

    /**
     * Close Price
     */
    CLOSE_PRICE('C'),

    /**
     * Reference Price
     */
    REFERENCE_PRICE('R'),

    /**
     * Static Reference Price
     */
    STATIC_REFERENCE_PRICE('S'),

    /**
     * Static Limit Price Down
     */
    STATIC_LIMIT_PRICE_DOWN('d'),

    /**
     * Static Limit Price Up
     */
    STATIC_LIMIT_PRICE_UP('u'),

    /**
     * Settlement Price
     */
    SETTLEMENT_PRICE('L'),

    /**
     * Last Trade Price Only Sent By The Glimpse Recovery Service See Section 7
     */
    LAST_TRADE_PRICE_ONLY_SENT_BY_THE_GLIMPSE_RECOVERY_SERVICE_SEE_SECTION_7('T');

    private static final PriceType[] BY_WIRE = new PriceType[256];

    static {
        for (PriceType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceType(char wire) {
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
    public static PriceType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
