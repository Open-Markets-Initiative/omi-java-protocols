package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * This alphanumeric field indicates the current status for the Market Participant position for the issue
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarketParticipantStatus {

    /**
     * Active
     */
    ACTIVE('A'),

    /**
     * Deleted
     */
    DELETED('D'),

    /**
     * Excused
     */
    EXCUSED('E'),

    /**
     * Withdrawn
     */
    WITHDRAWN('W'),

    /**
     * Suspended
     */
    SUSPENDED('S');

    private static final MarketParticipantStatus[] BY_WIRE = new MarketParticipantStatus[256];

    static {
        for (MarketParticipantStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarketParticipantStatus(char wire) {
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
    public static MarketParticipantStatus get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
