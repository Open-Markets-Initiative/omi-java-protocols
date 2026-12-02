package omi.flyweights.cboe.edgxequities.binaryorderentry.boe.v2_4_57.enums;

/**
 * Defines the TimeInForce values.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Day (Default) (Early Trading Session until end of Regular Session)
     */
    DAY('0'),

    /**
     * GTC (allowed, but treated as Day)
     */
    GTC('1'),

    /**
     * At the Open (BZX only and Cboe listed securities only)
     */
    AT_THE_OPEN('2'),

    /**
     * IOC (Portion not filled immediately is cancelled)
     */
    IOC('3'),

    /**
     * FOK (an IOC where the entire size must be filled, else the order will be cancelled back)
     */
    FOK('4'),

    /**
     * GTX (Early Trading Session until end of Post-Market Session)
     */
    GTX('5'),

    /**
     * GTD (Early Trading Session; expires at earlier of ExpireTime or end of Post-Market Session)
     */
    GTD('6'),

    /**
     * At the Close (BZX only and applicable to Cboe Listed securities and Cboe Market Close symbols
     */
    AT_THE_CLOSE('7'),

    /**
     * PRE (Pre-Market Trading Session until end of Regular Session)
     */
    PRE('E'),

    /**
     * RTP (Regular Hours and Post-Market Session)(effective 10/09/26)
     */
    RTP('P'),

    /**
     * RHO (Regular Hours/Session Only)
     */
    RHO('R'),

    /**
     * PTD (Pre-Market Trading Session; expires at earlier of specified ExpireTime or end of Post-Market Session)
     */
    PTD('T'),

    /**
     * PTX (Pre-Market Trading Session until end of Post-Market Session)
     */
    PTX('X');

    private static final TimeInForce[] BY_WIRE = new TimeInForce[256];

    static {
        for (TimeInForce value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TimeInForce(char wire) {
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
    public static TimeInForce get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
