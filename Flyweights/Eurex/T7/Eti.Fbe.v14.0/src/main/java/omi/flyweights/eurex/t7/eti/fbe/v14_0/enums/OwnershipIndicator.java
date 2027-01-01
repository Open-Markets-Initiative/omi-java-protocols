package omi.flyweights.eurex.t7.eti.fbe.v14_0.enums;

/**
 * Defines the OwnershipIndicator values.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum OwnershipIndicator {

    /**
     * Do not change ownership
     */
    NO_CHANGE_OF_OWNERSHIP((short) 0),

    /**
     * Change ownership to executing party (User ID)
     */
    CHANGE_TO_EXECUTING_TRADER((short) 1),

    /**
     * No Value
     */
    NO_VALUE((short) 255);

    private static final OwnershipIndicator[] BY_WIRE = new OwnershipIndicator[256];

    static {
        for (OwnershipIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    OwnershipIndicator(short wire) {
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
    public static OwnershipIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
