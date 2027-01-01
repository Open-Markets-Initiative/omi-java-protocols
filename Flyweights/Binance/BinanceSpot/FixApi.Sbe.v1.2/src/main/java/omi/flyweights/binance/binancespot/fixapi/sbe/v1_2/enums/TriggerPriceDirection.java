package omi.flyweights.binance.binancespot.fixapi.sbe.v1_2.enums;

/**
 * TriggerPriceDirection
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TriggerPriceDirection {

    /**
     * Up
     */
    UP('U'),

    /**
     * Down
     */
    DOWN('D'),

    /**
     * NonRepresentable
     */
    NON_REPRESENTABLE('~'),

    /**
     * TriggerPriceDirection
     */
    NO_VALUE('0');

    private static final TriggerPriceDirection[] BY_WIRE = new TriggerPriceDirection[256];

    static {
        for (TriggerPriceDirection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TriggerPriceDirection(char wire) {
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
    public static TriggerPriceDirection get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
