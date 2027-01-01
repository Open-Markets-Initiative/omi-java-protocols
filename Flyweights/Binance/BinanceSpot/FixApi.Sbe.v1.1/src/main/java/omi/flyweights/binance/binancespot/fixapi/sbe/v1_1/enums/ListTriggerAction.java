package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * ListTriggerAction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ListTriggerAction {

    /**
     * Release
     */
    RELEASE('1'),

    /**
     * Cancel
     */
    CANCEL('2'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~');

    private static final ListTriggerAction[] BY_WIRE = new ListTriggerAction[256];

    static {
        for (ListTriggerAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ListTriggerAction(char wire) {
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
    public static ListTriggerAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
