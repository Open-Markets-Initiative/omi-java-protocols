package omi.bse.bseindia.eti.fbe.v1_6_14.enums;

import java.util.Optional;

/**
 * Defines the ScopeIdentifier values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ScopeIdentifier {

    /**
     * MEMBER SUSPENSION
     */
    MEMBER_SUSPENSION((short) 1, "MEMBER SUSPENSION"),

    /**
     * POSITION LIMIT SUSPENSION
     */
    POSITION_LIMIT_SUSPENSION((short) 2, "POSITION LIMIT SUSPENSION"),

    /**
     * COLLATERAL_SUSPENSION
     */
    COLLATERAL_SUSPENSION((short) 3, "COLLATERAL_SUSPENSION"),

    /**
     * COOLINGOFF_SUSPENSION
     */
    COOLING_OFF_SUSPENSION((short) 4, "COOLINGOFF_SUSPENSION"),

    /**
     * POSITION LIMIT RRM
     */
    POSITION_LIMIT_RRM((short) 5, "POSITION LIMIT RRM"),

    /**
     * MARKET
     */
    MARKET((short) 6, "MARKET"),

    /**
     * COOLINGOFF RRM
     */
    COOLING_OFF_RRM((short) 7, "COOLINGOFF RRM"),

    /**
     * COLLATERAL RRM
     */
    COLLATERAL_RRM((short) 8, "COLLATERAL RRM"),

    /**
     * POSITION LIMIT RRM(NEAR MONTH CONTRACT)
     */
    POSITION_LIMIT_RRM_NEAR((short) 9, "POSITION LIMIT RRM(NEAR MONTH CONTRACT)"),

    /**
     * No Value
     */
    NO_VALUE((short) 255, "No Value");

    private final short wire;

    private final String description;

    ScopeIdentifier(short wire, String description) {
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
    public static Optional<ScopeIdentifier> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(MEMBER_SUSPENSION);
            case 2 -> Optional.of(POSITION_LIMIT_SUSPENSION);
            case 3 -> Optional.of(COLLATERAL_SUSPENSION);
            case 4 -> Optional.of(COOLING_OFF_SUSPENSION);
            case 5 -> Optional.of(POSITION_LIMIT_RRM);
            case 6 -> Optional.of(MARKET);
            case 7 -> Optional.of(COOLING_OFF_RRM);
            case 8 -> Optional.of(COLLATERAL_RRM);
            case 9 -> Optional.of(POSITION_LIMIT_RRM_NEAR);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
