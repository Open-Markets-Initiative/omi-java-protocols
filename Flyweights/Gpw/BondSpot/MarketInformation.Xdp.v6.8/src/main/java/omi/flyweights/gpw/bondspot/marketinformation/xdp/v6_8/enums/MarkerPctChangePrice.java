package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * The field contains the market of the percentage change of the instrument closing price from the current session in relation to the reference price
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MarkerPctChangePrice {

    /**
     * Increase
     */
    INCREASE('+'),

    /**
     * Decrease
     */
    DECREASE('-'),

    /**
     * No Change
     */
    NO_CHANGE(' ');

    private static final MarkerPctChangePrice[] BY_WIRE = new MarkerPctChangePrice[256];

    static {
        for (MarkerPctChangePrice value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MarkerPctChangePrice(char wire) {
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
    public static MarkerPctChangePrice get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
