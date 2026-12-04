package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_03.enums;

/**
 * auctionSummaryType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AuctionSummaryType {

    /**
     * Opening
     */
    OPENING((byte) 0),

    /**
     * HaltReOpening
     */
    HALT_RE_OPENING((byte) 1);

    private static final AuctionSummaryType[] BY_WIRE = new AuctionSummaryType[256];

    static {
        for (AuctionSummaryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    AuctionSummaryType(byte wire) {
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
    public static AuctionSummaryType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
