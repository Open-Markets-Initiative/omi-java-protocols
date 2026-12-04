package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Configures the Risk Netting Options: ‘ ’ = Netting is disabled T = Cancel post Trader-Team level netting N = Netting is enabled P = Cancel post Firm level netting
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TeamLevelRiskOption {

    /**
     * Netting Is Disabled
     */
    NETTING_IS_DISABLED(' '),

    /**
     * Cancel Post Trader Team Level Netting
     */
    CANCEL_POST_TRADER_TEAM_LEVEL_NETTING('T'),

    /**
     * Netting Is Enabled
     */
    NETTING_IS_ENABLED('N'),

    /**
     * Cancel Post Firm Level Netting
     */
    CANCEL_POST_FIRM_LEVEL_NETTING('P');

    private static final TeamLevelRiskOption[] BY_WIRE = new TeamLevelRiskOption[256];

    static {
        for (TeamLevelRiskOption value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TeamLevelRiskOption(char wire) {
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
    public static TeamLevelRiskOption get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
