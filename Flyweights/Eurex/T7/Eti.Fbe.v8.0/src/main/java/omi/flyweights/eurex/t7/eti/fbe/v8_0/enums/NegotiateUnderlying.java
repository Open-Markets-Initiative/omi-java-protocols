package omi.flyweights.eurex.t7.eti.fbe.v8_0.enums;

/**
 * Defines the NegotiateUnderlying values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum NegotiateUnderlying {

    /**
     * No
     */
    NO((short) 0),

    /**
     * Yes
     */
    YES((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final NegotiateUnderlying[] BY_WIRE = new NegotiateUnderlying[256];

    static {
        for (NegotiateUnderlying value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    NegotiateUnderlying(short wire) {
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
    public static NegotiateUnderlying get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
