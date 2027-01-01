package omi.cboe.cboeeurope.multicasttradereporting.pitch.v6_68.enums;

import java.util.Optional;

/**
 * MMT Levels 3.2
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NegotiatedTrade {

    /**
     * Nliq Negotiated Trade In Liquid Financial Instruments
     */
    NEGOTIATED_TRADE_IN_LIQUID_FINANCIAL_INSTRUMENTS('1', "Nliq Negotiated Trade In Liquid Financial Instruments"),

    /**
     * Oilq Negotiated Trade In Illiquid Financial Instruments
     */
    NEGOTIATED_TRADE_IN_ILLIQUID_FINANCIAL_INSTRUMENTS('2', "Oilq Negotiated Trade In Illiquid Financial Instruments"),

    /**
     * Pric Negotiated Trade Subject To Conditions Other Than The Current Market Price
     */
    NEGOTIATED_TRADE_SUBJECT_TO_CONDITIONS_OTHER_THAN_THE_CURRENT_MARKET_PRICE('3', "Pric Negotiated Trade Subject To Conditions Other Than The Current Market Price"),

    /**
     * Nego For Euesma Rts 2 Transactions Which Are Negotiated Privately But Reported Under The Rules Of A Trading Venue
     */
    NEGOTIATED_PRIVATELY_BUT_REPORTED_UNDER_THE_RULES_OF_A_TRADING_VENUE('N', "Nego For Euesma Rts 2 Transactions Which Are Negotiated Privately But Reported Under The Rules Of A Trading Venue"),

    /**
     * Ilqd Pre Trade Transparency Waiver For Illiquid Instrument On An Si
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ILLIQUID_INSTRUMENT_ON_AN_SI('4', "Ilqd Pre Trade Transparency Waiver For Illiquid Instrument On An Si"),

    /**
     * Size Pre Trade Transparency Waiver For Above Standard Market Size On An Si
     */
    PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ABOVE_STANDARD_MARKET_SIZE_ON_AN_SI('5', "Size Pre Trade Transparency Waiver For Above Standard Market Size On An Si"),

    /**
     * Ilqd Pre Trade Transparency Waiver For Illiquid Instrument On An Si Size Pre Trade Transparency Waiver For Above Standard Market Size On An Si
     */
    PRE_TRADE_TRANSPARENCY_WAIVERS_FOR_ILLIQUID_INSTRUMENT_ON_AN_SI_AND_ABOVE_STANDARD_MARKET_SIZE_ON_AN_SI('6', "Ilqd Pre Trade Transparency Waiver For Illiquid Instrument On An Si Size Pre Trade Transparency Waiver For Above Standard Market Size On An Si"),

    /**
     * Not A Negotiated Trade
     */
    NOT_A_NEGOTIATED_TRADE('-', "Not A Negotiated Trade"),

    /**
     * Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_LARGER_THAN_LIS_BROUGHT_ONTO_A_VENUE('7', "Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue"),

    /**
     * Netw Negotiated Trade With Pre Trade Transparency Waiver
     */
    NEGOTIATED_TRADE_WITH_PRE_TRADE_TRANSPARENCY_WAIVER('8', "Netw Negotiated Trade With Pre Trade Transparency Waiver"),

    /**
     * Nliq Negotiated Trade In Liquid Financial Instruments Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_IN_LIQUID_FINANCIAL_INSTRUMENTS_AND_LARGER_THAN_LIS('9', "Nliq Negotiated Trade In Liquid Financial Instruments Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue"),

    /**
     * Oilq Negotiated Trade In Illiquid Financial Instruments Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_IN_ILLIQUID_FINANCIAL_INSTRUMENTS_AND_LARGER_THAN_LIS('a', "Oilq Negotiated Trade In Illiquid Financial Instruments Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue"),

    /**
     * Pric Negotiated Trade Subject To Conditions Other Than The Current Market Price Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_SUBJECT_TO_CONDITIONS_OTHER_THAN_THE_CURRENT_MARKET_PRICE_AND_LARGER_THAN_LIS('b', "Pric Negotiated Trade Subject To Conditions Other Than The Current Market Price Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue"),

    /**
     * Netw Negotiated Trade With Pre Trade Transparency Waiver Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue
     */
    NEGOTIATED_TRADE_WITH_PRE_TRADE_TRANSPARENCY_WAIVER_AND_LARGER_THAN_LIS('c', "Netw Negotiated Trade With Pre Trade Transparency Waiver Ntls Negotiated Trade Larger Than Lis Brought Onto A Venue");

    private final char wire;

    private final String description;

    NegotiatedTrade(char wire, String description) {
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
    public static Optional<NegotiatedTrade> fromWire(char wire) {
        return switch (wire) {
            case '1' -> Optional.of(NEGOTIATED_TRADE_IN_LIQUID_FINANCIAL_INSTRUMENTS);
            case '2' -> Optional.of(NEGOTIATED_TRADE_IN_ILLIQUID_FINANCIAL_INSTRUMENTS);
            case '3' -> Optional.of(NEGOTIATED_TRADE_SUBJECT_TO_CONDITIONS_OTHER_THAN_THE_CURRENT_MARKET_PRICE);
            case 'N' -> Optional.of(NEGOTIATED_PRIVATELY_BUT_REPORTED_UNDER_THE_RULES_OF_A_TRADING_VENUE);
            case '4' -> Optional.of(PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ILLIQUID_INSTRUMENT_ON_AN_SI);
            case '5' -> Optional.of(PRE_TRADE_TRANSPARENCY_WAIVER_FOR_ABOVE_STANDARD_MARKET_SIZE_ON_AN_SI);
            case '6' -> Optional.of(PRE_TRADE_TRANSPARENCY_WAIVERS_FOR_ILLIQUID_INSTRUMENT_ON_AN_SI_AND_ABOVE_STANDARD_MARKET_SIZE_ON_AN_SI);
            case '-' -> Optional.of(NOT_A_NEGOTIATED_TRADE);
            case '7' -> Optional.of(NEGOTIATED_TRADE_LARGER_THAN_LIS_BROUGHT_ONTO_A_VENUE);
            case '8' -> Optional.of(NEGOTIATED_TRADE_WITH_PRE_TRADE_TRANSPARENCY_WAIVER);
            case '9' -> Optional.of(NEGOTIATED_TRADE_IN_LIQUID_FINANCIAL_INSTRUMENTS_AND_LARGER_THAN_LIS);
            case 'a' -> Optional.of(NEGOTIATED_TRADE_IN_ILLIQUID_FINANCIAL_INSTRUMENTS_AND_LARGER_THAN_LIS);
            case 'b' -> Optional.of(NEGOTIATED_TRADE_SUBJECT_TO_CONDITIONS_OTHER_THAN_THE_CURRENT_MARKET_PRICE_AND_LARGER_THAN_LIS);
            case 'c' -> Optional.of(NEGOTIATED_TRADE_WITH_PRE_TRADE_TRANSPARENCY_WAIVER_AND_LARGER_THAN_LIS);
            default -> Optional.empty();
        };
    }
}
