package omi.flyweights.koscom.mdcsrealtime.securitiesb.exture.v2_021.enums;

/**
 * Ask/Bid Type Code 1: ASK 2: BID 3: BID + ASK
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AskBidTypeCode {

    /**
     * Ask
     */
    ASK('1'),

    /**
     * Bid
     */
    BID('2'),

    /**
     * BID + ASK
     */
    BID_AND_ASK('3'),

    /**
     * N/A
     */
    NOT_APPLICABLE('0');

    private static final AskBidTypeCode[] BY_WIRE = new AskBidTypeCode[256];

    static {
        for (AskBidTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AskBidTypeCode(char wire) {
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
    public static AskBidTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
