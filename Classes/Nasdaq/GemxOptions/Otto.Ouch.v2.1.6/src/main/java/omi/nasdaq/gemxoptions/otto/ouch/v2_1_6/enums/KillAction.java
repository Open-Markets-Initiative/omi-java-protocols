package omi.nasdaq.gemxoptions.otto.ouch.v2_1_6.enums;

import java.util.Optional;

/**
 * Defines the KillAction values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum KillAction {

    /**
     * Block Entry of new requests and delete all open orders
     */
    BLOCK_ENTRY_OF_NEW_REQUESTS_AND_DELETE_ALL_OPEN_ORDERS('A', "Block Entry of new requests and delete all open orders"),

    /**
     * Kill-switch block removed (by Exchange)
     */
    KILL_SWITCH_BLOCK_REMOVED_BY_EXCHANGE('R', "Kill-switch block removed (by Exchange)"),

    /**
     * Block entry of new requests
     */
    BLOCK_ENTRY_OF_NEW_REQUESTS('B', "Block entry of new requests");

    private final char wire;

    private final String description;

    KillAction(char wire, String description) {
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
    public static Optional<KillAction> fromWire(char wire) {
        return switch (wire) {
            case 'A' -> Optional.of(BLOCK_ENTRY_OF_NEW_REQUESTS_AND_DELETE_ALL_OPEN_ORDERS);
            case 'R' -> Optional.of(KILL_SWITCH_BLOCK_REMOVED_BY_EXCHANGE);
            case 'B' -> Optional.of(BLOCK_ENTRY_OF_NEW_REQUESTS);
            default -> Optional.empty();
        };
    }
}
