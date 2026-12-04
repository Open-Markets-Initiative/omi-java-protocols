package omi.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

import java.util.Optional;

/**
 * Defines the Side values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Side {

    /**
     * Buy; Bid in the Auction Notification, Bought in the execution messages
     */
    BUY('B', "Buy; Bid in the Auction Notification, Bought in the execution messages"),

    /**
     * Sell; Sold in the execution messages
     */
    SELL('S', "Sell; Sold in the execution messages"),

    /**
     * Offer, in the Auction Notification
     */
    OFFER('O', "Offer, in the Auction Notification"),

    /**
     * Not Disclosed in the Auction Notification, Not Applicable in the execution messages
     */
    NOT_DISCLOSED('N', "Not Disclosed in the Auction Notification, Not Applicable in the execution messages");

    private final char wire;

    private final String description;

    Side(char wire, String description) {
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
    public static Optional<Side> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(BUY);
            case 'S' -> Optional.of(SELL);
            case 'O' -> Optional.of(OFFER);
            case 'N' -> Optional.of(NOT_DISCLOSED);
            default -> Optional.empty();
        };
    }
}
