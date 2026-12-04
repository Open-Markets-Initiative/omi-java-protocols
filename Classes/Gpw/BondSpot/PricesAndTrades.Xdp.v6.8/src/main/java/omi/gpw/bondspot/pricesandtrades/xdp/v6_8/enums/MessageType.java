package omi.gpw.bondspot.pricesandtrades.xdp.v6_8.enums;

import java.util.Optional;

/**
 * The type of this message
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum MessageType {

    /**
     * Trade full information message is sent each time a trade or a cancellation of a trade has occurred
     */
    TRADE_FULL_INFORMATION_MESSAGE(240, "Trade full information message is sent each time a trade or a cancellation of a trade has occurred"),

    /**
     * The Price update message contains a bid price or an ask price in case of alternative indicative price (AIP), or the modification of the last reference price on a given instrument
     */
    PRICE_UPDATE_MESSAGE(241, "The Price update message contains a bid price or an ask price in case of alternative indicative price (AIP), or the modification of the last reference price on a given instrument");

    private final int wire;

    private final String description;

    MessageType(int wire, String description) {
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
    public static Optional<MessageType> fromWire(int wire) {
        return switch (wire) {
            case 240 -> Optional.of(TRADE_FULL_INFORMATION_MESSAGE);
            case 241 -> Optional.of(PRICE_UPDATE_MESSAGE);
            default -> Optional.empty();
        };
    }
}
