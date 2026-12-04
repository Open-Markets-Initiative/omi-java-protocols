package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v1_47.enums;

/**
 * Instrument Group This field
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentGroup {

    /**
     * Futures
     */
    FUTURES((short) 4),

    /**
     * American Style Call
     */
    AMERICAN_STYLE_CALL((short) 6),

    /**
     * American Style Put
     */
    AMERICAN_STYLE_PUT((short) 7),

    /**
     * European Style Call
     */
    EUROPEAN_STYLE_CALL((short) 22),

    /**
     * European Style Put
     */
    EUROPEAN_STYLE_PUT((short) 23),

    /**
     * Options Straddle
     */
    OPTIONS_STRADDLE((short) 170),

    /**
     * Options Strangle
     */
    OPTIONS_STRANGLE((short) 171),

    /**
     * Standard Combo Series for Stock Options Market
     */
    SYNTHETIC_FUTURES((short) 172),

    /**
     * Time Spread Level 1
     */
    TIME_SPREAD_LEVEL_1((short) 201),

    /**
     * Time Spread Level 2
     */
    TIME_SPREAD_LEVEL_2((short) 202),

    /**
     * Time Spread Level 3
     */
    TIME_SPREAD_LEVEL_3((short) 203),

    /**
     * Time Spread Level 4
     */
    TIME_SPREAD_LEVEL_4((short) 204),

    /**
     * Time Spread Level 5
     */
    TIME_SPREAD_LEVEL_5((short) 205),

    /**
     * Time Spread Level 6
     */
    TIME_SPREAD_LEVEL_6((short) 206),

    /**
     * Time Spread Level 7
     */
    TIME_SPREAD_LEVEL_7((short) 207),

    /**
     * Time Spread Level 8
     */
    TIME_SPREAD_LEVEL_8((short) 208),

    /**
     * Time Spread Level 9
     */
    TIME_SPREAD_LEVEL_9((short) 209),

    /**
     * Time Spread Level 10
     */
    TIME_SPREAD_LEVEL_10((short) 210),

    /**
     * Time Spread Level 11
     */
    TIME_SPREAD_LEVEL_11((short) 211),

    /**
     * Time Spread Level 12
     */
    TIME_SPREAD_LEVEL_12((short) 212),

    /**
     * Time Spread Level 13
     */
    TIME_SPREAD_LEVEL_13((short) 213),

    /**
     * Time Spread Level 14
     */
    TIME_SPREAD_LEVEL_14((short) 214),

    /**
     * Time Spread Level 15
     */
    TIME_SPREAD_LEVEL_15((short) 215),

    /**
     * Time Spread Level 16
     */
    TIME_SPREAD_LEVEL_16((short) 216),

    /**
     * Time Spread Level 17
     */
    TIME_SPREAD_LEVEL_17((short) 217),

    /**
     * Time Spread Level 18
     */
    TIME_SPREAD_LEVEL_18((short) 218),

    /**
     * Time Spread Level 19
     */
    TIME_SPREAD_LEVEL_19((short) 219),

    /**
     * Time Spread Level 20
     */
    TIME_SPREAD_LEVEL_20((short) 220),

    /**
     * Time Spread Level 21
     */
    TIME_SPREAD_LEVEL_21((short) 221),

    /**
     * Time Spread Level 22
     */
    TIME_SPREAD_LEVEL_22((short) 222),

    /**
     * Time Spread Level 23
     */
    TIME_SPREAD_LEVEL_23((short) 223),

    /**
     * Tailor Made Combination
     */
    TAILOR_MADE_COMBINATION((short) 250),

    /**
     * Exchange Rate
     */
    EXCHANGE_RATE((short) 254),

    /**
     * Payment Currency
     */
    PAYMENT_CURRENCY((short) 255);

    private static final InstrumentGroup[] BY_WIRE = new InstrumentGroup[256];

    static {
        for (InstrumentGroup value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    InstrumentGroup(short wire) {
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
    public static InstrumentGroup get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
