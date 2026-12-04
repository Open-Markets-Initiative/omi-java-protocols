package omi.euronext.optiq.orderentrygateway.sbe.v5_56.enums;

import java.util.Optional;

/**
 * strategyCode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyCodeOptional {

    /**
     * Jelly_Roll
     */
    JELLY_ROLL('A', "Jelly_Roll"),

    /**
     * Butterfly
     */
    BUTTERFLY('B', "Butterfly"),

    /**
     * Call_or_Put_Cabinet
     */
    CALLOR_PUT_CABINET('C', "Call_or_Put_Cabinet"),

    /**
     * Spread
     */
    SPREAD('D', "Spread"),

    /**
     * Calendar_Spread
     */
    CALENDAR_SPREAD('E', "Calendar_Spread"),

    /**
     * Diagonal_Calendar_Spread
     */
    DIAGONAL_CALENDAR_SPREAD('F', "Diagonal_Calendar_Spread"),

    /**
     * Guts
     */
    GUTS('G', "Guts"),

    /**
     * Two_by_One_Ratio_Spread
     */
    TWOBY_ONE_RATIO_SPREAD('H', "Two_by_One_Ratio_Spread"),

    /**
     * Iron_Butterfly
     */
    IRON_BUTTERFLY('I', "Iron_Butterfly"),

    /**
     * Combo
     */
    COMBO('J', "Combo"),

    /**
     * Strangle
     */
    STRANGLE('K', "Strangle"),

    /**
     * Ladder
     */
    LADDER('L', "Ladder"),

    /**
     * Strip
     */
    STRIP('M', "Strip"),

    /**
     * Straddle_Calendar_Spread
     */
    STRADDLE_CALENDAR_SPREAD('N', "Straddle_Calendar_Spread"),

    /**
     * Pack
     */
    PACK('O', "Pack"),

    /**
     * Diagonal_Straddle_Calendar_Spread
     */
    DIAGONAL_STRADDLE_CALENDAR_SPREAD('P', "Diagonal_Straddle_Calendar_Spread"),

    /**
     * Simple_Inter_Commodity_Spread
     */
    SIMPLE_INTER_COMMODITY_SPREAD('Q', "Simple_Inter_Commodity_Spread"),

    /**
     * Conversion_Reversal
     */
    CONVERSION_REVERSAL('R', "Conversion_Reversal"),

    /**
     * Straddle
     */
    STRADDLE('S', "Straddle"),

    /**
     * Volatility_Trade
     */
    VOLATILITY_TRADE('V', "Volatility_Trade"),

    /**
     * Condor
     */
    CONDOR('W', "Condor"),

    /**
     * Box
     */
    BOX('X', "Box"),

    /**
     * Bundle
     */
    BUNDLE('Y', "Bundle"),

    /**
     * Reduced_Tick_Spread
     */
    REDUCED_TICK_SPREAD('Z', "Reduced_Tick_Spread"),

    /**
     * Ladder_versus_Underlying
     */
    LADDERVERSUS_UNDERLYING('a', "Ladder_versus_Underlying"),

    /**
     * Butterfly_versus_Underlying
     */
    BUTTERFLYVERSUS_UNDERLYING('b', "Butterfly_versus_Underlying"),

    /**
     * Call_Spread_versus_Put_versus_Underlying
     */
    CALL_SPREADVERSUS_PUTVERSUS_UNDERLYING('c', "Call_Spread_versus_Put_versus_Underlying"),

    /**
     * Call_or_Put_Spread_versus_Underlying
     */
    CALLOR_PUT_SPREADVERSUS_UNDERLYING('d', "Call_or_Put_Spread_versus_Underlying"),

    /**
     * Call_or_Put_Calendar_Spread_versus_Underlying
     */
    CALLOR_PUT_CALENDAR_SPREADVERSUS_UNDERLYING('e', "Call_or_Put_Calendar_Spread_versus_Underlying"),

    /**
     * CallPut_Diagonal_Calendar_Spread_versus_Underlying
     */
    CALL_PUT_DIAGONAL_CALENDAR_SPREADVERSUS_UNDERLYING('f', "CallPut_Diagonal_Calendar_Spread_versus_Underlying"),

    /**
     * Guts_versus_Underlying
     */
    GUTSVERSUS_UNDERLYING('g', "Guts_versus_Underlying"),

    /**
     * Two_by_One_Call_or_Put_Ratio_Spread_versus_Underlying
     */
    TWOBY_ONE_CALLOR_PUT_RATIO_SPREADVERSUS_UNDERLYING('h', "Two_by_One_Call_or_Put_Ratio_Spread_versus_Underlying"),

    /**
     * Iron_Butterfly_versus_Underlying
     */
    IRON_BUTTERFLYVERSUS_UNDERLYING('i', "Iron_Butterfly_versus_Underlying"),

    /**
     * Combo_versus_Underlying
     */
    COMBOVERSUS_UNDERLYING('j', "Combo_versus_Underlying"),

    /**
     * Strangle_versus_Underlying
     */
    STRANGLEVERSUS_UNDERLYING('k', "Strangle_versus_Underlying"),

    /**
     * Exchange_for_Physical
     */
    EXCHANGEFOR_PHYSICAL('m', "Exchange_for_Physical"),

    /**
     * Straddle_Calendar_Spread_versus_Underlying
     */
    STRADDLE_CALENDAR_SPREADVERSUS_UNDERLYING('n', "Straddle_Calendar_Spread_versus_Underlying"),

    /**
     * Put_Spread_versus_Call_versus_Underlying
     */
    PUT_SPREADVERSUS_CALLVERSUS_UNDERLYING('p', "Put_Spread_versus_Call_versus_Underlying"),

    /**
     * Diagonal_Straddle_Calendar_Spread_versus_Underlying
     */
    DIAGONAL_STRADDLE_CALENDAR_SPREADVERSUS_UNDERLYING('q', "Diagonal_Straddle_Calendar_Spread_versus_Underlying"),

    /**
     * Synthetic
     */
    SYNTHETIC('r', "Synthetic"),

    /**
     * Straddle_versus_Underlying
     */
    STRADDLEVERSUS_UNDERLYING('s', "Straddle_versus_Underlying"),

    /**
     * Condor_versus_Underlying
     */
    CONDORVERSUS_UNDERLYING('t', "Condor_versus_Underlying"),

    /**
     * Buy_Write
     */
    BUY_WRITE('u', "Buy_Write"),

    /**
     * Iron_Condor_versus_Underlying
     */
    IRON_CONDORVERSUS_UNDERLYING('v', "Iron_Condor_versus_Underlying"),

    /**
     * Iron_Condor
     */
    IRON_CONDOR('w', "Iron_Condor"),

    /**
     * Call_Spread_versus_Sell_a_Put
     */
    CALL_SPREADVERSUS_SELLA_PUT('x', "Call_Spread_versus_Sell_a_Put"),

    /**
     * Put_Spread_versus_Sell_a_Call
     */
    PUT_SPREADVERSUS_SELLA_CALL('y', "Put_Spread_versus_Sell_a_Call"),

    /**
     * Put_Straddle_versus_Sell_a_Call_or_a_Put
     */
    PUT_STRADDLEVERSUS_SELLA_CALLORA_PUT('z', "Put_Straddle_versus_Sell_a_Call_or_a_Put"),

    /**
     * ICS_one_sided_combination_same_expiry
     */
    IC_SONESIDEDCOMBINATIONSAMEEXPIRY('T', "ICS_one_sided_combination_same_expiry"),

    /**
     * ICS_two_sided_combination_same_expiry
     */
    IC_STWOSIDEDCOMBINATIONSAMEEXPIRY('U', "ICS_two_sided_combination_same_expiry"),

    /**
     * Ratio_Inter_Contract_Spread
     */
    RATIO_INTER_CONTRACT_SPREAD('l', "Ratio_Inter_Contract_Spread"),

    /**
     * Call_Spread_versus_Put_Or_Put_Spread_versus_Call
     */
    CALL_SPREADVERSUS_PUT_OR_PUT_SPREADVERSUS_CALL('1', "Call_Spread_versus_Put_Or_Put_Spread_versus_Call"),

    /**
     * Ratio_Spread_Option
     */
    RATIO_SPREAD_OPTION('2', "Ratio_Spread_Option"),

    /**
     * strategyCode
     */
    NO_VALUE('0', "strategyCode");

    private final char wire;

    private final String description;

    StrategyCodeOptional(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<StrategyCodeOptional> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(JELLY_ROLL);
            case 'B' -> Optional.of(BUTTERFLY);
            case 'C' -> Optional.of(CALLOR_PUT_CABINET);
            case 'D' -> Optional.of(SPREAD);
            case 'E' -> Optional.of(CALENDAR_SPREAD);
            case 'F' -> Optional.of(DIAGONAL_CALENDAR_SPREAD);
            case 'G' -> Optional.of(GUTS);
            case 'H' -> Optional.of(TWOBY_ONE_RATIO_SPREAD);
            case 'I' -> Optional.of(IRON_BUTTERFLY);
            case 'J' -> Optional.of(COMBO);
            case 'K' -> Optional.of(STRANGLE);
            case 'L' -> Optional.of(LADDER);
            case 'M' -> Optional.of(STRIP);
            case 'N' -> Optional.of(STRADDLE_CALENDAR_SPREAD);
            case 'O' -> Optional.of(PACK);
            case 'P' -> Optional.of(DIAGONAL_STRADDLE_CALENDAR_SPREAD);
            case 'Q' -> Optional.of(SIMPLE_INTER_COMMODITY_SPREAD);
            case 'R' -> Optional.of(CONVERSION_REVERSAL);
            case 'S' -> Optional.of(STRADDLE);
            case 'V' -> Optional.of(VOLATILITY_TRADE);
            case 'W' -> Optional.of(CONDOR);
            case 'X' -> Optional.of(BOX);
            case 'Y' -> Optional.of(BUNDLE);
            case 'Z' -> Optional.of(REDUCED_TICK_SPREAD);
            case 'a' -> Optional.of(LADDERVERSUS_UNDERLYING);
            case 'b' -> Optional.of(BUTTERFLYVERSUS_UNDERLYING);
            case 'c' -> Optional.of(CALL_SPREADVERSUS_PUTVERSUS_UNDERLYING);
            case 'd' -> Optional.of(CALLOR_PUT_SPREADVERSUS_UNDERLYING);
            case 'e' -> Optional.of(CALLOR_PUT_CALENDAR_SPREADVERSUS_UNDERLYING);
            case 'f' -> Optional.of(CALL_PUT_DIAGONAL_CALENDAR_SPREADVERSUS_UNDERLYING);
            case 'g' -> Optional.of(GUTSVERSUS_UNDERLYING);
            case 'h' -> Optional.of(TWOBY_ONE_CALLOR_PUT_RATIO_SPREADVERSUS_UNDERLYING);
            case 'i' -> Optional.of(IRON_BUTTERFLYVERSUS_UNDERLYING);
            case 'j' -> Optional.of(COMBOVERSUS_UNDERLYING);
            case 'k' -> Optional.of(STRANGLEVERSUS_UNDERLYING);
            case 'm' -> Optional.of(EXCHANGEFOR_PHYSICAL);
            case 'n' -> Optional.of(STRADDLE_CALENDAR_SPREADVERSUS_UNDERLYING);
            case 'p' -> Optional.of(PUT_SPREADVERSUS_CALLVERSUS_UNDERLYING);
            case 'q' -> Optional.of(DIAGONAL_STRADDLE_CALENDAR_SPREADVERSUS_UNDERLYING);
            case 'r' -> Optional.of(SYNTHETIC);
            case 's' -> Optional.of(STRADDLEVERSUS_UNDERLYING);
            case 't' -> Optional.of(CONDORVERSUS_UNDERLYING);
            case 'u' -> Optional.of(BUY_WRITE);
            case 'v' -> Optional.of(IRON_CONDORVERSUS_UNDERLYING);
            case 'w' -> Optional.of(IRON_CONDOR);
            case 'x' -> Optional.of(CALL_SPREADVERSUS_SELLA_PUT);
            case 'y' -> Optional.of(PUT_SPREADVERSUS_SELLA_CALL);
            case 'z' -> Optional.of(PUT_STRADDLEVERSUS_SELLA_CALLORA_PUT);
            case 'T' -> Optional.of(IC_SONESIDEDCOMBINATIONSAMEEXPIRY);
            case 'U' -> Optional.of(IC_STWOSIDEDCOMBINATIONSAMEEXPIRY);
            case 'l' -> Optional.of(RATIO_INTER_CONTRACT_SPREAD);
            case '1' -> Optional.of(CALL_SPREADVERSUS_PUT_OR_PUT_SPREADVERSUS_CALL);
            case '2' -> Optional.of(RATIO_SPREAD_OPTION);
            case '0' -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
