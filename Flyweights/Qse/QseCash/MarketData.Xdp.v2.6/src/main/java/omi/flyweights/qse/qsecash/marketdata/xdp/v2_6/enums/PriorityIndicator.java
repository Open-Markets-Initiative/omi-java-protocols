package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * Urgency of the mail, valid values: ‘O’ - Urgent message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriorityIndicator {

    /**
     * Urgent Message
     */
    URGENT_MESSAGE('O'),

    /**
     * Non Urgent Message
     */
    NON_URGENT_MESSAGE('N');

    private static final PriorityIndicator[] BY_WIRE = new PriorityIndicator[256];

    static {
        for (PriorityIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriorityIndicator(char wire) {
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
    public static PriorityIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
