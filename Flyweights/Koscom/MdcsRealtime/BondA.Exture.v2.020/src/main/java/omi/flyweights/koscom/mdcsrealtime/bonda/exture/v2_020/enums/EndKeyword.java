package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_020.enums;

/**
 * A keyword indicating the end of a message. (%HFF)
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EndKeyword {

    /**
     * End Of Message
     */
    END_OF_MESSAGE((short) 255);

    private static final EndKeyword[] BY_WIRE = new EndKeyword[256];

    static {
        for (EndKeyword value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EndKeyword(short wire) {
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
    public static EndKeyword get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
