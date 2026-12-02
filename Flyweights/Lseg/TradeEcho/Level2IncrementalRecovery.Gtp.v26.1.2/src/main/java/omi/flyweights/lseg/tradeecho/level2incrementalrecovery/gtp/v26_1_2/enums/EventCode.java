package omi.flyweights.lseg.tradeecho.level2incrementalrecovery.gtp.v26_1_2.enums;

/**
 * Session transition event.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventCode {

    /**
     * Start Of Day
     */
    START_OF_DAY('O'),

    /**
     * Start Of Open
     */
    START_OF_OPEN('T'),

    /**
     * Start Of Pre Close
     */
    START_OF_PRE_CLOSE('P'),

    /**
     * End Of Day
     */
    END_OF_DAY('C');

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
