package omi.flyweights.cboe.cedxderivatives.binaryorderentry.boe.v2_18.enums;

/**
 * Additional detail for a quote cancellation. See Subreason Codes (§ 7.3, p. 177) for a list of possible subreasons.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CancelSubreason {

    /**
     * Purge/Mass Cancel Trading Firm Level by user
     */
    PURGE_MASS_CANCEL_TRADING_FIRM_LEVEL_BY_USER('A'),

    /**
     * Purge/Mass Cancel Symbol Level by user
     */
    PURGE_MASS_CANCEL_SYMBOL_LEVEL_BY_USER('B'),

    /**
     * Purge/Mass Cancel Custom Group ID Level by user
     */
    PURGE_MASS_CANCEL_CUSTOM_GROUP_ID_LEVEL_BY_USER('C'),

    /**
     * Trading Firm Level lockout by Cboe Trade Desk Admin
     */
    TRADING_FIRM_LEVEL_LOCKOUT_BY_CBOE_TRADE_DESK_ADMIN('E'),

    /**
     * Firm disconnect
     */
    FIRM_DISCONNECT('J'),

    /**
     * Matching engine disconnect
     */
    MATCHING_ENGINE_DISCONNECT('K'),

    /**
     * Cboe Trade Desk admin
     */
    CBOE_TRADE_DESK_ADMIN('T'),

    /**
     * Risk Management Trading Firm Level by rule
     */
    RISK_MANAGEMENT_TRADING_FIRM_LEVEL_BY_RULE('f'),

    /**
     * Risk Management Symbol Level by rule
     */
    RISK_MANAGEMENT_SYMBOL_LEVEL_BY_RULE('s'),

    /**
     * Risk Management Trading Firm Group Level by rule
     */
    RISK_MANAGEMENT_TRADING_FIRM_GROUP_LEVEL_BY_RULE('+'),

    /**
     * Limit order collar breach
     */
    LIMIT_ORDER_COLLAR_BREACH('l'),

    /**
     * Spike protection collar breach
     */
    SPIKE_PROTECTION_COLLAR_BREACH('p');

    private static final CancelSubreason[] BY_WIRE = new CancelSubreason[256];

    static {
        for (CancelSubreason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CancelSubreason(char wire) {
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
    public static CancelSubreason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
