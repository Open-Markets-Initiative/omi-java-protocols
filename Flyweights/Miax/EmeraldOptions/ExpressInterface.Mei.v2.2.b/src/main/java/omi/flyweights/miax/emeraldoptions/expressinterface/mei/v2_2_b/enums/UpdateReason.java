package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_b.enums;

/**
 * Update Reason
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum UpdateReason {

    /**
     * New Strategy Created
     */
    NEW_STRATEGY_CREATED('N'),

    /**
     * Strategy Definition Updated
     */
    STRATEGY_DEFINITION_UPDATED('U'),

    /**
     * Downgraded For Older Version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*');

    private static final UpdateReason[] BY_WIRE = new UpdateReason[256];

    static {
        for (UpdateReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    UpdateReason(char wire) {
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
    public static UpdateReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
