package omi.flyweights.cme.brokertec.ilink3.sbe.v8_7.enums;

/**
 * If provided then only orders of this type will be cancelled. If absent then all order types will be cancelled
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MassActionOrdTyp {

    /**
     * Limit
     */
    LIMIT('2'),

    /**
     * Stop Limit
     */
    STOP_LIMIT('4');

    private static final MassActionOrdTyp[] BY_WIRE = new MassActionOrdTyp[256];

    static {
        for (MassActionOrdTyp value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MassActionOrdTyp(char wire) {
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
    public static MassActionOrdTyp get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
