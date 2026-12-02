package omi.flyweights.siac.opra.output.obi.v4_0.enums;

/**
 * Control Message Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ControlMessageType {

    /**
     * Start of Day
     */
    START_OF_DAY('C'),

    /**
     * Start of Summary
     */
    START_OF_SUMMARY('E'),

    /**
     * End of Summary
     */
    END_OF_SUMMARY('F'),

    /**
     * End of Day
     */
    END_OF_DAY('J'),

    /**
     * Reset Block Sequence Number
     */
    RESET_BLOCK_SEQUENCE_NUMBER('K'),

    /**
     * Start of Open Interest
     */
    START_OF_OPEN_INTEREST('L'),

    /**
     * End of Open Interest
     */
    END_OF_OPEN_INTEREST('M'),

    /**
     * Line Integrity
     */
    LINE_INTEGRITY('N'),

    /**
     * Disaster Recovery Data Center Activation
     */
    DISASTER_RECOVERY_DATA_CENTER_ACTIVATION('P'),

    /**
     * Start of Test Cycle
     */
    START_OF_TEST_CYCLE('A'),

    /**
     * End of Test Cycle
     */
    END_OF_TEST_CYCLE('B'),

    /**
     * Good Morning
     */
    GOOD_MORNING('D'),

    /**
     * Early Market Close
     */
    EARLY_MARKET_CLOSE('G'),

    /**
     * End of Transaction Reporting
     */
    END_OF_TRANSACTION_REPORTING('H'),

    /**
     * Good Night
     */
    GOOD_NIGHT('I');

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
