package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

/**
 * Final Trade Price Restatement for a TAS or BTIC Trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LastPriceRestatement {

    /**
     * Final Trade Price For Tasbtic Trade
     */
    FINAL_TRADE_PRICE_FOR_TASBTIC_TRADE('Y'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE('N');

    private static final LastPriceRestatement[] BY_WIRE = new LastPriceRestatement[256];

    static {
        for (LastPriceRestatement value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LastPriceRestatement(char wire) {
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
    public static LastPriceRestatement get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
