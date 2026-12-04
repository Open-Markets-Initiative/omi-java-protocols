package omi.flyweights.athex.athexderivatives.realtime.ids.v5_2.enums;

/**
 * Which of the three prices the message carries
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceFlag {

    /**
     * Projected Auction price
     */
    PROJECTED_AUCTION_PRICE('0'),

    /**
     * Auction Open Price
     */
    AUCTION_OPEN_PRICE('1'),

    /**
     * Projected Close
     */
    PROJECTED_CLOSE('2');

    private static final PriceFlag[] BY_WIRE = new PriceFlag[256];

    static {
        for (PriceFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceFlag(char wire) {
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
    public static PriceFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
