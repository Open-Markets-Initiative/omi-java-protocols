package omi.flyweights.finra.finraotc.bbds.dfi.v2018_1a.enums;

/**
 * Control message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ControlMessageType {

    /**
     * The Start of Day control message signifies the beginning of each operational cycle for TDDS processing
     */
    START_OF_DAY_MESSAGE('I'),

    /**
     * The End of Day control message signals the end of active message dissemination for the TDDS operational cycle
     */
    END_OF_DAY_MESSAGE('J'),

    /**
     * The Market Session Open Control Message signifies the opening of FINRA’s market systems for the session indicated in the Message Header
     */
    MARKET_SESSION_OPEN_MESSAGE('O'),

    /**
     * The Session Close Control Message signals the closing of FINRA’s market systems for the session indicated in the Message Header
     */
    MARKET_SESSION_CLOSE_MESSAGE('C'),

    /**
     * This message signals that no further retransmission requests will be honored. The End of Retransmission Requests message will be sent three times, at one-minute intervals
     */
    END_OF_RETRANSMISSION_REQUESTS_MESSAGE('K'),

    /**
     * The End of Transmissions Message signals that there will be no further transmissions of data sent through the TDDS line.
     */
    END_OF_TRANSMISSIONS_MESSAGE('Z'),

    /**
     * The Line Integrity Control Message will be transmitted at approximately one-minute intervals to verify the operational integrity of the TDDS message transmission, and will be intermixed with other messages
     */
    LINE_INTEGRITY_MESSAGE('T'),

    /**
     * The Sequence Number Reset Message forces the resetting of the Sequence Number. The Sequence Number will either be reset to zero or to a number greater than the last number previously transmitted
     */
    SEQUENCE_NUMBER_RESET_MESSAGE('L'),

    /**
     * The End of Trade Reporting Control Message signals that the ORF system is closed for market participant trade transactions
     */
    END_OF_TRADE_REPORTING_MESSAGE('X');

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
