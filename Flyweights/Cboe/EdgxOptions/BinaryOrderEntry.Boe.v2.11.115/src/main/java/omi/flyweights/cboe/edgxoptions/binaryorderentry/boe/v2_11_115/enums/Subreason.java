package omi.flyweights.cboe.edgxoptions.binaryorderentry.boe.v2_11_115.enums;

/**
 * Defines the Subreason values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Subreason {

    /**
     * Purge/mass cancel EFID level by user
     */
    PURGEMASS_CANCEL_EFID_LEVEL_BY_USER('A'),

    /**
     * Purge/mass cancel Symbol level by user
     */
    PURGEMASS_CANCEL_SYMBOL_LEVEL_BY_USER('B'),

    /**
     * Purge/mass cancel Custom Group ID level by user
     */
    PURGEMASS_CANCEL_CUSTOM_GROUP_ID_LEVEL_BY_USER('C'),

    /**
     * EFID level lockout by Cboe Trade Desk admin
     */
    EFID_LEVEL_LOCKOUT_BY_CBOE_TRADE_DESK_ADMIN('E'),

    /**
     * Firm disconnect
     */
    FIRM_DISCONNECT('J'),

    /**
     * ME disconnect
     */
    ME_DISCONNECT('K'),

    /**
     * Unregistered MM Account
     */
    UNREGISTERED_MM_ACCOUNT('L'),

    /**
     * Minimum size requirement not met
     */
    MINIMUM_SIZE_REQUIREMENT_NOT_MET('S'),

    /**
     * Cboe Trade Desk admin
     */
    CBOE_TRADE_DESK_ADMIN('T'),

    /**
     * Risk management EFID level by rule
     */
    RISK_MANAGEMENT_EFID_LEVEL_BY_RULE('f'),

    /**
     * Risk management Symbol level by rule
     */
    RISK_MANAGEMENT_SYMBOL_LEVEL_BY_RULE('s'),

    /**
     * Risk management EFID Group level by rule
     */
    RISK_MANAGEMENT_EFID_GROUP_LEVEL_BY_RULE('+');

    private static final Subreason[] BY_WIRE = new Subreason[256];

    static {
        for (Subreason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Subreason(char wire) {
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
    public static Subreason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
