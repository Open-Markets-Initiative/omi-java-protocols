package omi.nseindia.nseslbm.broadcast.nnfbcast.v2_7.enums;

import java.util.Optional;

/**
 * Instrument type of the security
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentType {

    /**
     * Equities
     */
    EQUITIES((short) 0, "Equities"),

    /**
     * Preference shares
     */
    PREFERENCE_SHARES((short) 1, "Preference shares"),

    /**
     * Debentures
     */
    DEBENTURES((short) 2, "Debentures"),

    /**
     * Warrants
     */
    WARRANTS((short) 3, "Warrants"),

    /**
     * Miscellaneous
     */
    MISCELLANEOUS((short) 4, "Miscellaneous");

    private final short wire;

    private final String description;

    InstrumentType(short wire, String description) {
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
    public static Optional<InstrumentType> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(EQUITIES);
            case 1 -> Optional.of(PREFERENCE_SHARES);
            case 2 -> Optional.of(DEBENTURES);
            case 3 -> Optional.of(WARRANTS);
            case 4 -> Optional.of(MISCELLANEOUS);
            default -> Optional.empty();
        };
    }
}
