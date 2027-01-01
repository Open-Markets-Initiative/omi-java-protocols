package omi.flyweights.koscom.mdcsrealtime.equityderivatives.exture.v2_021.enums;

/**
 * Ask/Bid_Type Code 1. Ask 2. Bid 3. Ask + Bid.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TreasuryStockAskBidTypeCode {

    /**
     * Ask
     */
    ASK('1'),

    /**
     * Bid
     */
    BID('2'),

    /**
     * Ask + Bid
     */
    ASK_AND_BID('3'),

    /**
     * Trust
     */
    TRUST('0');

    private static final TreasuryStockAskBidTypeCode[] BY_WIRE = new TreasuryStockAskBidTypeCode[256];

    static {
        for (TreasuryStockAskBidTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TreasuryStockAskBidTypeCode(char wire) {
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
    public static TreasuryStockAskBidTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
