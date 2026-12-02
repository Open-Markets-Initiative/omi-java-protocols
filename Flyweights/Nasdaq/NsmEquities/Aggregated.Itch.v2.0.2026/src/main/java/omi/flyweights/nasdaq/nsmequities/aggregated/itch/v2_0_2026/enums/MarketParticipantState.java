package omi.flyweights.nasdaq.nsmequities.aggregated.itch.v2_0_2026.enums;

/**
 * Indicates the market participant's current registration status in the issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketParticipantState {

    /**
     * Active
     */
    ACTIVE('A'),

    /**
     * Excused/Withdrawn
     */
    EXCUSED_WITHDRAWN('E'),

    /**
     * Withdrawn
     */
    WITHDRAWN('W'),

    /**
     * Suspended
     */
    SUSPENDED('S'),

    /**
     * Deleted
     */
    DELETED('D');

    private static final MarketParticipantState[] BY_WIRE = new MarketParticipantState[256];

    static {
        for (MarketParticipantState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketParticipantState(char wire) {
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
    public static MarketParticipantState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
