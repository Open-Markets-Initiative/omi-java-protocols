package omi.flyweights.koscom.mdcsrealtime.nightderivatives.exture.v2_018.enums;

/**
 * Ask/Bid Type Code space: order filled with single price 0: N/A 1: ASK 2: BID.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum FinalAskBidTypeCode {

    /**
     * Order filled with single price.
     */
    SINGLE_PRICE(' '),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('0'),

    /**
     * Ask
     */
    ASK('1'),

    /**
     * Bid
     */
    BID('2');

    private static final FinalAskBidTypeCode[] BY_WIRE = new FinalAskBidTypeCode[256];

    static {
        for (FinalAskBidTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    FinalAskBidTypeCode(char wire) {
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
    public static FinalAskBidTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
