package omi.flyweights.hkex.hkexderivatives.fulltickrefresh.omd.v1_47.enums;

/**
 * Instrument Group
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Instrument {

    /**
     * If Not Available
     */
    IF_NOT_AVAILABLE((short) 0),

    /**
     * Futures
     */
    FUTURES((short) 4),

    /**
     * Call (American style)
     */
    CALL_AMERICAN_STYLE((short) 6),

    /**
     * Put (American style)
     */
    PUT_AMERICAN_STYLE((short) 7),

    /**
     * Call (European style)
     */
    CALL_EUROPEAN_STYLE((short) 22),

    /**
     * Put (European style)
     */
    PUT_EUROPEAN_STYLE((short) 23),

    /**
     * Options Straddle
     */
    OPTIONS_STRADDLE((short) 170),

    /**
     * Options Strangle
     */
    OPTIONS_STRANGLE((short) 171),

    /**
     * Standard Combo Series for Stock Options Market (SOM) – Synthetic Futures
     */
    STANDARD_COMBO_SERIES_FOR_STOCK_OPTIONS_MARKET_SOM_SYNTHETIC_FUTURES((short) 172),

    /**
     * Time Spread (level = 01)
     */
    TIME_SPREAD_LEVEL_01((short) 201),

    /**
     * Time Spread (level = 02)
     */
    TIME_SPREAD_LEVEL_02((short) 202),

    /**
     * Time Spread (level = 03)
     */
    TIME_SPREAD_LEVEL_03((short) 203),

    /**
     * Time Spread (level = 04)
     */
    TIME_SPREAD_LEVEL_04((short) 204),

    /**
     * Time Spread (level = 05)
     */
    TIME_SPREAD_LEVEL_05((short) 205),

    /**
     * Time Spread (level = 06)
     */
    TIME_SPREAD_LEVEL_06((short) 206),

    /**
     * Time Spread (level = 07)
     */
    TIME_SPREAD_LEVEL_07((short) 207),

    /**
     * Time Spread (level = 08)
     */
    TIME_SPREAD_LEVEL_08((short) 208),

    /**
     * Time Spread (level = 09)
     */
    TIME_SPREAD_LEVEL_09((short) 209),

    /**
     * Time Spread (level = 10)
     */
    TIME_SPREAD_LEVEL_10((short) 210),

    /**
     * Time Spread (level = 11)
     */
    TIME_SPREAD_LEVEL_11((short) 211),

    /**
     * Time Spread (level = 12)
     */
    TIME_SPREAD_LEVEL_12((short) 212),

    /**
     * Time Spread (level = 13)
     */
    TIME_SPREAD_LEVEL_13((short) 213),

    /**
     * Time Spread (level = 14)
     */
    TIME_SPREAD_LEVEL_14((short) 214),

    /**
     * Time Spread (level = 15)
     */
    TIME_SPREAD_LEVEL_15((short) 215),

    /**
     * Time Spread (level = 16)
     */
    TIME_SPREAD_LEVEL_16((short) 216),

    /**
     * Time Spread (level = 17)
     */
    TIME_SPREAD_LEVEL_17((short) 217),

    /**
     * Time Spread (level = 18)
     */
    TIME_SPREAD_LEVEL_18((short) 218),

    /**
     * Time Spread (level = 19)
     */
    TIME_SPREAD_LEVEL_19((short) 219),

    /**
     * Time Spread (level = 20)
     */
    TIME_SPREAD_LEVEL_20((short) 220),

    /**
     * Time Spread (level = 21)
     */
    TIME_SPREAD_LEVEL_21((short) 221),

    /**
     * Time Spread (level = 22)
     */
    TIME_SPREAD_LEVEL_22((short) 222),

    /**
     * Time Spread (level = 23)
     */
    TIME_SPREAD_LEVEL_23((short) 223),

    /**
     * Tailor-made combination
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

    private static final Instrument[] BY_WIRE = new Instrument[256];

    static {
        for (Instrument value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Instrument(short wire) {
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
    public static Instrument get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
