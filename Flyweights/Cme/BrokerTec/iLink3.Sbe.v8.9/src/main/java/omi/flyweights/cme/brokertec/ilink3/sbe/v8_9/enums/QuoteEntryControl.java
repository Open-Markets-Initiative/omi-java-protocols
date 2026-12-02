package omi.flyweights.cme.brokertec.ilink3.sbe.v8_9.enums;

/**
 * Optional field that allows market makers to block new entries or unblock previously set block. Value is echoed back from inbound customer request
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum QuoteEntryControl {

    /**
     * Optional field that allows market makers to block new entries or unblock previously set block. Value is echoed back from inbound customer request
     */
    NO_VALUE((short) 255),

    /**
     * False, No
     */
    FALSE((short) 0),

    /**
     * True, Yes
     */
    TRUE((short) 1);

    private static final QuoteEntryControl[] BY_WIRE = new QuoteEntryControl[256];

    static {
        for (QuoteEntryControl value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    QuoteEntryControl(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static QuoteEntryControl get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
