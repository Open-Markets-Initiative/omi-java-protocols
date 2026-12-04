package omi.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

import java.util.Optional;

/**
 * Order status update
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UpdateStatus {

    /**
     * Stop Order Triggered
     */
    STOP_ORDER_TRIGGERED('S', "Stop Order Triggered");

    private final char wire;

    private final String description;

    UpdateStatus(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<UpdateStatus> fromWire(char wire) {
        return wire == 'S' ? Optional.of(STOP_ORDER_TRIGGERED) : Optional.empty();
    }
}
