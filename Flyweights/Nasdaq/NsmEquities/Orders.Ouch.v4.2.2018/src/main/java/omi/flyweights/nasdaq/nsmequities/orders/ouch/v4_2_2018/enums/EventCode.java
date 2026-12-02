package omi.flyweights.nasdaq.nsmequities.orders.ouch.v4_2_2018.enums;

/**
 * See Event Codes below.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start of Day — This is always the first message each day. It indicates that NASDAQ is open and ready to start accepting orders.
     */
    START_OF_DAY__THIS_IS_ALWAYS_THE_FIRST_MESSAGE_EACH_DAY('S'),

    /**
     * End of Day — This indicates that NASDAQ is now closed and will not accept any new orders or replaces in this session. There will be no further executions during this session; however, it is still possible to receive Broken Trade Messages and Canceled Order Messages
     */
    END_OF_DAY__THIS_INDICATES_THAT_NASDAQ_IS_NOW_CLOSED_AND_WILL_NOT_ACCEPT_ANY_NEW_ORDERS_OR_REPLACES_IN_THIS_SESSION('E');

    private static final EventCode[] BY_WIRE = new EventCode[256];

    static {
        for (EventCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventCode(char wire) {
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
    public static EventCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
