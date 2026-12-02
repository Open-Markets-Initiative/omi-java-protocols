package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * quoteRejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteRejectReason {

    /**
     * Accepted
     */
    ACCEPTED((short) 0),

    /**
     * Other
     */
    OTHER((short) 99),

    /**
     * ValidationFailure
     */
    VALIDATION_FAILURE((short) 100),

    /**
     * InvalidUserID
     */
    INVALID_USER_ID((short) 101),

    /**
     * RiskProtectionActive
     */
    RISK_PROTECTION_ACTIVE((short) 102),

    /**
     * NoClearingAccountForTrader
     */
    NO_CLEARING_ACCOUNT_FOR_TRADER((short) 104),

    /**
     * NoMassQuoteSets
     */
    NO_MASS_QUOTE_SETS((short) 105),

    /**
     * FirstSetMassQuoteIsEmpty
     */
    FIRST_SET_MASS_QUOTE_IS_EMPTY((short) 106),

    /**
     * InvalidClearingAccountStatus
     */
    INVALID_CLEARING_ACCOUNT_STATUS((short) 107),

    /**
     * InvalidClearingLimits
     */
    INVALID_CLEARING_LIMITS((short) 108),

    /**
     * InvalidMarketID
     */
    INVALID_MARKET_ID((short) 109),

    /**
     * ExceedsAllowedMassQuoteSets
     */
    EXCEEDS_ALLOWED_MASS_QUOTE_SETS((short) 110),

    /**
     * ExceedsAllowedMassQuotes
     */
    EXCEEDS_ALLOWED_MASS_QUOTES((short) 111),

    /**
     * InvalidMassQuoteID
     */
    INVALID_MASS_QUOTE_ID((short) 112),

    /**
     * quoteRejectReason
     */
    NO_VALUE((short) 255);

    private static final QuoteRejectReason[] BY_WIRE = new QuoteRejectReason[256];

    static {
        for (QuoteRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteRejectReason(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
