package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums;

/**
 * Indicates the state of the current price.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum StateSign {

    /**
     * Ask Special Quote
     */
    ASK_SPECIAL_QUOTE('1'),

    /**
     * Bid Special Quote
     */
    BID_SPECIAL_QUOTE('2'),

    /**
     * Ask Continuous Execution Quote
     */
    ASK_CONTINUOUS_EXECUTION_QUOTE('3'),

    /**
     * Bid Continuous Execution Quote
     */
    BID_CONTINUOUS_EXECUTION_QUOTE('4'),

    /**
     * Other Than The Above
     */
    OTHER_THAN_THE_ABOVE(' ');

    private static final StateSign[] BY_WIRE = new StateSign[256];

    static {
        for (StateSign value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    StateSign(char wire) {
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
    public static StateSign get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
