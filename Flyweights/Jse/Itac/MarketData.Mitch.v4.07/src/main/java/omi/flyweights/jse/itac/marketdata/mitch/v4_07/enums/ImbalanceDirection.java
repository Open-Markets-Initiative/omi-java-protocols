package omi.flyweights.jse.itac.marketdata.mitch.v4_07.enums;

/**
 * Direction of the imbalance, or that there are insufficient orders for the auction.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ImbalanceDirection {

    /**
     * Insufficient Orders For Auction
     */
    INSUFFICIENT_ORDERS_FOR_AUCTION('O');

    private static final ImbalanceDirection[] BY_WIRE = new ImbalanceDirection[256];

    static {
        for (ImbalanceDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ImbalanceDirection(char wire) {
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
    public static ImbalanceDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
