package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * message separator
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum MessageSeparator {

    /**
     * Ends a message that is not the last message in the block
     */
    UNIT_SEPARATOR((short) 31),

    /**
     * Ends the last message in the block
     */
    END_OF_TEXT((short) 3);

    private static final MessageSeparator[] BY_WIRE = new MessageSeparator[256];

    static {
        for (MessageSeparator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    MessageSeparator(short wire) {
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
    public static MessageSeparator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
