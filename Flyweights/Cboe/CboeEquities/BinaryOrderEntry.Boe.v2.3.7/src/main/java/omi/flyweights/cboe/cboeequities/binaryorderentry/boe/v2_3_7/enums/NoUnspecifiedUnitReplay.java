package omi.flyweights.cboe.cboeequities.binaryorderentry.boe.v2_3_7.enums;

/**
 * Echoed back from the original Login Request message.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NoUnspecifiedUnitReplay {

    /**
     * False
     */
    FALSE((short) 0),

    /**
     * True
     */
    TRUE((short) 1);

    private static final NoUnspecifiedUnitReplay[] BY_WIRE = new NoUnspecifiedUnitReplay[256];

    static {
        for (NoUnspecifiedUnitReplay value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NoUnspecifiedUnitReplay(short wire) {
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
    public static NoUnspecifiedUnitReplay get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
