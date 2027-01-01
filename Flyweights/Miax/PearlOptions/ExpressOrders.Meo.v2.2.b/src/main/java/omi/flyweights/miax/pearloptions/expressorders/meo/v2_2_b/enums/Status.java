package omi.flyweights.miax.pearloptions.expressorders.meo.v2_2_b.enums;

/**
 * Status
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Status {

    /**
     * Cancel successful; Order Protection reset successful; Single Side Protection Reset Request successful
     */
    SUCCESSFUL(' '),

    /**
     * Liquidity Mass Cancel Response; the Liquidity Protection Reset Response prints A = ARM2 Underlying level protection is in effect
     */
    ALL_SPECIFIED_SLAP_CODES_ARE_ALREADY_PURGED('A'),

    /**
     * Slap Codes Are Not Provided In The Request
     */
    SLAP_CODES_ARE_NOT_PROVIDED_IN_THE_REQUEST('B'),

    /**
     * Liquidity Mass Cancel Response; Cannot reset while not in LOW in the Liquidity Protection Reset Response; Invalid Product ID in the Single Side Liquidity Protection Reset Response
     */
    CANNOT_CANCEL_WHILE_NOT_IN_LOW('C'),

    /**
     * SLAP reset while Standard/Hybrid mass-cancel is in effect in the Liquidity Protection Reset Response
     */
    SLAP_PURGE_WHILE_STANDARD_HYBRID_MASS_CANCEL_IS_ACTIVE('D'),

    /**
     * Single Side Liquidity Protection Reset Response
     */
    FEATURE_NOT_ENABLED('E'),

    /**
     * Liquidity Protection Reset Response
     */
    ARM_2_FIRM_LEVEL_PROTECTION_IS_IN_EFFECT('F'),

    /**
     * Liquidity Mass Cancel Response
     */
    MASS_CANCEL_SCOPE_CONTAINS_INVALID_VALUE('J'),

    /**
     * Unknown Mpid
     */
    UNKNOWN_MPID('M'),

    /**
     * Liquidity Mass Cancel Response
     */
    ALL_ORDERS_HAVE_ALREADY_BEEN_CANCELED('N'),

    /**
     * Liquidity Protection Reset Response; Invalid Side in the Single Side Liquidity Protection Reset Response
     */
    INVALID_SCOPE('S'),

    /**
     * Invalid Underlying
     */
    INVALID_UNDERLYING('U'),

    /**
     * Slap Feature Disabled
     */
    SLAP_FEATURE_DISABLED('X'),

    /**
     * Undefined Error
     */
    UNDEFINED_ERROR('Z'),

    /**
     * Downgraded From Older Version
     */
    DOWNGRADED_FROM_OLDER_VERSION('*');

    private static final Status[] BY_WIRE = new Status[256];

    static {
        for (Status value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Status(char wire) {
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
    public static Status get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
