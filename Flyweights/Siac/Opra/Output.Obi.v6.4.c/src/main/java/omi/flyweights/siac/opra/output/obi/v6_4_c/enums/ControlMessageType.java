package omi.flyweights.siac.opra.output.obi.v6_4_c.enums;

/**
 * Control message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ControlMessageType {

    /**
     * Start Of Day
     */
    START_OF_DAY('C'),

    /**
     * Start Of Summary
     */
    START_OF_SUMMARY('E'),

    /**
     * End Of Summary
     */
    END_OF_SUMMARY('F'),

    /**
     * End Of Day
     */
    END_OF_DAY('J'),

    /**
     * Reset Block Sequence Number
     */
    RESET_BLOCK_SEQUENCE_NUMBER('K'),

    /**
     * Start Of Open Interest
     */
    START_OF_OPEN_INTEREST('L'),

    /**
     * End Of Open Interest
     */
    END_OF_OPEN_INTEREST('M'),

    /**
     * Line Integrity
     */
    LINE_INTEGRITY('N'),

    /**
     * Disaster Recovery Data Center Activation
     */
    DISASTER_RECOVERY_DATA_CENTER_ACTIVATION('P');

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
