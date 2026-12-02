package omi.flyweights.cboe.c1options.complex.pitch.v2_1_37.enums;

/**
 * Auction Opening Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AuctionOpeningType {

    /**
     * GTH
     */
    GTH('G'),

    /**
     * RTH
     */
    RTH('O'),

    /**
     * Halt Reopening
     */
    HALT_REOPENING('H');

    private static final AuctionOpeningType[] BY_WIRE = new AuctionOpeningType[256];

    static {
        for (AuctionOpeningType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AuctionOpeningType(char wire) {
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
    public static AuctionOpeningType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
