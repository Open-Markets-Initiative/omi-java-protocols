package omi.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums;

import java.util.Optional;

/**
 * Identifier of settlement type
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SettlementType {

    /**
     * Not applicable
     */
    NOT_APPLICABLE((short) 1, "Not applicable"),

    /**
     * Derivatives are settled in cash
     */
    CASH_SETTLEMENT((short) 2, "Derivatives are settled in cash"),

    /**
     * Derivatives are settled as physical delivery of the underlying
     */
    PHYSICAL_DELIVERY((short) 3, "Derivatives are settled as physical delivery of the underlying");

    private final short wire;

    private final String description;

    SettlementType(short wire, String description) {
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
    public static Optional<SettlementType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(NOT_APPLICABLE);
            case 2 -> Optional.of(CASH_SETTLEMENT);
            case 3 -> Optional.of(PHYSICAL_DELIVERY);
            default -> Optional.empty();
        };
    }
}
