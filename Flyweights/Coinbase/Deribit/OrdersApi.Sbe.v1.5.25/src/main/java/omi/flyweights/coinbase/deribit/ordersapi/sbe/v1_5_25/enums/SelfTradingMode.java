package omi.flyweights.coinbase.deribit.ordersapi.sbe.v1_5_25.enums;

/**
 * selfTradingMode
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum SelfTradingMode {

    /**
     * CANCEL_TAKER
     */
    CANCEL_TAKER((byte) 0),

    /**
     * CANCEL_MAKER
     */
    CANCEL_MAKER((byte) 1);

    private static final SelfTradingMode[] BY_WIRE = new SelfTradingMode[256];

    static {
        for (SelfTradingMode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    SelfTradingMode(byte wire) {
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
    public static SelfTradingMode get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
