package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * ResponseMode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ResponseMode {

    /**
     * Everything
     */
    EVERYTHING((short) 1),

    /**
     * OnlyAcks
     */
    ONLY_ACKS((short) 2),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE((short) 254),

    /**
     * ResponseMode
     */
    NO_VALUE((short) 255);

    private static final ResponseMode[] BY_WIRE = new ResponseMode[256];

    static {
        for (ResponseMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ResponseMode(short wire) {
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
    public static ResponseMode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
