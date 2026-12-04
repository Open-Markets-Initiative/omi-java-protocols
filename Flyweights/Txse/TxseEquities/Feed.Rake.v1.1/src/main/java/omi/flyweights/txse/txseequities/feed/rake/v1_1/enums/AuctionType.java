package omi.flyweights.txse.txseequities.feed.rake.v1_1.enums;

/**
 * Enum AuctionType. Type of auction event.
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionType {

    /**
     * Scheduled regular-session cross that establishes the official opening price for a symbol.
     */
    OPENING((byte) 1),

    /**
     * Scheduled end-of-day cross that establishes the official closing price for a symbol.
     */
    CLOSING((byte) 2),

    /**
     * Reopening cross following a trading halt or LULD trading pause.
     */
    HALT((byte) 3),

    /**
     * Cross for a symbol's initial public offering.
     */
    IPO((byte) 4);

    private static final AuctionType[] BY_WIRE = new AuctionType[256];

    static {
        for (AuctionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    AuctionType(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AuctionType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
