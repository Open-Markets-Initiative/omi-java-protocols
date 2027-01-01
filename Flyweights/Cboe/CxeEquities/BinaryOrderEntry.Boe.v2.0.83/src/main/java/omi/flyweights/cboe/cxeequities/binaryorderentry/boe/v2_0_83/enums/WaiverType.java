package omi.flyweights.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums;

/**
 * Defines the WaiverType values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum WaiverType {

    /**
     * No Waiver Type
     */
    NO_WAIVER_TYPE('-'),

    /**
     * Negotiated Trade in Liquid Instrument (NLIQ)
     */
    NEGOTIATED_TRADE_IN_LIQUID_INSTRUMENT('0'),

    /**
     * Negotiated Trade in Illiquid Instrument (OILQ)
     */
    NEGOTIATED_TRADE_IN_ILLIQUID_INSTRUMENT('1'),

    /**
     * Negotiated Trade Subject to Conditions Other Than the Current Market Price (PRIC)
     */
    NEGOTIATED_TRADE_SUBJECT_TO_CONDITIONS_OTHER_THAN_THE_CURRENT_MARKET_PRICE('2'),

    /**
     * Reference Price (Dark Book) (RFPT) (Pre-Trade Trans- parency Waiver)
     */
    REFERENCE_PRICE('3'),

    /**
     * Order Management Facility (Iceberg) (Pre-Trade Trans- parency Waiver)
     */
    ORDER_MANAGEMENT_FACILITY('A'),

    /**
     * Negotiated Trade Subject to a Pre-Trade Transparency Waiver (NETW) (replaces NLIQ, OLIQ, and PRIC for BXE and CXE only)
     */
    NEGOTIATED_TRADE_SUBJECT_TO_A_PRE_TRADE_TRANSPARENCY_WAIVER('8'),

    /**
     * Negotiated Trade that is Large In Scale Subject to a Pre-Trade Transparency Waiver (NTLS) (Implies NETW)
     */
    NEGOTIATED_TRADE_THAT_IS_LARGE_IN_SCALE_SUBJECT_TO_A_PRE_TRADE_TRANSPARENCY_WAIVER('c'),

    /**
     * Large In Scale (Pre-Trade Transparency Waiver) On BXE and CXE, NETW (8) replaces NLIQ, OILQ, PRIC. If the negotiated trade is large in scale, then NTLS (c) applies too.
     */
    LARGE_IN_SCALE('9');

    private static final WaiverType[] BY_WIRE = new WaiverType[256];

    static {
        for (WaiverType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    WaiverType(char wire) {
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
    public static WaiverType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
