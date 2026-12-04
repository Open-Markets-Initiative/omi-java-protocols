package omi.hkex.hkexderivatives.combinedretrans.omd.v2_3.enums;

import java.util.Optional;

/**
 * Numeric identification of the State Type
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum State {

    /**
     * START OF DAY
     */
    SOD(1, "START OF DAY"),

    /**
     * MARKET PAUSE
     */
    INTERVENTION(2, "MARKET PAUSE"),

    /**
     * END OF DAY
     */
    DAYEND(3, "END OF DAY"),

    /**
     * AHT PRE-MARKET ACTIVITIES
     */
    AHT_PRE_MKT_ACT(11, "AHT PRE-MARKET ACTIVITIES"),

    /**
     * PRE-MARKET ACTIVITIES
     */
    PRE_MKT_ACT(12, "PRE-MARKET ACTIVITIES"),

    /**
     * PREOPEN SESSION
     */
    PREOPEN(13, "PREOPEN SESSION"),

    /**
     * PREOPEN ALLOCATION SESSION
     */
    PREOPENALLOC(14, "PREOPEN ALLOCATION SESSION"),

    /**
     * OPEN ALLOCATION SESSION
     */
    OPENALLOC(15, "OPEN ALLOCATION SESSION"),

    /**
     * ORDER MATCHING FOR PRE-MARKET OPENING PERIOD
     */
    UNCROSS(16, "ORDER MATCHING FOR PRE-MARKET OPENING PERIOD"),

    /**
     * BLOCK TRADE ONLY
     */
    BLK_TRADE_ONLY(17, "BLOCK TRADE ONLY"),

    /**
     * MARKET OPEN
     */
    OPEN(18, "MARKET OPEN"),

    /**
     * MARKET OPEN
     */
    OPEN_DPL_VCM_AM(19, "MARKET OPEN"),

    /**
     * MARKET OPEN
     */
    OPEN_DPL_VCM(20, "MARKET OPEN"),

    /**
     * AHT MARKET OPEN
     */
    AHT_OPEN(21, "AHT MARKET OPEN"),

    /**
     * AHT MARKET OPEN
     */
    AHT_OPEN_PL(22, "AHT MARKET OPEN"),

    /**
     * MARKET CLOSED
     */
    CLOSE(23, "MARKET CLOSED"),

    /**
     * MARKET PAUSE
     */
    PAUSE(24, "MARKET PAUSE");

    private final int wire;

    private final String description;

    State(int wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<State> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(SOD);
            case 2 -> Optional.of(INTERVENTION);
            case 3 -> Optional.of(DAYEND);
            case 11 -> Optional.of(AHT_PRE_MKT_ACT);
            case 12 -> Optional.of(PRE_MKT_ACT);
            case 13 -> Optional.of(PREOPEN);
            case 14 -> Optional.of(PREOPENALLOC);
            case 15 -> Optional.of(OPENALLOC);
            case 16 -> Optional.of(UNCROSS);
            case 17 -> Optional.of(BLK_TRADE_ONLY);
            case 18 -> Optional.of(OPEN);
            case 19 -> Optional.of(OPEN_DPL_VCM_AM);
            case 20 -> Optional.of(OPEN_DPL_VCM);
            case 21 -> Optional.of(AHT_OPEN);
            case 22 -> Optional.of(AHT_OPEN_PL);
            case 23 -> Optional.of(CLOSE);
            case 24 -> Optional.of(PAUSE);
            default -> Optional.empty();
        };
    }
}
