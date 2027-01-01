package omi.flyweights.siac.cqs.output.cta.v1_91.enums;

/**
 * Control message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ControlMessageType {

    /**
     * Start Of Day Message
     */
    START_OF_DAY_MESSAGE('A'),

    /**
     * Finra Close Message
     */
    FINRA_CLOSE_MESSAGE('C'),

    /**
     * Reset Block Sequence Number Message
     */
    RESET_BLOCK_SEQUENCE_NUMBER_MESSAGE('L'),

    /**
     * Start Of Test Cycle Message
     */
    START_OF_TEST_CYCLE_MESSAGE('M'),

    /**
     * End Of Test Cycle Message
     */
    END_OF_TEST_CYCLE_MESSAGE('N'),

    /**
     * Finra Open Message
     */
    FINRA_OPEN_MESSAGE('O'),

    /**
     * Disaster Recovery Data Center Activation Message
     */
    DISASTER_RECOVERY_DATA_CENTER_ACTIVATION_MESSAGE('P'),

    /**
     * Line Integrity Message
     */
    LINE_INTEGRITY_MESSAGE('T'),

    /**
     * End Of Day Message
     */
    END_OF_DAY_MESSAGE('Z');

    private static final ControlMessageType[] BY_WIRE = new ControlMessageType[256];

    static {
        for (ControlMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ControlMessageType(char wire) {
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
    public static ControlMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
