package omi.hkex.hkexderivatives.standardretrans.omd.v2_3.enums;

import java.util.Optional;

/**
 * Instrument Group
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentGroup {

    /**
     * Futures
     */
    FUTURES(4, "Futures"),

    /**
     * Call (American style)
     */
    CALL_AMERICAN_STYLE(6, "Call (American style)"),

    /**
     * Put (American style)
     */
    PUT_AMERICAN_STYLE(7, "Put (American style)"),

    /**
     * Call (European style)
     */
    CALL_EUROPEAN_STYLE(22, "Call (European style)"),

    /**
     * Put (European style)
     */
    PUT_EUROPEAN_STYLE(23, "Put (European style)"),

    /**
     * Options Straddle
     */
    OPTIONS_STRADDLE(170, "Options Straddle"),

    /**
     * Options Strangle
     */
    OPTIONS_STRANGLE(171, "Options Strangle"),

    /**
     * Standard Combination Instrument for Stock Options Market (SOM) – Synthetic Futures
     */
    STANDARD_COMBINATION_INSTRUMENT_FOR_STOCK_OPTIONS_MARKET_SOM_SYNTHETIC_FUTURES(172, "Standard Combination Instrument for Stock Options Market (SOM) \u2013 Synthetic Futures"),

    /**
     * Time Spread (level = 01)
     */
    TIME_SPREAD_LEVEL_01(201, "Time Spread (level = 01)"),

    /**
     * Time Spread (level = 02)
     */
    TIME_SPREAD_LEVEL_02(202, "Time Spread (level = 02)"),

    /**
     * Time Spread (level = 03)
     */
    TIME_SPREAD_LEVEL_03(203, "Time Spread (level = 03)"),

    /**
     * Time Spread (level = 04)
     */
    TIME_SPREAD_LEVEL_04(204, "Time Spread (level = 04)"),

    /**
     * Time Spread (level = 05)
     */
    TIME_SPREAD_LEVEL_05(205, "Time Spread (level = 05)"),

    /**
     * Time Spread (level = 06)
     */
    TIME_SPREAD_LEVEL_06(206, "Time Spread (level = 06)"),

    /**
     * Time Spread (level = 07)
     */
    TIME_SPREAD_LEVEL_07(207, "Time Spread (level = 07)"),

    /**
     * Time Spread (level = 08)
     */
    TIME_SPREAD_LEVEL_08(208, "Time Spread (level = 08)"),

    /**
     * Time Spread (level = 09)
     */
    TIME_SPREAD_LEVEL_09(209, "Time Spread (level = 09)"),

    /**
     * Time Spread (level = 10)
     */
    TIME_SPREAD_LEVEL_10(210, "Time Spread (level = 10)"),

    /**
     * Time Spread (level = 11)
     */
    TIME_SPREAD_LEVEL_11(211, "Time Spread (level = 11)"),

    /**
     * Time Spread (level = 12)
     */
    TIME_SPREAD_LEVEL_12(212, "Time Spread (level = 12)"),

    /**
     * Time Spread (level = 13)
     */
    TIME_SPREAD_LEVEL_13(213, "Time Spread (level = 13)"),

    /**
     * Time Spread (level = 14)
     */
    TIME_SPREAD_LEVEL_14(214, "Time Spread (level = 14)"),

    /**
     * Time Spread (level = 15)
     */
    TIME_SPREAD_LEVEL_15(215, "Time Spread (level = 15)"),

    /**
     * Time Spread (level = 16)
     */
    TIME_SPREAD_LEVEL_16(216, "Time Spread (level = 16)"),

    /**
     * Time Spread (level = 17)
     */
    TIME_SPREAD_LEVEL_17(217, "Time Spread (level = 17)"),

    /**
     * Time Spread (level = 18)
     */
    TIME_SPREAD_LEVEL_18(218, "Time Spread (level = 18)"),

    /**
     * Time Spread (level = 19)
     */
    TIME_SPREAD_LEVEL_19(219, "Time Spread (level = 19)"),

    /**
     * Time Spread (level = 20)
     */
    TIME_SPREAD_LEVEL_20(220, "Time Spread (level = 20)"),

    /**
     * Time Spread (level = 21)
     */
    TIME_SPREAD_LEVEL_21(221, "Time Spread (level = 21)"),

    /**
     * Time Spread (level = 22)
     */
    TIME_SPREAD_LEVEL_22(222, "Time Spread (level = 22)"),

    /**
     * Time Spread (level = 23)
     */
    TIME_SPREAD_LEVEL_23(223, "Time Spread (level = 23)"),

    /**
     * Tailor-made combination
     */
    TAILOR_MADE_COMBINATION(250, "Tailor-made combination"),

    /**
     * Exchange Rate
     */
    EXCHANGE_RATE(254, "Exchange Rate"),

    /**
     * Payment Currency
     */
    PAYMENT_CURRENCY(255, "Payment Currency");

    private final int wire;

    private final String description;

    InstrumentGroup(int wire, String description) {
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
    public static Optional<InstrumentGroup> fromWire(int wire) {
        return switch (wire) {
            case 4 -> Optional.of(FUTURES);
            case 6 -> Optional.of(CALL_AMERICAN_STYLE);
            case 7 -> Optional.of(PUT_AMERICAN_STYLE);
            case 22 -> Optional.of(CALL_EUROPEAN_STYLE);
            case 23 -> Optional.of(PUT_EUROPEAN_STYLE);
            case 170 -> Optional.of(OPTIONS_STRADDLE);
            case 171 -> Optional.of(OPTIONS_STRANGLE);
            case 172 -> Optional.of(STANDARD_COMBINATION_INSTRUMENT_FOR_STOCK_OPTIONS_MARKET_SOM_SYNTHETIC_FUTURES);
            case 201 -> Optional.of(TIME_SPREAD_LEVEL_01);
            case 202 -> Optional.of(TIME_SPREAD_LEVEL_02);
            case 203 -> Optional.of(TIME_SPREAD_LEVEL_03);
            case 204 -> Optional.of(TIME_SPREAD_LEVEL_04);
            case 205 -> Optional.of(TIME_SPREAD_LEVEL_05);
            case 206 -> Optional.of(TIME_SPREAD_LEVEL_06);
            case 207 -> Optional.of(TIME_SPREAD_LEVEL_07);
            case 208 -> Optional.of(TIME_SPREAD_LEVEL_08);
            case 209 -> Optional.of(TIME_SPREAD_LEVEL_09);
            case 210 -> Optional.of(TIME_SPREAD_LEVEL_10);
            case 211 -> Optional.of(TIME_SPREAD_LEVEL_11);
            case 212 -> Optional.of(TIME_SPREAD_LEVEL_12);
            case 213 -> Optional.of(TIME_SPREAD_LEVEL_13);
            case 214 -> Optional.of(TIME_SPREAD_LEVEL_14);
            case 215 -> Optional.of(TIME_SPREAD_LEVEL_15);
            case 216 -> Optional.of(TIME_SPREAD_LEVEL_16);
            case 217 -> Optional.of(TIME_SPREAD_LEVEL_17);
            case 218 -> Optional.of(TIME_SPREAD_LEVEL_18);
            case 219 -> Optional.of(TIME_SPREAD_LEVEL_19);
            case 220 -> Optional.of(TIME_SPREAD_LEVEL_20);
            case 221 -> Optional.of(TIME_SPREAD_LEVEL_21);
            case 222 -> Optional.of(TIME_SPREAD_LEVEL_22);
            case 223 -> Optional.of(TIME_SPREAD_LEVEL_23);
            case 250 -> Optional.of(TAILOR_MADE_COMBINATION);
            case 254 -> Optional.of(EXCHANGE_RATE);
            case 255 -> Optional.of(PAYMENT_CURRENCY);
            default -> Optional.empty();
        };
    }
}
