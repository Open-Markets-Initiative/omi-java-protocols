package omi.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

import java.util.Optional;

/**
 * LastRptRequested
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum LastRptRequested {

    /**
     * false
     */
    FALSE((short) 0, "false"),

    /**
     * true
     */
    TRUE((short) 1, "true"),

    /**
     * LastRptRequested
     */
    NO_VALUE((short) 255, "LastRptRequested");

    private final short wire;

    private final String description;

    LastRptRequested(short wire, String description) {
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
    public static Optional<LastRptRequested> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(FALSE);
            case 1 -> Optional.of(TRUE);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
