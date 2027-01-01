package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * TriggerType
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerType {

    /**
     * PriceMovement
     */
    PRICE_MOVEMENT('4'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~'),

    /**
     * TriggerType
     */
    NO_VALUE('0');

    private static final TriggerType[] BY_WIRE = new TriggerType[256];

    static {
        for (TriggerType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TriggerType(char wire) {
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
    public static TriggerType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
