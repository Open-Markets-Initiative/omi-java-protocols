package omi.flyweights.nasdaq.phlxoptions.otto.ouch.v3_0_0.enums;

/**
 * A=New Trade, B=Trade Busted, C=Modified Trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TransType {

    /**
     * New Trade
     */
    NEW_TRADE('A'),

    /**
     * Trade Busted
     */
    TRADE_BUSTED('B'),

    /**
     * Modified Trade
     */
    MODIFIED_TRADE('C');

    private static final TransType[] BY_WIRE = new TransType[256];

    static {
        for (TransType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TransType(char wire) {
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
    public static TransType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
