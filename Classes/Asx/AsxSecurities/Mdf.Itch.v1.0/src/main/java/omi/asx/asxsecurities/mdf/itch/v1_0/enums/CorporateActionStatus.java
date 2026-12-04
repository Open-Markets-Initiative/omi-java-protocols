package omi.asx.asxsecurities.mdf.itch.v1_0.enums;

import java.util.Optional;

/**
 * Corporate action status
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CorporateActionStatus {

    /**
     * CA Active
     */
    CA_ACTIVE((short) 1, "CA Active"),

    /**
     * CA Inactive
     */
    CA_INACTIVE((short) 2, "CA Inactive");

    private final short wire;

    private final String description;

    CorporateActionStatus(short wire, String description) {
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
    public static Optional<CorporateActionStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(CA_ACTIVE);
            case 2 -> Optional.of(CA_INACTIVE);
            default -> Optional.empty();
        };
    }
}
