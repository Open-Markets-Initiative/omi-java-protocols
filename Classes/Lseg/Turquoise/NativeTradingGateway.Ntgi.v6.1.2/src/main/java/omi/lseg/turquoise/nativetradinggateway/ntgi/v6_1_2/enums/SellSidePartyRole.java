package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Role of the specified Firm.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum SellSidePartyRole {

    /**
     * Executing Firm
     */
    EXECUTING_FIRM((short) 1, "Executing Firm"),

    /**
     * Counterparty Firm
     */
    COUNTERPARTY_FIRM((short) 17, "Counterparty Firm");

    private final short wire;

    private final String description;

    SellSidePartyRole(short wire, String description) {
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
    public static Optional<SellSidePartyRole> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(EXECUTING_FIRM);
            case 17 -> Optional.of(COUNTERPARTY_FIRM);
            default -> Optional.empty();
        };
    }
}
