package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * The reason for this order being restated (printed as Reason)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RestateReason {

    /**
     * Stream On
     */
    STREAM_ON('O'),

    /**
     * Stream Off
     */
    STREAM_OFF('X'),

    /**
     * Conditional order firm-up request
     */
    CONDITIONAL_ORDER_FIRM_UP_REQUEST('R');

    private static final RestateReason[] BY_WIRE = new RestateReason[256];

    static {
        for (RestateReason value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    RestateReason(char wire) {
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
    public static RestateReason get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
