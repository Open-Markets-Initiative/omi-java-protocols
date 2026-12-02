package omi.flyweights.eurex.t7.eti.fbe.v12_1.enums;

/**
 * Defines the T7EntryServiceStatus values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum T7EntryServiceStatus {

    /**
     * Unavailable
     */
    UNAVAILABLE((short) 0),

    /**
     * Available
     */
    AVAILABLE((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final T7EntryServiceStatus[] BY_WIRE = new T7EntryServiceStatus[256];

    static {
        for (T7EntryServiceStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    T7EntryServiceStatus(short wire) {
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
    public static T7EntryServiceStatus get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
