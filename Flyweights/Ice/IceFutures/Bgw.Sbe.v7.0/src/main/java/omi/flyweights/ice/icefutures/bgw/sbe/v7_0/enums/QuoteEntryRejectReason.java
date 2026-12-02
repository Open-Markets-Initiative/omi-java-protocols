package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums;

/**
 * quoteEntryRejectReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteEntryRejectReason {

    /**
     * Other
     */
    OTHER((short) 99),

    /**
     * RiskProtectionActive
     */
    RISK_PROTECTION_ACTIVE((short) 102),

    /**
     * RiskProtectionActiveForSellSide
     */
    RISK_PROTECTION_ACTIVE_FOR_SELL_SIDE((short) 113),

    /**
     * quoteEntryRejectReason
     */
    NO_VALUE((short) 255);

    private static final QuoteEntryRejectReason[] BY_WIRE = new QuoteEntryRejectReason[256];

    static {
        for (QuoteEntryRejectReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteEntryRejectReason(short wire) {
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
    public static QuoteEntryRejectReason get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
