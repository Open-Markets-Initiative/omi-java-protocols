package omi.szse.szsesecurities.multicastmarketdata.szsebinary.v1_17.enums;

import java.util.Optional;

/**
 * Re-transmitting status, only effective when the Market Data GateWay front-end processor returns to the Vendor Supplied System server
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResendStatus {

    /**
     * Finished
     */
    FINISHED((short) 1, "Finished"),

    /**
     * Part of requested data has not been returned yet
     */
    PARTLY_FINISHED((short) 2, "Part of requested data has not been returned yet"),

    /**
     * No Authority Rights
     */
    NO_AUTHORITY_RIGHTS((short) 3, "No Authority Rights"),

    /**
     * Data Is Not Applicable
     */
    DATA_IS_NOT_APPLICABLE((short) 4, "Data Is Not Applicable");

    private final short wire;

    private final String description;

    ResendStatus(short wire, String description) {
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
    public static Optional<ResendStatus> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(FINISHED);
            case 2 -> Optional.of(PARTLY_FINISHED);
            case 3 -> Optional.of(NO_AUTHORITY_RIGHTS);
            case 4 -> Optional.of(DATA_IS_NOT_APPLICABLE);
            default -> Optional.empty();
        };
    }
}
