package omi.flyweights.ice.icefutures.mdf.impact.v1_1_51.enums;

/**
 * Event Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum EventType {

    /**
     * Implication Disabled For The Market
     */
    IMPLICATION_DISABLED_FOR_THE_MARKET('A'),

    /**
     * TRF Market Update
     */
    TRF_MARKET_UPDATE('B'),

    /**
     * TPL Hold Exit
     */
    TPL_HOLD_EXIT('C');

    private static final EventType[] BY_WIRE = new EventType[256];

    static {
        for (EventType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    EventType(char wire) {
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
    public static EventType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
