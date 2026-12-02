package omi.flyweights.coinbase.coinbasederivatives.ordersapi.sbe.v1_3.enums;

/**
 * status
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TradingInstrumentStatus {

    /**
     * OK
     */
    OK((byte) 0),

    /**
     * TEMPORARILY_UNAVAILABLE
     */
    TEMPORARILY_UNAVAILABLE((byte) 1),

    /**
     * BACK_PRESSURED
     */
    BACK_PRESSURED((byte) 2);

    private static final TradingInstrumentStatus[] BY_WIRE = new TradingInstrumentStatus[256];

    static {
        for (TradingInstrumentStatus value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    TradingInstrumentStatus(byte wire) {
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
    public static TradingInstrumentStatus get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
