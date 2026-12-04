package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_8.enums;

/**
 * End-of-file symbol.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum IsEof {

    /**
     * No
     */
    NO((short) 0),

    /**
     * End Of File
     */
    END_OF_FILE((short) 1);

    private static final IsEof[] BY_WIRE = new IsEof[256];

    static {
        for (IsEof value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    IsEof(short wire) {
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
    public static IsEof get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
