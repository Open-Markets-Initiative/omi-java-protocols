package omi.flyweights.euronext.optiq.orderentrygateway.sbe.v6_64.enums;

/**
 * strategyCode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StrategyCodeOptional {

    /**
     * Jelly_Roll
     */
    JELLY_ROLL('A'),

    /**
     * Butterfly
     */
    BUTTERFLY('B'),

    /**
     * Call_or_Put_Cabinet
     */
    CALL_OR_PUT_CABINET('C'),

    /**
     * Spread
     */
    SPREAD('D'),

    /**
     * Calendar_Spread
     */
    CALENDAR_SPREAD('E'),

    /**
     * Diagonal_Calendar_Spread
     */
    DIAGONAL_CALENDAR_SPREAD('F'),

    /**
     * Guts
     */
    GUTS('G'),

    /**
     * Two_by_One_Ratio_Spread
     */
    TWO_BY_ONE_RATIO_SPREAD('H'),

    /**
     * Iron_Butterfly
     */
    IRON_BUTTERFLY('I'),

    /**
     * Combo
     */
    COMBO('J'),

    /**
     * Strangle
     */
    STRANGLE('K'),

    /**
     * Ladder
     */
    LADDER('L'),

    /**
     * Strip
     */
    STRIP('M'),

    /**
     * Straddle_Calendar_Spread
     */
    STRADDLE_CALENDAR_SPREAD('N'),

    /**
     * Pack
     */
    PACK('O'),

    /**
     * Diagonal_Straddle_Calendar_Spread
     */
    DIAGONAL_STRADDLE_CALENDAR_SPREAD('P'),

    /**
     * Simple_Inter_Commodity_Spread
     */
    SIMPLE_INTER_COMMODITY_SPREAD('Q'),

    /**
     * Conversion_Reversal
     */
    CONVERSION_REVERSAL('R'),

    /**
     * Straddle
     */
    STRADDLE('S'),

    /**
     * Volatility_Trade
     */
    VOLATILITY_TRADE('V'),

    /**
     * Condor
     */
    CONDOR('W'),

    /**
     * Box
     */
    BOX('X'),

    /**
     * Bundle
     */
    BUNDLE('Y'),

    /**
     * Reduced_Tick_Spread
     */
    REDUCED_TICK_SPREAD('Z'),

    /**
     * Ladder_versus_Underlying
     */
    LADDER_VERSUS_UNDERLYING('a'),

    /**
     * Butterfly_versus_Underlying
     */
    BUTTERFLY_VERSUS_UNDERLYING('b'),

    /**
     * Call_Spread_versus_Put_versus_Underlying
     */
    CALL_SPREAD_VERSUS_PUT_VERSUS_UNDERLYING('c'),

    /**
     * Call_or_Put_Spread_versus_Underlying
     */
    CALL_OR_PUT_SPREAD_VERSUS_UNDERLYING('d'),

    /**
     * Call_or_Put_Calendar_Spread_versus_Underlying
     */
    CALL_OR_PUT_CALENDAR_SPREAD_VERSUS_UNDERLYING('e'),

    /**
     * CallPut_Diagonal_Calendar_Spread_versus_Underlying
     */
    CALL_PUT_DIAGONAL_CALENDAR_SPREAD_VERSUS_UNDERLYING('f'),

    /**
     * Guts_versus_Underlying
     */
    GUTS_VERSUS_UNDERLYING('g'),

    /**
     * Two_by_One_Call_or_Put_Ratio_Spread_versus_Underlying
     */
    TWO_BY_ONE_CALL_OR_PUT_RATIO_SPREAD_VERSUS_UNDERLYING('h'),

    /**
     * Iron_Butterfly_versus_Underlying
     */
    IRON_BUTTERFLY_VERSUS_UNDERLYING('i'),

    /**
     * Combo_versus_Underlying
     */
    COMBO_VERSUS_UNDERLYING('j'),

    /**
     * Strangle_versus_Underlying
     */
    STRANGLE_VERSUS_UNDERLYING('k'),

    /**
     * Exchange_for_Physical
     */
    EXCHANGE_FOR_PHYSICAL('m'),

    /**
     * Straddle_Calendar_Spread_versus_Underlying
     */
    STRADDLE_CALENDAR_SPREAD_VERSUS_UNDERLYING('n'),

    /**
     * Put_Spread_versus_Call_versus_Underlying
     */
    PUT_SPREAD_VERSUS_CALL_VERSUS_UNDERLYING('p'),

    /**
     * Diagonal_Straddle_Calendar_Spread_versus_Underlying
     */
    DIAGONAL_STRADDLE_CALENDAR_SPREAD_VERSUS_UNDERLYING('q'),

    /**
     * Synthetic
     */
    SYNTHETIC('r'),

    /**
     * Straddle_versus_Underlying
     */
    STRADDLE_VERSUS_UNDERLYING('s'),

    /**
     * Condor_versus_Underlying
     */
    CONDOR_VERSUS_UNDERLYING('t'),

    /**
     * Buy_Write
     */
    BUY_WRITE('u'),

    /**
     * Iron_Condor_versus_Underlying
     */
    IRON_CONDOR_VERSUS_UNDERLYING('v'),

    /**
     * Iron_Condor
     */
    IRON_CONDOR('w'),

    /**
     * Call_Spread_versus_Sell_a_Put
     */
    CALL_SPREAD_VERSUS_SELL_A_PUT('x'),

    /**
     * Put_Spread_versus_Sell_a_Call
     */
    PUT_SPREAD_VERSUS_SELL_A_CALL('y'),

    /**
     * Put_Straddle_versus_Sell_a_Call_or_a_Put
     */
    PUT_STRADDLE_VERSUS_SELL_A_CALL_OR_A_PUT('z'),

    /**
     * ICS_one_sided_combination_same_expiry
     */
    ICS_ONE_SIDED_COMBINATION_SAME_EXPIRY('T'),

    /**
     * ICS_two_sided_combination_same_expiry
     */
    ICS_TWO_SIDED_COMBINATION_SAME_EXPIRY('U'),

    /**
     * Ratio_Inter_Contract_Spread
     */
    RATIO_INTER_CONTRACT_SPREAD('l'),

    /**
     * Call_Spread_versus_Put_Or_Put_Spread_versus_Call
     */
    CALL_SPREAD_VERSUS_PUT_OR_PUT_SPREAD_VERSUS_CALL('1'),

    /**
     * Ratio_Spread_Option
     */
    RATIO_SPREAD_OPTION('2'),

    /**
     * strategyCode
     */
    NO_VALUE('0');

    private static final StrategyCodeOptional[] BY_WIRE = new StrategyCodeOptional[256];

    static {
        for (StrategyCodeOptional value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StrategyCodeOptional(char wire) {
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
    public static StrategyCodeOptional get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
