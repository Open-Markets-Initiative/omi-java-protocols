package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_0_c.enums;

/**
 * Time in Force
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TimeInForce {

    /**
     * Immediate or Cancel
     */
    IOC('I'),

    /**
     * Day
     */
    DAY('D'),

    /**
     * Fill or Kill
     */
    FOK('F'),

    /**
     * Good ‘til Cancel
     */
    GTC('C'),

    /**
     * Good ‘til Date
     */
    GTD('X');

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
