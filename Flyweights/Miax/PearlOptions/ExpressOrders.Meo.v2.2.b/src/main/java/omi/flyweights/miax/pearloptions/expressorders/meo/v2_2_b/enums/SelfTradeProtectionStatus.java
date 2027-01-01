package omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_b.enums;

/**
 * Self-trade protection status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum SelfTradeProtectionStatus {

    /**
     * Settings Applied Successfully
     */
    SETTINGS_APPLIED_SUCCESSFULLY(' '),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M'),

    /**
     * Invalid For Mm Mpid
     */
    INVALID_FOR_MM_MPID('E'),

    /**
     * Invalid Action
     */
    INVALID_ACTION('A'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final SelfTradeProtectionStatus[] BY_WIRE = new SelfTradeProtectionStatus[256];

    static {
        for (SelfTradeProtectionStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    SelfTradeProtectionStatus(char wire) {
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
    public static SelfTradeProtectionStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
