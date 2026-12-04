package omi.tmx.mx.solaorderentry.sail.v1_21.enums;

import java.util.Optional;

/**
 * Configures the Risk Netting Options: ‘ ’ = Netting is disabled T = Cancel post Trader-Team level netting N = Netting is enabled P = Cancel post Firm level netting
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TeamLevelRiskOption {

    /**
     * Netting Is Disabled
     */
    NETTING_IS_DISABLED(' ', "Netting Is Disabled"),

    /**
     * Cancel Post Trader Team Level Netting
     */
    CANCEL_POST_TRADER_TEAM_LEVEL_NETTING('T', "Cancel Post Trader Team Level Netting"),

    /**
     * Netting Is Enabled
     */
    NETTING_IS_ENABLED('N', "Netting Is Enabled"),

    /**
     * Cancel Post Firm Level Netting
     */
    CANCEL_POST_FIRM_LEVEL_NETTING('P', "Cancel Post Firm Level Netting");

    private final char wire;

    private final String description;

    TeamLevelRiskOption(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<TeamLevelRiskOption> fromWire(char wire) {
        return switch (wire) {
            case ' ' -> Optional.of(NETTING_IS_DISABLED);
            case 'T' -> Optional.of(CANCEL_POST_TRADER_TEAM_LEVEL_NETTING);
            case 'N' -> Optional.of(NETTING_IS_ENABLED);
            case 'P' -> Optional.of(CANCEL_POST_FIRM_LEVEL_NETTING);
            default -> Optional.empty();
        };
    }
}
