package omi.nseindia.nseegr.broadcast.nnfbcast.v1_3.enums;

import java.util.Optional;

/**
 * One if the turnover limit is about to be exceeded, two if it is exceeded and the broker is deactivated.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum WarningType {

    /**
     * Turnover Limit About To Be Exceeded
     */
    TURNOVER_LIMIT_ABOUT_TO_BE_EXCEEDED((short) 1, "Turnover Limit About To Be Exceeded"),

    /**
     * Turnover Limit Exceeded And The Broker Deactivated
     */
    TURNOVER_LIMIT_EXCEEDED_AND_THE_BROKER_DEACTIVATED((short) 2, "Turnover Limit Exceeded And The Broker Deactivated");

    private final short wire;

    private final String description;

    WarningType(short wire, String description) {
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
    public static Optional<WarningType> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(TURNOVER_LIMIT_ABOUT_TO_BE_EXCEEDED);
            case 2 -> Optional.of(TURNOVER_LIMIT_EXCEEDED_AND_THE_BROKER_DEACTIVATED);
            default -> Optional.empty();
        };
    }
}
