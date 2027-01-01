package omi.flyweights.koscom.mdcsrealtime.koscom.exture.v1_20.enums;

/**
 * 1: ask, 2:bid.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum BidaskType {

    /**
     * Ask
     */
    ASK('1'),

    /**
     * Bid
     */
    BID('2');

    private static final BidaskType[] BY_WIRE = new BidaskType[256];

    static {
        for (BidaskType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    BidaskType(char wire) {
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
    public static BidaskType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
