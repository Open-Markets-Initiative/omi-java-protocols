package omi.flyweights.b3.b3derivatives.binaryentrypoint.sbe.v8_3.enums;

/**
 * cxlRejResponseTo
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum CxlRejResponseTo {

    /**
     * NEW
     */
    NEW((short) 0),

    /**
     * CANCEL
     */
    CANCEL((short) 1),

    /**
     * REPLACE
     */
    REPLACE((short) 2);

    private static final CxlRejResponseTo[] BY_WIRE = new CxlRejResponseTo[256];

    static {
        for (CxlRejResponseTo value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    CxlRejResponseTo(short wire) {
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
    public static CxlRejResponseTo get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
