package omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_a.enums;

/**
 * Order instruction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OrderInstruction {

    /**
     * Regular
     */
    REGULAR('R'),

    /**
     * Iso
     */
    ISO('S'),

    /**
     * Post Only
     */
    POST_ONLY('P');

    private static final OrderInstruction[] BY_WIRE = new OrderInstruction[256];

    static {
        for (OrderInstruction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OrderInstruction(char wire) {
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
    public static OrderInstruction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
