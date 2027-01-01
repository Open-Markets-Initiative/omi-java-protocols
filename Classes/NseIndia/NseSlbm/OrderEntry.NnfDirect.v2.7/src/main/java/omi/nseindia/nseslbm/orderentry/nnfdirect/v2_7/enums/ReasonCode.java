package omi.nseindia.nseslbm.orderentry.nnfdirect.v2_7.enums;

import java.util.Optional;

/**
 * Reason code for an order request rejection or an order being frozen
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ReasonCode {

    /**
     * Set to zero while sending the request to the host
     */
    NOT_SET((short) 0, "Set to zero while sending the request to the host"),

    /**
     * Security
     */
    SECURITY((short) 5, "Security"),

    /**
     * Broker
     */
    BROKER((short) 6, "Broker"),

    /**
     * Branch
     */
    BRANCH((short) 7, "Branch"),

    /**
     * User
     */
    USER((short) 8, "User"),

    /**
     * Participant
     */
    PARTICIPANT((short) 9, "Participant"),

    /**
     * Counter party
     */
    COUNTER_PARTY((short) 10, "Counter party"),

    /**
     * Order number
     */
    ORDER_NUMBER((short) 11, "Order number"),

    /**
     * Auction number
     */
    AUCTION_NUMBER((short) 15, "Auction number"),

    /**
     * Price freeze
     */
    PRICE_FREEZE((short) 17, "Price freeze"),

    /**
     * Quantity freeze
     */
    QUANTITY_FREEZE((short) 18, "Quantity freeze");

    private final short wire;

    private final String description;

    ReasonCode(short wire, String description) {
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
    public static Optional<ReasonCode> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_SET);
            case 5 -> Optional.of(SECURITY);
            case 6 -> Optional.of(BROKER);
            case 7 -> Optional.of(BRANCH);
            case 8 -> Optional.of(USER);
            case 9 -> Optional.of(PARTICIPANT);
            case 10 -> Optional.of(COUNTER_PARTY);
            case 11 -> Optional.of(ORDER_NUMBER);
            case 15 -> Optional.of(AUCTION_NUMBER);
            case 17 -> Optional.of(PRICE_FREEZE);
            case 18 -> Optional.of(QUANTITY_FREEZE);
            default -> Optional.empty();
        };
    }
}
