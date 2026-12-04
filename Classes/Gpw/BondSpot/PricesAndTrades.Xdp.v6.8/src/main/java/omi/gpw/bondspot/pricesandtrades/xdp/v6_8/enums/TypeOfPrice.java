package omi.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

import java.util.Optional;

/**
 * Market- Code identifying the type of price that is updated
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum TypeOfPrice {

    /**
     * Bid Price The Indicative Sell Price Of Instrument Calculated In Accordance With The Regulation For Treasury Securities Fixing Determined By Nbp
     */
    BID_PRICE_THE_INDICATIVE_SELL_PRICE_OF_INSTRUMENT_CALCULATED_IN_ACCORDANCE_WITH_THE_REGULATION_FOR_TREASURY_SECURITIES_FIXING_DETERMINED_BY_NBP(2, "Bid Price The Indicative Sell Price Of Instrument Calculated In Accordance With The Regulation For Treasury Securities Fixing Determined By Nbp"),

    /**
     * Ask Price The Indicative Buy Price Of Instrument Calculated In Accordance With The Regulation For Treasury Securities Fixing Determined By Nbp
     */
    ASK_PRICE_THE_INDICATIVE_BUY_PRICE_OF_INSTRUMENT_CALCULATED_IN_ACCORDANCE_WITH_THE_REGULATION_FOR_TREASURY_SECURITIES_FIXING_DETERMINED_BY_NBP(3, "Ask Price The Indicative Buy Price Of Instrument Calculated In Accordance With The Regulation For Treasury Securities Fixing Determined By Nbp"),

    /**
     * Change Of First Price
     */
    CHANGE_OF_FIRST_PRICE(30, "Change Of First Price"),

    /**
     * New High Price
     */
    NEW_HIGH_PRICE(31, "New High Price"),

    /**
     * New Low Price
     */
    NEW_LOW_PRICE(32, "New Low Price"),

    /**
     * New Last Price
     */
    NEW_LAST_PRICE(33, "New Last Price"),

    /**
     * Reference Price
     */
    REFERENCE_PRICE(34, "Reference Price"),

    /**
     * Fixing Price Calculated As The Arithmetic Mean Of The Indicative Buy Price And The Indicative Sell Price Of A Given Treasury Security
     */
    FIXING_PRICE_CALCULATED_AS_THE_ARITHMETIC_MEAN_OF_THE_INDICATIVE_BUY_PRICE_AND_THE_INDICATIVE_SELL_PRICE_OF_A_GIVEN_TREASURY_SECURITY(50, "Fixing Price Calculated As The Arithmetic Mean Of The Indicative Buy Price And The Indicative Sell Price Of A Given Treasury Security"),

    /**
     * Reference Price Tbsp Price
     */
    REFERENCE_PRICE_TBSP_PRICE(77, "Reference Price Tbsp Price"),

    /**
     * Reference Price Tbs Pfix Price
     */
    REFERENCE_PRICE_TBS_PFIX_PRICE(78, "Reference Price Tbs Pfix Price"),

    /**
     * Mid Price
     */
    MID_PRICE(88, "Mid Price"),

    /**
     * Treasury Bond Spot Spot Price The Reference Price For Repo Trades For Fixing Instruments
     */
    TREASURY_BOND_SPOT_SPOT_PRICE_THE_REFERENCE_PRICE_FOR_REPO_TRADES_FOR_FIXING_INSTRUMENTS(99, "Treasury Bond Spot Spot Price The Reference Price For Repo Trades For Fixing Instruments");

    private final int wire;

    private final String description;

    TypeOfPrice(int wire, String description) {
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
    public static Optional<TypeOfPrice> fromWire(int wire) {
        return switch (wire) {
            case 2 -> Optional.of(BID_PRICE_THE_INDICATIVE_SELL_PRICE_OF_INSTRUMENT_CALCULATED_IN_ACCORDANCE_WITH_THE_REGULATION_FOR_TREASURY_SECURITIES_FIXING_DETERMINED_BY_NBP);
            case 3 -> Optional.of(ASK_PRICE_THE_INDICATIVE_BUY_PRICE_OF_INSTRUMENT_CALCULATED_IN_ACCORDANCE_WITH_THE_REGULATION_FOR_TREASURY_SECURITIES_FIXING_DETERMINED_BY_NBP);
            case 30 -> Optional.of(CHANGE_OF_FIRST_PRICE);
            case 31 -> Optional.of(NEW_HIGH_PRICE);
            case 32 -> Optional.of(NEW_LOW_PRICE);
            case 33 -> Optional.of(NEW_LAST_PRICE);
            case 34 -> Optional.of(REFERENCE_PRICE);
            case 50 -> Optional.of(FIXING_PRICE_CALCULATED_AS_THE_ARITHMETIC_MEAN_OF_THE_INDICATIVE_BUY_PRICE_AND_THE_INDICATIVE_SELL_PRICE_OF_A_GIVEN_TREASURY_SECURITY);
            case 77 -> Optional.of(REFERENCE_PRICE_TBSP_PRICE);
            case 78 -> Optional.of(REFERENCE_PRICE_TBS_PFIX_PRICE);
            case 88 -> Optional.of(MID_PRICE);
            case 99 -> Optional.of(TREASURY_BOND_SPOT_SPOT_PRICE_THE_REFERENCE_PRICE_FOR_REPO_TRADES_FOR_FIXING_INSTRUMENTS);
            default -> Optional.empty();
        };
    }
}
