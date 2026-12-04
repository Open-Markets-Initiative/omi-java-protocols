package omi.hkex.hkexderivatives.standardrefresh.omd.v1_49.enums;

import java.util.Optional;

/**
 * Instrument Group
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Instrument {

    /**
     * If Not Available
     */
    IF_NOT_AVAILABLE((short) 0, "If Not Available"),

    /**
     * Futures
     */
    FUTURES((short) 4, "Futures"),

    /**
     * Call (American style)
     */
    CALL_AMERICAN_STYLE((short) 6, "Call (American style)"),

    /**
     * Put (American style)
     */
    PUT_AMERICAN_STYLE((short) 7, "Put (American style)"),

    /**
     * Call (European style)
     */
    CALL_EUROPEAN_STYLE((short) 22, "Call (European style)"),

    /**
     * Put (European style)
     */
    PUT_EUROPEAN_STYLE((short) 23, "Put (European style)"),

    /**
     * Options Straddle
     */
    OPTIONS_STRADDLE((short) 170, "Options Straddle"),

    /**
     * Options Strangle
     */
    OPTIONS_STRANGLE((short) 171, "Options Strangle"),

    /**
     * Standard Combo Series for Stock Options Market (SOM) – Synthetic Futures
     */
    STANDARD_COMBO_SERIES_FOR_STOCK_OPTIONS_MARKET_SOM_SYNTHETIC_FUTURES((short) 172, "Standard Combo Series for Stock Options Market (SOM) \u2013 Synthetic Futures"),

    /**
     * Time Spread (level = 01)
     */
    TIME_SPREAD_LEVEL_01((short) 201, "Time Spread (level = 01)"),

    /**
     * Time Spread (level = 02)
     */
    TIME_SPREAD_LEVEL_02((short) 202, "Time Spread (level = 02)"),

    /**
     * Time Spread (level = 03)
     */
    TIME_SPREAD_LEVEL_03((short) 203, "Time Spread (level = 03)"),

    /**
     * Time Spread (level = 04)
     */
    TIME_SPREAD_LEVEL_04((short) 204, "Time Spread (level = 04)"),

    /**
     * Time Spread (level = 05)
     */
    TIME_SPREAD_LEVEL_05((short) 205, "Time Spread (level = 05)"),

    /**
     * Time Spread (level = 06)
     */
    TIME_SPREAD_LEVEL_06((short) 206, "Time Spread (level = 06)"),

    /**
     * Time Spread (level = 07)
     */
    TIME_SPREAD_LEVEL_07((short) 207, "Time Spread (level = 07)"),

    /**
     * Time Spread (level = 08)
     */
    TIME_SPREAD_LEVEL_08((short) 208, "Time Spread (level = 08)"),

    /**
     * Time Spread (level = 09)
     */
    TIME_SPREAD_LEVEL_09((short) 209, "Time Spread (level = 09)"),

    /**
     * Time Spread (level = 10)
     */
    TIME_SPREAD_LEVEL_10((short) 210, "Time Spread (level = 10)"),

    /**
     * Time Spread (level = 11)
     */
    TIME_SPREAD_LEVEL_11((short) 211, "Time Spread (level = 11)"),

    /**
     * Time Spread (level = 12)
     */
    TIME_SPREAD_LEVEL_12((short) 212, "Time Spread (level = 12)"),

    /**
     * Time Spread (level = 13)
     */
    TIME_SPREAD_LEVEL_13((short) 213, "Time Spread (level = 13)"),

    /**
     * Time Spread (level = 14)
     */
    TIME_SPREAD_LEVEL_14((short) 214, "Time Spread (level = 14)"),

    /**
     * Time Spread (level = 15)
     */
    TIME_SPREAD_LEVEL_15((short) 215, "Time Spread (level = 15)"),

    /**
     * Time Spread (level = 16)
     */
    TIME_SPREAD_LEVEL_16((short) 216, "Time Spread (level = 16)"),

    /**
     * Time Spread (level = 17)
     */
    TIME_SPREAD_LEVEL_17((short) 217, "Time Spread (level = 17)"),

    /**
     * Time Spread (level = 18)
     */
    TIME_SPREAD_LEVEL_18((short) 218, "Time Spread (level = 18)"),

    /**
     * Time Spread (level = 19)
     */
    TIME_SPREAD_LEVEL_19((short) 219, "Time Spread (level = 19)"),

    /**
     * Time Spread (level = 20)
     */
    TIME_SPREAD_LEVEL_20((short) 220, "Time Spread (level = 20)"),

    /**
     * Time Spread (level = 21)
     */
    TIME_SPREAD_LEVEL_21((short) 221, "Time Spread (level = 21)"),

    /**
     * Time Spread (level = 22)
     */
    TIME_SPREAD_LEVEL_22((short) 222, "Time Spread (level = 22)"),

    /**
     * Time Spread (level = 23)
     */
    TIME_SPREAD_LEVEL_23((short) 223, "Time Spread (level = 23)"),

    /**
     * Tailor-made combination
     */
    TAILOR_MADE_COMBINATION((short) 250, "Tailor-made combination"),

    /**
     * Exchange Rate
     */
    EXCHANGE_RATE((short) 254, "Exchange Rate"),

    /**
     * Payment Currency
     */
    PAYMENT_CURRENCY((short) 255, "Payment Currency");

    private final short wire;

    private final String description;

    Instrument(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<Instrument> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(IF_NOT_AVAILABLE);
            case 4 -> Optional.of(FUTURES);
            case 6 -> Optional.of(CALL_AMERICAN_STYLE);
            case 7 -> Optional.of(PUT_AMERICAN_STYLE);
            case 22 -> Optional.of(CALL_EUROPEAN_STYLE);
            case 23 -> Optional.of(PUT_EUROPEAN_STYLE);
            case 170 -> Optional.of(OPTIONS_STRADDLE);
            case 171 -> Optional.of(OPTIONS_STRANGLE);
            case 172 -> Optional.of(STANDARD_COMBO_SERIES_FOR_STOCK_OPTIONS_MARKET_SOM_SYNTHETIC_FUTURES);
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
