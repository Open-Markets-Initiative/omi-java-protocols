package omi.flyweights.tmx.mx.solaorderentry.sail.v1_21.enums;

/**
 * Indicates the new status of the group. For message type NG, it contains one of the following values: • C = Consultation Start • E = No Cancel Period • P = Pre-opening • O = Opening • S = Continuous Trading Session • F = Consultation End • N = MOD Intervention • M = Mini-Batch • B = Post-Session • I = Prohibited • Z = Interrupted
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum GroupState {

    /**
     * Consultation Start
     */
    CONSULTATION_START('C'),

    /**
     * No Cancel Period
     */
    NO_CANCEL_PERIOD('E'),

    /**
     * Pre Opening
     */
    PRE_OPENING('P'),

    /**
     * Opening
     */
    OPENING('O'),

    /**
     * Continuous Trading Session
     */
    CONTINUOUS_TRADING_SESSION('S'),

    /**
     * Consultation End
     */
    CONSULTATION_END('F'),

    /**
     * Mod Intervention
     */
    MOD_INTERVENTION('N'),

    /**
     * Mini Batch
     */
    MINI_BATCH('M'),

    /**
     * Post Session
     */
    POST_SESSION('B'),

    /**
     * Prohibited
     */
    PROHIBITED('I'),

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
