package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * ackType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum AckType {

    /**
     * NewInterest
     */
    NEW_INTEREST((byte) 1),

    /**
     * PendingCancel
     */
    PENDING_CANCEL((byte) 2),

    /**
     * Canceled
     */
    CANCELED((byte) 3),

    /**
     * PendingReplace
     */
    PENDING_REPLACE((byte) 4),

    /**
     * Replaced
     */
    REPLACED((byte) 5),

    /**
     * IndividualMarketMakerQuoteReject
     */
    INDIVIDUAL_MARKET_MAKER_QUOTE_REJECT((byte) 6),

    /**
     * UnsolicitedRepricePriceAdjust
     */
    UNSOLICITED_REPRICE_PRICE_ADJUST((byte) 7),

    /**
     * UnsolicitedRepriceOrp
     */
    UNSOLICITED_REPRICE_ORP((byte) 8),

    /**
     * UnsolicitedCancelOrp
     */
    UNSOLICITED_CANCEL_ORP((byte) 9),

    /**
     * MarketMakerQuoteNotModified
     */
    MARKET_MAKER_QUOTE_NOT_MODIFIED((byte) 10);

    private static final AckType[] BY_WIRE = new AckType[256];

    static {
        for (AckType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    AckType(byte wire) {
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
    public static AckType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
