package omi.hkex.hkexderivatives.combinedrefresh.omd.v1_49.enums;

import java.util.Optional;

/**
 * Instrument Group This field
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentGroup {

    /**
     * Futures
     */
    FUTURES((short) 4, "Futures"),

    /**
     * American Style Call
     */
    AMERICAN_STYLE_CALL((short) 6, "American Style Call"),

    /**
     * American Style Put
     */
    AMERICAN_STYLE_PUT((short) 7, "American Style Put"),

    /**
     * European Style Call
     */
    EUROPEAN_STYLE_CALL((short) 22, "European Style Call"),

    /**
     * European Style Put
     */
    EUROPEAN_STYLE_PUT((short) 23, "European Style Put"),

    /**
     * Options Straddle
     */
    OPTIONS_STRADDLE((short) 170, "Options Straddle"),

    /**
     * Options Strangle
     */
    OPTIONS_STRANGLE((short) 171, "Options Strangle"),

    /**
     * Standard Combo Series for Stock Options Market
     */
    SYNTHETIC_FUTURES((short) 172, "Standard Combo Series for Stock Options Market"),

    /**
     * Time Spread Level 1
     */
    TIME_SPREAD_LEVEL_1((short) 201, "Time Spread Level 1"),

    /**
     * Time Spread Level 2
     */
    TIME_SPREAD_LEVEL_2((short) 202, "Time Spread Level 2"),

    /**
     * Time Spread Level 3
     */
    TIME_SPREAD_LEVEL_3((short) 203, "Time Spread Level 3"),

    /**
     * Time Spread Level 4
     */
    TIME_SPREAD_LEVEL_4((short) 204, "Time Spread Level 4"),

    /**
     * Time Spread Level 5
     */
    TIME_SPREAD_LEVEL_5((short) 205, "Time Spread Level 5"),

    /**
     * Time Spread Level 6
     */
    TIME_SPREAD_LEVEL_6((short) 206, "Time Spread Level 6"),

    /**
     * Time Spread Level 7
     */
    TIME_SPREAD_LEVEL_7((short) 207, "Time Spread Level 7"),

    /**
     * Time Spread Level 8
     */
    TIME_SPREAD_LEVEL_8((short) 208, "Time Spread Level 8"),

    /**
     * Time Spread Level 9
     */
    TIME_SPREAD_LEVEL_9((short) 209, "Time Spread Level 9"),

    /**
     * Time Spread Level 10
     */
    TIME_SPREAD_LEVEL_10((short) 210, "Time Spread Level 10"),

    /**
     * Time Spread Level 11
     */
    TIME_SPREAD_LEVEL_11((short) 211, "Time Spread Level 11"),

    /**
     * Time Spread Level 12
     */
    TIME_SPREAD_LEVEL_12((short) 212, "Time Spread Level 12"),

    /**
     * Time Spread Level 13
     */
    TIME_SPREAD_LEVEL_13((short) 213, "Time Spread Level 13"),

    /**
     * Time Spread Level 14
     */
    TIME_SPREAD_LEVEL_14((short) 214, "Time Spread Level 14"),

    /**
     * Time Spread Level 15
     */
    TIME_SPREAD_LEVEL_15((short) 215, "Time Spread Level 15"),

    /**
     * Time Spread Level 16
     */
    TIME_SPREAD_LEVEL_16((short) 216, "Time Spread Level 16"),

    /**
     * Time Spread Level 17
     */
    TIME_SPREAD_LEVEL_17((short) 217, "Time Spread Level 17"),

    /**
     * Time Spread Level 18
     */
    TIME_SPREAD_LEVEL_18((short) 218, "Time Spread Level 18"),

    /**
     * Time Spread Level 19
     */
    TIME_SPREAD_LEVEL_19((short) 219, "Time Spread Level 19"),

    /**
     * Time Spread Level 20
     */
    TIME_SPREAD_LEVEL_20((short) 220, "Time Spread Level 20"),

    /**
     * Time Spread Level 21
     */
    TIME_SPREAD_LEVEL_21((short) 221, "Time Spread Level 21"),

    /**
     * Time Spread Level 22
     */
    TIME_SPREAD_LEVEL_22((short) 222, "Time Spread Level 22"),

    /**
     * Time Spread Level 23
     */
    TIME_SPREAD_LEVEL_23((short) 223, "Time Spread Level 23"),

    /**
     * Tailor Made Combination
     */
    TAILOR_MADE_COMBINATION((short) 250, "Tailor Made Combination"),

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

    InstrumentGroup(short wire, String description) {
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
    public static Optional<InstrumentGroup> fromWire(short wire) {
        return switch (wire) {
            case 4 -> Optional.of(FUTURES);
            case 6 -> Optional.of(AMERICAN_STYLE_CALL);
            case 7 -> Optional.of(AMERICAN_STYLE_PUT);
            case 22 -> Optional.of(EUROPEAN_STYLE_CALL);
            case 23 -> Optional.of(EUROPEAN_STYLE_PUT);
            case 170 -> Optional.of(OPTIONS_STRADDLE);
            case 171 -> Optional.of(OPTIONS_STRANGLE);
            case 172 -> Optional.of(SYNTHETIC_FUTURES);
            case 201 -> Optional.of(TIME_SPREAD_LEVEL_1);
            case 202 -> Optional.of(TIME_SPREAD_LEVEL_2);
            case 203 -> Optional.of(TIME_SPREAD_LEVEL_3);
            case 204 -> Optional.of(TIME_SPREAD_LEVEL_4);
            case 205 -> Optional.of(TIME_SPREAD_LEVEL_5);
            case 206 -> Optional.of(TIME_SPREAD_LEVEL_6);
            case 207 -> Optional.of(TIME_SPREAD_LEVEL_7);
            case 208 -> Optional.of(TIME_SPREAD_LEVEL_8);
            case 209 -> Optional.of(TIME_SPREAD_LEVEL_9);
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
