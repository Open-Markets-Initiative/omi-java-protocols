package omi.flyweights.nyse.arcaoptions.binarygateway.pillarstream.v3_27.enums;

/**
 * BustCorrectIndicator enum
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum BustCorrectIndicator {

    /**
     * Trade Bust
     */
    TRADE_BUST((short) 0),

    /**
     * Trade Correction
     */
    TRADE_CORRECTION((short) 1);

    private static final BustCorrectIndicator[] BY_WIRE = new BustCorrectIndicator[256];

    static {
        for (BustCorrectIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    BustCorrectIndicator(short wire) {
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
    public static BustCorrectIndicator get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
