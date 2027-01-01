package omi.flyweights.eurex.t7.xti.fbe.v11_0.enums;

/**
 * Defines the ValueCheckTypeValue values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ValueCheckTypeValue {

    /**
     * Do not check
     */
    DO_NOT_CHECK((short) 0),

    /**
     * Check
     */
    CHECK((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final ValueCheckTypeValue[] BY_WIRE = new ValueCheckTypeValue[256];

    static {
        for (ValueCheckTypeValue value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    ValueCheckTypeValue(short wire) {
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
    public static ValueCheckTypeValue get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
