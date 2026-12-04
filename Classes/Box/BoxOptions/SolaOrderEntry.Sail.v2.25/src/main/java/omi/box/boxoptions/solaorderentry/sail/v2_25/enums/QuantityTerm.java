package omi.box.boxoptions.solaorderentry.sail.v2_25.enums;

import java.util.Optional;

/**
 * B: Surrender Quantity for Solicitation, Facilitation and Floor Trade J: Indicates that the Auction type as MIP Space: None The above value indicates that the InitO is willing to surrender a portion of the total number of contracts
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuantityTerm {

    /**
     * Surrender Quantity For Solicitation Facilitation And Floor Trade
     */
    SURRENDER_QUANTITY_FOR_SOLICITATION_FACILITATION_AND_FLOOR_TRADE('B', "Surrender Quantity For Solicitation Facilitation And Floor Trade"),

    /**
     * Indicates That The Auction Type As Mip
     */
    INDICATES_THAT_THE_AUCTION_TYPE_AS_MIP('J', "Indicates That The Auction Type As Mip"),

    /**
     * None The Above Value Indicates That The Init O Is Willing To Surrender A Portion Of The Total Number Of Contracts
     */
    NONE_THE_ABOVE_VALUE_INDICATES_THAT_THE_INIT_O_IS_WILLING_TO_SURRENDER_A_PORTION_OF_THE_TOTAL_NUMBER_OF_CONTRACTS(' ', "None The Above Value Indicates That The Init O Is Willing To Surrender A Portion Of The Total Number Of Contracts");

    private final char wire;

    private final String description;

    QuantityTerm(char wire, String description) {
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
    public static Optional<QuantityTerm> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(SURRENDER_QUANTITY_FOR_SOLICITATION_FACILITATION_AND_FLOOR_TRADE);
            case 'J' -> Optional.of(INDICATES_THAT_THE_AUCTION_TYPE_AS_MIP);
            case ' ' -> Optional.of(NONE_THE_ABOVE_VALUE_INDICATES_THAT_THE_INIT_O_IS_WILLING_TO_SURRENDER_A_PORTION_OF_THE_TOTAL_NUMBER_OF_CONTRACTS);
            default -> Optional.empty();
        };
    }
}
