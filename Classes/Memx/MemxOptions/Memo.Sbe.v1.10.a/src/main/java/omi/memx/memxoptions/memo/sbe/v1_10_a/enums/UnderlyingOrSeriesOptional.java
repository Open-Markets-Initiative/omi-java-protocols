package omi.memx.memxoptions.memo.sbe.v1_10_a.enums;

import java.util.Optional;

/**
 * If UnderlyingOrSeries is set to CancelAllOnSeries then OptionsSecurityID must be provided to denote the specific option series (root, put/call, expiration, and strike price) to cancel orders on. This option must be a series of the provided underlying symbol. If UnderlyingOrSeries is set to CancelAllOnUnderlying then all orders on that underlying that match the rest of the filter will be canceled.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum UnderlyingOrSeriesOptional {

    /**
     * CancelAllOnUnderlying
     */
    CANCEL_ALL_ON_UNDERLYING((short) 0, "CancelAllOnUnderlying"),

    /**
     * CancelAllOnSeries
     */
    CANCEL_ALL_ON_SERIES((short) 1, "CancelAllOnSeries"),

    /**
     * NullValue
     */
    NULL_VALUE((short) 255, "NullValue"),

    /**
     * UnderlyingOrSeries
     */
    NO_VALUE((short) 255, "UnderlyingOrSeries");

    private final short wire;

    private final String description;

    UnderlyingOrSeriesOptional(short wire, String description) {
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
    public static Optional<UnderlyingOrSeriesOptional> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(CANCEL_ALL_ON_UNDERLYING);
            case 1 -> Optional.of(CANCEL_ALL_ON_SERIES);
            case 255 -> Optional.of(NULL_VALUE);
            default -> Optional.empty();
        };
    }
}
