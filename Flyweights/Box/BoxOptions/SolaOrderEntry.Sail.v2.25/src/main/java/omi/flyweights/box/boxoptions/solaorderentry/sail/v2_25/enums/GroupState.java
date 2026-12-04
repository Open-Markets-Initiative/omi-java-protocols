package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums;

/**
 * This parameter indicates the new status of the group. For message type NG, it contains one of the following values: B: Post session C: Consultation Start F: Consultation End I: Prohibited M: Mini-batch N: Market Operation Center Intervention O: Opening P: Pre-opening S: Continuous Trading Session Z: Interrupted
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GroupState {

    /**
     * Post Session
     */
    POST_SESSION('B'),

    /**
     * Consultation Start
     */
    CONSULTATION_START('C'),

    /**
     * Consultation End
     */
    CONSULTATION_END('F'),

    /**
     * Prohibited
     */
    PROHIBITED('I'),

    /**
     * Mini Batch
     */
    MINI_BATCH('M'),

    /**
     * Market Operation Center Intervention
     */
    MARKET_OPERATION_CENTER_INTERVENTION('N'),

    /**
     * Opening
     */
    OPENING('O'),

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Continuous Trading Session
     */
    CONTINUOUS_TRADING_SESSION('S'),

    /**
     * Interrupted
     */
    INTERRUPTED('Z');

    private static final GroupState[] BY_WIRE = new GroupState[256];

    static {
        for (GroupState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    GroupState(char wire) {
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
    public static GroupState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
