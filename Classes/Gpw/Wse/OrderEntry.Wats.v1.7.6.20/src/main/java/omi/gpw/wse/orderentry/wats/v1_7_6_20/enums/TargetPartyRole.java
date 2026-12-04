package omi.gpw.wse.orderentry.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Target party role filter selection field
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TargetPartyRole {

    /**
     * No filtering
     */
    NONE((short) 0, "No filtering"),

    /**
     * Liquidity provider
     */
    LIQUIDITY_PROVIDER((short) 35, "Liquidity provider"),

    /**
     * Sender location
     */
    SENDER_LOCATION((short) 54, "Sender location"),

    /**
     * Market maker
     */
    MARKET_MAKER((short) 66, "Market maker"),

    /**
     * Client ID
     */
    CLIENT_ID((short) 3, "Client ID"),

    /**
     * Executing trader
     */
    EXECUTING_TRADER((short) 12, "Executing trader"),

    /**
     * Investment decision maker
     */
    INVESTMENT_DECISION_MAKER((short) 122, "Investment decision maker");

    private final short wire;

    private final String description;

    TargetPartyRole(short wire, String description) {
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
    public static Optional<TargetPartyRole> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(NONE);
            case 35 -> Optional.of(LIQUIDITY_PROVIDER);
            case 54 -> Optional.of(SENDER_LOCATION);
            case 66 -> Optional.of(MARKET_MAKER);
            case 3 -> Optional.of(CLIENT_ID);
            case 12 -> Optional.of(EXECUTING_TRADER);
            case 122 -> Optional.of(INVESTMENT_DECISION_MAKER);
            default -> Optional.empty();
        };
    }
}
