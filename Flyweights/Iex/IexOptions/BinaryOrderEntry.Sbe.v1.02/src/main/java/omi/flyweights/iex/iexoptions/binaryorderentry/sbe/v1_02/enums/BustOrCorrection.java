package omi.flyweights.iex.iexoptions.binaryorderentry.sbe.v1_02.enums;

/**
 * bustOrCorrection
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum BustOrCorrection {

    /**
     * TradeBust
     */
    TRADE_BUST((byte) 0),

    /**
     * TradeCorrection
     */
    TRADE_CORRECTION((byte) 1);

    private static final BustOrCorrection[] BY_WIRE = new BustOrCorrection[256];

    static {
        for (BustOrCorrection value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    BustOrCorrection(byte wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public byte wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static BustOrCorrection get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
