package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * ListTriggerType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListTriggerType {

    /**
     * Activated
     */
    ACTIVATED('1'),

    /**
     * PartiallyFilled
     */
    PARTIALLY_FILLED('2'),

    /**
     * Filled
     */
    FILLED('3'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~');

    private static final ListTriggerType[] BY_WIRE = new ListTriggerType[256];

    static {
        for (ListTriggerType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ListTriggerType(char wire) {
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
    public static ListTriggerType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
