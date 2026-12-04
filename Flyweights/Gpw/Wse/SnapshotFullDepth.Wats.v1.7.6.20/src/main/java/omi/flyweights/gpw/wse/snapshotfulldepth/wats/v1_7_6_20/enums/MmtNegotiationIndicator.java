package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

/**
 * MMT Negotiation Indicator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MmtNegotiationIndicator {

    /**
     * N = Negotiated Trade
     */
    NEGOTIATED_TRADE((short) 1),

    /**
     * 1 = Negotiated Trade in Liquid Financial Instruments
     */
    NEGOTIATED_TRADE_LIQUID_FINANCIAL_INSTRUMENTS((short) 2),

    /**
     * 2 = Negotiated Trade in Illiquid Financial Instruments
     */
    NEGOTIATED_TRADE_ILLIQUID_FINANCIAL_INSTRUMENTS((short) 3),

    /**
     * 3 = Negotiated Trade subject to conditions other than the current market price
     */
    NEGOTIATED_TRADE_OTHER((short) 4),

    /**
     * - = No Negotiated Trade
     */
    NO_NEGOTIATED_TRADE((short) 5),

    /**
     * 4 = Pre-Trade Transparency Waiver for Illiquid Instrument on an SI (for RTS 1 only)
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_ILLIQUID_INSTRUMENT((short) 6),

    /**
     * 5 = Pre-Trade Transparency Waiver for above Standard Market Size on an SI (for RTS 1 only)
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_STANDARD_MARKET_SIZE((short) 7),

    /**
     * 6 = Pre-Trade Transparency Waivers of ILQD and SIZE (for RTS 1 only)
     */
    PRE_TRADE_TRANSPARENCY_WAIVERS_ILQD_AND_SIZE((short) 8);

    private static final MmtNegotiationIndicator[] BY_WIRE = new MmtNegotiationIndicator[256];

    static {
        for (MmtNegotiationIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MmtNegotiationIndicator(short wire) {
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
    public static MmtNegotiationIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
