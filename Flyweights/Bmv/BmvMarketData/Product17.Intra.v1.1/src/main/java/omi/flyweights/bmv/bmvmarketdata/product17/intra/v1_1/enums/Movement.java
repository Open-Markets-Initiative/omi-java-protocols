package omi.flyweights.bmv.bmvmarketdata.product17.intra.v1_1.enums;

/**
 * A-Registry operation U-Operation authorization C-Placement operation B-Delete operation
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Movement {

    /**
     * Registry Operation
     */
    REGISTRY_OPERATION('A'),

    /**
     * Operation Authorization
     */
    OPERATION_AUTHORIZATION('U'),

    /**
     * Placement Operation
     */
    PLACEMENT_OPERATION('C'),

    /**
     * Delete Operation
     */
    DELETE_OPERATION('B');

    private static final Movement[] BY_WIRE = new Movement[256];

    static {
        for (Movement value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Movement(char wire) {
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
    public static Movement get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
