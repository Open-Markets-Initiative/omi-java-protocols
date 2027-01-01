package omi.flyweights.finra.trace.spds144a.dfi.v2_0.enums;

/**
 * Control message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ControlMessageType {

    /**
     * Signifies the beginning of Finra's daily operational cycle
     */
    START_OF_DAY_MESSAGE('I'),

    /**
     * Signals the end of activity for the operational cycle
     */
    END_OF_DAY_MESSAGE('J'),

    /**
     * Signifies the opening of the market for the session indicated in the message header
     */
    MARKET_SESSION_OPEN_MESSAGE('O'),

    /**
     * Signals the closing of the market for the session indicated in the message header
     */
    MARKET_SESSION_CLOSE_MESSAGE('C'),

    /**
     * Signals that no further trade reports or corrections will be sent for that market session
     */
    END_OF_TRADE_REPORTING_MESSAGE('X'),

    /**
     * Signals that there will be no further transmissions of data
     */
    END_OF_TRANSMISSIONS_MESSAGE('Z');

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
