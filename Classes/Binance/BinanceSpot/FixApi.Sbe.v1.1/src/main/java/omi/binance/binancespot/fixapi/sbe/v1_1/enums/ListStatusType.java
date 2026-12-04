package omi.binance.binancespot.fixapi.sbe.v1_1.enums;

import java.util.Optional;

/**
 * ListStatusType
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ListStatusType {

    /**
     * Response
     */
    RESPONSE((short) 2, "Response"),

    /**
     * ExecStarted
     */
    EXEC_STARTED((short) 4, "ExecStarted"),

    /**
     * AllDone
     */
    ALL_DONE((short) 5, "AllDone"),

    /**
     * Updated
     */
    UPDATED((short) 100, "Updated"),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254, "NonRepresentable");

    private final short wire;

    private final String description;

    ListStatusType(short wire, String description) {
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
    public static Optional<ListStatusType> fromWire(short wire) {
        return switch (wire) {
            case 2 -> Optional.of(RESPONSE);
            case 4 -> Optional.of(EXEC_STARTED);
            case 5 -> Optional.of(ALL_DONE);
            case 100 -> Optional.of(UPDATED);
            case 254 -> Optional.of(NON_REPRESENTABLE);
            default -> Optional.empty();
        };
    }
}
