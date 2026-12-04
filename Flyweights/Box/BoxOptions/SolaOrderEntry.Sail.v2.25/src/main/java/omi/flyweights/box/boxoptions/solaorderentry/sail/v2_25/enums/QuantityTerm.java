package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * B: Surrender Quantity for Solicitation, Facilitation and Floor Trade J: Indicates that the Auction type as MIP Space: None The above value indicates that the InitO is willing to surrender a portion of the total number of contracts
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum QuantityTerm {

    /**
     * Surrender Quantity For Solicitation Facilitation And Floor Trade
     */
    SURRENDER_QUANTITY_FOR_SOLICITATION_FACILITATION_AND_FLOOR_TRADE('B'),

    /**
     * Indicates That The Auction Type As Mip
     */
    INDICATES_THAT_THE_AUCTION_TYPE_AS_MIP('J'),

    /**
     * None The Above Value Indicates That The Init O Is Willing To Surrender A Portion Of The Total Number Of Contracts
     */
    NONE_THE_ABOVE_VALUE_INDICATES_THAT_THE_INIT_O_IS_WILLING_TO_SURRENDER_A_PORTION_OF_THE_TOTAL_NUMBER_OF_CONTRACTS(' ');

    private static final QuantityTerm[] BY_WIRE = new QuantityTerm[256];

    static {
        for (QuantityTerm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    QuantityTerm(char wire) {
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
    public static QuantityTerm get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
