package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * Message priority
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessagePriority {

    /**
     * Low Priority
     */
    LOW_PRIORITY((short) 1),

    /**
     * Medium Priority
     */
    MEDIUM_PRIORITY((short) 2),

    /**
     * High Priority
     */
    HIGH_PRIORITY((short) 3),

    /**
     * Critical Priority
     */
    CRITICAL_PRIORITY((short) 4);

    private static final MessagePriority[] BY_WIRE = new MessagePriority[256];

    static {
        for (MessagePriority value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessagePriority(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static MessagePriority get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
