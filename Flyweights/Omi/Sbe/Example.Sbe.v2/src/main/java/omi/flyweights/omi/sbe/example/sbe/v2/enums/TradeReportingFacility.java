package omi.flyweights.omi.sbe.example.sbe.v2.enums;

/**
 * tradeReportingFacility
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TradeReportingFacility {

    /**
     * CTS Space — bonds, local issues, or otherwise TRF-not-applicable.
     */
    NOT_APPLICABLE((short) 0),

    /**
     * UTDF Space — trade originated from FINRA Alternative Display Facility (off-exchange).
     */
    FINRA_ADF((short) 1),

    /**
     * CTS 'N' / UTDF 'N'.
     */
    FINRA_NYSE_TRF((short) 2),

    /**
     * CTS 'B' / UTDF 'B'.
     */
    FINRA_NASDAQ_TRF_CHICAGO((short) 3),

    /**
     * CTS 'T' / UTDF 'Q'.
     */
    FINRA_NASDAQ_TRF_CARTERET((short) 4);

    private static final TradeReportingFacility[] BY_WIRE = new TradeReportingFacility[256];

    static {
        for (TradeReportingFacility value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    TradeReportingFacility(short wire) {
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
    public static TradeReportingFacility get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
