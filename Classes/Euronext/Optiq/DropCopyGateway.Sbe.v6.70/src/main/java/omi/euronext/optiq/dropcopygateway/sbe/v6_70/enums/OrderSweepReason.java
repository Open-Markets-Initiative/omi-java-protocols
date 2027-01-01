package omi.euronext.optiq.dropcopygateway.sbe.v6_70.enums;

import java.util.Optional;

/**
 * orderSweepReason
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OrderSweepReason {

    /**
     * DVC_Breached
     */
    DVC_BREACHED((short) 1, "DVC_Breached"),

    /**
     * Instrument_not_eligible_for_Dark
     */
    INSTRUMENT_NOT_ELIGIBLE_FOR_DARK((short) 2, "Instrument_not_eligible_for_Dark"),

    /**
     * No_full_execution_on_DOB
     */
    NO_FULL_EXECUTION_ON_DOB((short) 3, "No_full_execution_on_DOB"),

    /**
     * orderSweepReason
     */
    NO_VALUE((short) 255, "orderSweepReason");

    private final short wire;

    private final String description;

    OrderSweepReason(short wire, String description) {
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
    public static Optional<OrderSweepReason> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(DVC_BREACHED);
            case 2 -> Optional.of(INSTRUMENT_NOT_ELIGIBLE_FOR_DARK);
            case 3 -> Optional.of(NO_FULL_EXECUTION_ON_DOB);
            case 255 -> Optional.of(NO_VALUE);
            default -> Optional.empty();
        };
    }
}
