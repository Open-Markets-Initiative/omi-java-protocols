package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * SubscriptionRequestType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef {

    /**
     * Snapshot
     */
    SNAPSHOT('0', "Snapshot"),

    /**
     * Update
     */
    UPDATE('1', "Update"),

    /**
     * Unsubscribe
     */
    UNSUBSCRIBE('2', "Unsubscribe");

    private final char wire;

    private final String description;

    SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef(char wire, String description) {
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
    public static Optional<SubscriptionRequestTypeSubscriptionRequestTypeEnumSecDef> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(SNAPSHOT);
            case '1' -> Optional.of(UPDATE);
            case '2' -> Optional.of(UNSUBSCRIBE);
            default -> Optional.empty();
        };
    }
}
