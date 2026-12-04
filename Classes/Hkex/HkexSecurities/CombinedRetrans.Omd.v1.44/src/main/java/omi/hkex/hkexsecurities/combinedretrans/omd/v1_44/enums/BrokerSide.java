package omi.hkex.hkexsecurities.combinedretrans.omd.v1_44.enums;

import java.util.Optional;

/**
 * Side of the order (PDF field "Side"; renamed to BQSide to disambiguate from the Bid/Offer Side used in other order-book messages).
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum BrokerSide {

    /**
     * Buy
     */
    BUY(1, "Buy"),

    /**
     * Sell
     */
    SELL(2, "Sell");

    private final int wire;

    private final String description;

    BrokerSide(int wire, String description) {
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
    public static Optional<BrokerSide> fromWire(int wire) {
        return switch (wire) {
            case 1 -> Optional.of(BUY);
            case 2 -> Optional.of(SELL);
            default -> Optional.empty();
        };
    }
}
