package omi.flyweights.miax.onyxfutures.depthofmarketretransmission.sesm.v1_1_b.enums;

/**
 * Request or response type of this unsequenced packet
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RefreshType {

    /**
     * Last value refresh request
     */
    REFRESH_REQUEST('R'),

    /**
     * Last value refresh response
     */
    REFRESH_RESPONSE('r'),

    /**
     * Refresh of the requested message type is complete
     */
    END_OF_REQUEST('E');

    private static final RefreshType[] BY_WIRE = new RefreshType[256];

    static {
        for (RefreshType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RefreshType(char wire) {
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
    public static RefreshType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
