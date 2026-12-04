package omi.nyse.arcaoptions.binarygateway.pillarstream.v3_26.enums;

import java.util.Optional;

/**
 * Specifies the risk action to perform
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RiskActionType {

    /**
     * No action specified
     */
    NOT_APPLICABLE((short) 0, "No action specified"),

    /**
     * Query risk entity for current risk control configuration, calculations, and status
     */
    QUERY((short) 1, "Query risk entity for current risk control configuration, calculations, and status"),

    /**
     * Invoke kill switch block action
     */
    KILL_SWITCH_BLOCK((short) 2, "Invoke kill switch block action"),

    /**
     * Invoke kill switch unblock action
     */
    KILL_SWITCH_UNBLOCK((short) 3, "Invoke kill switch unblock action"),

    /**
     * Cancel auction orders via kill switch
     */
    KILL_SWITCH_CANCEL_AUCTION_ORDERS((short) 4, "Cancel auction orders via kill switch"),

    /**
     * Cancel non-auction orders via kill switch
     */
    KILL_SWITCH_CANCEL_NON_AUCTION_ORDERS((short) 5, "Cancel non-auction orders via kill switch"),

    /**
     * Cancel good-til-cancel orders via kill switch
     */
    KILL_SWITCH_CANCEL_GTC_ORDERS((short) 6, "Cancel good-til-cancel orders via kill switch"),

    /**
     * Approve reinstatement following a block breach
     */
    APPROVE_REINSTATEMENT((short) 7, "Approve reinstatement following a block breach"),

    /**
     * All reinstatement approvals received and processed
     */
    RISK_ENTITY_REINSTATED((short) 8, "All reinstatement approvals received and processed");

    private final short wire;

    private final String description;

    RiskActionType(short wire, String description) {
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
    public static Optional<RiskActionType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NOT_APPLICABLE);
            case 1 -> Optional.of(QUERY);
            case 2 -> Optional.of(KILL_SWITCH_BLOCK);
            case 3 -> Optional.of(KILL_SWITCH_UNBLOCK);
            case 4 -> Optional.of(KILL_SWITCH_CANCEL_AUCTION_ORDERS);
            case 5 -> Optional.of(KILL_SWITCH_CANCEL_NON_AUCTION_ORDERS);
            case 6 -> Optional.of(KILL_SWITCH_CANCEL_GTC_ORDERS);
            case 7 -> Optional.of(APPROVE_REINSTATEMENT);
            case 8 -> Optional.of(RISK_ENTITY_REINSTATED);
            default -> Optional.empty();
        };
    }
}
