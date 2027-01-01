package omi.flyweights.koscom.mdcsrealtime.bonda.exture.v2_021.enums;

/**
 * Record Process Category D:delete I:Insert O:old U:update
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RecordProcessCategory {

    /**
     * Delete
     */
    DELETE('D'),

    /**
     * Insert
     */
    INSERT('I'),

    /**
     * Old
     */
    OLD('O'),

    /**
     * Update
     */
    UPDATE('U');

    private static final RecordProcessCategory[] BY_WIRE = new RecordProcessCategory[256];

    static {
        for (RecordProcessCategory value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RecordProcessCategory(char wire) {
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
    public static RecordProcessCategory get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
