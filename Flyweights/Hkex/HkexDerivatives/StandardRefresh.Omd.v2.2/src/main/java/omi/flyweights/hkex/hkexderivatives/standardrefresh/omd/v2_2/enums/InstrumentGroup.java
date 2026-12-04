package omi.flyweights.hkex.hkexderivatives.standardrefresh.omd.v2_2.enums;

/**
 * Instrument Group
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentGroup {

    /**
     * Futures
     */
    FUTURES(4),

    /**
     * Call (American style)
     */
    CALL_AMERICAN_STYLE(6),

    /**
     * Put (American style)
     */
    PUT_AMERICAN_STYLE(7),

    /**
     * Call (European style)
     */
    CALL_EUROPEAN_STYLE(22),

    /**
     * Put (European style)
     */
    PUT_EUROPEAN_STYLE(23),

    /**
     * Options Straddle
     */
    OPTIONS_STRADDLE(170),

    /**
     * Options Strangle
     */
    OPTIONS_STRANGLE(171),

    /**
     * Standard Combination Instrument for Stock Options Market (SOM) – Synthetic Futures
     */
    STANDARD_COMBINATION_INSTRUMENT_FOR_STOCK_OPTIONS_MARKET_SOM_SYNTHETIC_FUTURES(172),

    /**
     * Time Spread (level = 01)
     */
    TIME_SPREAD_LEVEL_01(201),

    /**
     * Time Spread (level = 02)
     */
    TIME_SPREAD_LEVEL_02(202),

    /**
     * Time Spread (level = 03)
     */
    TIME_SPREAD_LEVEL_03(203),

    /**
     * Time Spread (level = 04)
     */
    TIME_SPREAD_LEVEL_04(204),

    /**
     * Time Spread (level = 05)
     */
    TIME_SPREAD_LEVEL_05(205),

    /**
     * Time Spread (level = 06)
     */
    TIME_SPREAD_LEVEL_06(206),

    /**
     * Time Spread (level = 07)
     */
    TIME_SPREAD_LEVEL_07(207),

    /**
     * Time Spread (level = 08)
     */
    TIME_SPREAD_LEVEL_08(208),

    /**
     * Time Spread (level = 09)
     */
    TIME_SPREAD_LEVEL_09(209),

    /**
     * Time Spread (level = 10)
     */
    TIME_SPREAD_LEVEL_10(210),

    /**
     * Time Spread (level = 11)
     */
    TIME_SPREAD_LEVEL_11(211),

    /**
     * Time Spread (level = 12)
     */
    TIME_SPREAD_LEVEL_12(212),

    /**
     * Time Spread (level = 13)
     */
    TIME_SPREAD_LEVEL_13(213),

    /**
     * Time Spread (level = 14)
     */
    TIME_SPREAD_LEVEL_14(214),

    /**
     * Time Spread (level = 15)
     */
    TIME_SPREAD_LEVEL_15(215),

    /**
     * Time Spread (level = 16)
     */
    TIME_SPREAD_LEVEL_16(216),

    /**
     * Time Spread (level = 17)
     */
    TIME_SPREAD_LEVEL_17(217),

    /**
     * Time Spread (level = 18)
     */
    TIME_SPREAD_LEVEL_18(218),

    /**
     * Time Spread (level = 19)
     */
    TIME_SPREAD_LEVEL_19(219),

    /**
     * Time Spread (level = 20)
     */
    TIME_SPREAD_LEVEL_20(220),

    /**
     * Time Spread (level = 21)
     */
    TIME_SPREAD_LEVEL_21(221),

    /**
     * Time Spread (level = 22)
     */
    TIME_SPREAD_LEVEL_22(222),

    /**
     * Time Spread (level = 23)
     */
    TIME_SPREAD_LEVEL_23(223),

    /**
     * Tailor-made combination
     */
    TAILOR_MADE_COMBINATION(250),

    /**
     * Exchange Rate
     */
    EXCHANGE_RATE(254),

    /**
     * Payment Currency
     */
    PAYMENT_CURRENCY(255);

    private static final InstrumentGroup[] VALUES = values();

    private final int wire;

    InstrumentGroup(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static InstrumentGroup get(int wire) {
        for (InstrumentGroup value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
