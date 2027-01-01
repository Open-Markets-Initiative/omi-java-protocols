package omi.cboe.cxeequities.binaryorderentry.boe.v2_0_83.enums;

import java.util.Optional;

/**
 * Defines the TrdSubType values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum TrdSubType {

    /**
     * Agency Cross trade (deprecated for BXE, CXE, and UK APA)
     */
    AGENCY_CROSS_TRADE((short) 37, "Agency Cross trade (deprecated for BXE, CXE, and UK APA)");

    private final short wire;

    private final String description;

    TrdSubType(short wire, String description) {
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
    public static Optional<TrdSubType> fromWire(short wire) {
        return wire == 37 ? Optional.of(AGENCY_CROSS_TRADE) : Optional.empty();
    }
}
