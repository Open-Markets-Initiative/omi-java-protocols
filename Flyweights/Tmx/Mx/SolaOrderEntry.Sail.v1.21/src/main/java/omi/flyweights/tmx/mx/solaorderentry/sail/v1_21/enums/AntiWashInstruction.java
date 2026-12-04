package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Anti-Wash instruction to indicate how to handle the trade situation: B = CancelBothInboundOrderAndOpposite RestingOrder I = CancelInboundOrder O = CancelOppositeRestingOrder Note: This field is not provided if the AntiWashId field is empty. Note: This field must be provided if the AntiWashId field is not empty.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AntiWashInstruction {

    /**
     * Cancel Both Inbound Order And Opposite Resting Order
     */
    CANCEL_BOTH_INBOUND_ORDER_AND_OPPOSITE_RESTING_ORDER('B'),

    /**
     * Cancel Inbound Order
     */
    CANCEL_INBOUND_ORDER('I'),

    /**
     * Cancel Opposite Resting Order
     */
    CANCEL_OPPOSITE_RESTING_ORDER('O');

    private static final AntiWashInstruction[] BY_WIRE = new AntiWashInstruction[256];

    static {
        for (AntiWashInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AntiWashInstruction(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static AntiWashInstruction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
