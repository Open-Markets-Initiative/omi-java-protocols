package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * IPL/TPLHoldType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IplTplHoldType {

    /**
     * IPL/TPL Hold Start
     */
    IPL_TPL_HOLD_START('S'),

    /**
     * IPL/TPL Hold End
     */
    IPL_TPL_HOLD_END('E');

    private static final IplTplHoldType[] BY_WIRE = new IplTplHoldType[256];

    static {
        for (IplTplHoldType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IplTplHoldType(char wire) {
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
    public static IplTplHoldType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
