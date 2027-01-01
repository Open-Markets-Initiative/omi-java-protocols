package omi.flyweights.finra.trace.btds144a.dfi.v2_1.enums;

/**
 * Control message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ControlMessageType {

    /**
     * Signifies the beginning of each operational cycle
     */
    START_OF_DAY_MESSAGE('I'),

    /**
     * Signifies the end of each operational cycle
     */
    END_OF_DAY_MESSAGE('J'),

    /**
     * Signifies the opening of the market session
     */
    MARKET_SESSION_OPEN_MESSAGE('O'),

    /**
     * Signifies the closing of the market session
     */
    MARKET_SESSION_CLOSE_MESSAGE('C'),

    /**
     * Signifies the end of the trade reporting session
     */
    END_OF_TRADE_REPORTING_MESSAGE('X'),

    /**
     * Signifies that no further transmissions will be sent for the day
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
