package omi.flyweights.bse.bseindia.eti.fbe.v1_6_14.enums;

/**
 * Defines the SegmentIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SegmentIndicator {

    /**
     * CASH
     */
    CASH((short) 1),

    /**
     * Equity
     */
    EQUITY((short) 2),

    /**
     * REPO
     */
    REPO((short) 3),

    /**
     * SLB
     */
    SLB((short) 4),

    /**
     * SAUC
     */
    SAUC((short) 5),

    /**
     * DEBT
     */
    DEBT((short) 6),

    /**
     * Currency Derivatives (Full Segment)
     */
    CURRENCY_DERIVATIVES((short) 7),

    /**
     * Currency Asset Class(CDX)
     */
    CURRENCY_ASSET_CLASS((short) 8),

    /**
     * Interest Rate Asset Class(IRD)
     */
    INTEREST_RATE_ASSET_CLASS((short) 9),

    /**
     * INX
     */
    INX((short) 10),

    /**
     * Equity Derivatives
     */
    EQUITY_DERIVATIVES((short) 11),

    /**
     * Derivatives
     */
    DERIVATIVES((short) 12),

    /**
     * EUREX
     */
    EUREX((short) 13),

    /**
     * EEX
     */
    EEX((short) 14),

    /**
     * Commodity Derivatives
     */
    COMMODITY_DERIVATIVES((short) 15),

    /**
     * Electronic Gold Receipts (EGR)
     */
    ELECTRONIC_GOLD_RECEIPTS((short) 16),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final SegmentIndicator[] BY_WIRE = new SegmentIndicator[256];

    static {
        for (SegmentIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    SegmentIndicator(short wire) {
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
    public static SegmentIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
