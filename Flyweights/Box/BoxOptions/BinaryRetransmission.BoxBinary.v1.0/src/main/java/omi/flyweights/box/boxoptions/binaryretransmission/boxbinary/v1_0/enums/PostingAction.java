package omi.flyweights.box.boxoptions.binaryretransmission.boxbinary.v1_0.enums;

/**
 * Posting Action
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum PostingAction {

    /**
     * No Restriction
     */
    NO_RESTRICTION((short) 0),

    /**
     * Closing Only Orders
     */
    CLOSING_ONLY_ORDERS((short) 1);

    private static final PostingAction[] BY_WIRE = new PostingAction[256];

    static {
        for (PostingAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    PostingAction(short wire) {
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
    public static PostingAction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
