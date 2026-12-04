package omi.hkex.hkexsecurities.mmdh.omd.v2_1.enums;

import java.util.Optional;

/**
 * Status of the refresh response.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum RefreshStatus {

    /**
     * Request Fully Processed
     */
    REQUEST_FULLY_PROCESSED((short) 0, "Request Fully Processed");

    private final short wire;

    private final String description;

    RefreshStatus(short wire, String description) {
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
    public static Optional<RefreshStatus> fromWire(short wire) {
        return wire == 0 ? Optional.of(REQUEST_FULLY_PROCESSED) : Optional.empty();
    }
}
