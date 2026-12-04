package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Anti-Wash instruction to indicate how to handle the trade situation: B = CancelBothInboundOrderAndOpposite RestingOrder I = CancelInboundOrder O = CancelOppositeRestingOrder Note: This field is not provided if the AntiWashId field is empty. Note: This field must be provided if the AntiWashId field is not empty.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AntiWashInstruction {

    /**
     * Cancel Both Inbound Order And Opposite Resting Order
     */
    CANCEL_BOTH_INBOUND_ORDER_AND_OPPOSITE_RESTING_ORDER('B', "Cancel Both Inbound Order And Opposite Resting Order"),

    /**
     * Cancel Inbound Order
     */
    CANCEL_INBOUND_ORDER('I', "Cancel Inbound Order"),

    /**
     * Cancel Opposite Resting Order
     */
    CANCEL_OPPOSITE_RESTING_ORDER('O', "Cancel Opposite Resting Order");

    private final char wire;

    private final String description;

    AntiWashInstruction(char wire, String description) {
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
    public static Optional<AntiWashInstruction> fromWire(char wire) {
        return switch (wire) {
            case 'B' -> Optional.of(CANCEL_BOTH_INBOUND_ORDER_AND_OPPOSITE_RESTING_ORDER);
            case 'I' -> Optional.of(CANCEL_INBOUND_ORDER);
            case 'O' -> Optional.of(CANCEL_OPPOSITE_RESTING_ORDER);
            default -> Optional.empty();
        };
    }
}
