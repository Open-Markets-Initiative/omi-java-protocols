package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * TriggerAction
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerAction {

    /**
     * Activate
     */
    ACTIVATE('1'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~'),

    /**
     * TriggerAction
     */
    NO_VALUE('0');

    private static final TriggerAction[] BY_WIRE = new TriggerAction[256];

    static {
        for (TriggerAction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TriggerAction(char wire) {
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
    public static TriggerAction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
