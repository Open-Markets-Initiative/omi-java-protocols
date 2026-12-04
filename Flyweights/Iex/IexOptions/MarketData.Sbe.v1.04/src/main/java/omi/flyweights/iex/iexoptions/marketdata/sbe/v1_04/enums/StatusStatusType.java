package omi.flyweights.iex.iexoptions.marketdata.sbe.v1_04.enums;

/**
 * status
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum StatusStatusType {

    /**
     * RegularTrading
     */
    REGULAR_TRADING((byte) 0),

    /**
     * TradingHalted
     */
    TRADING_HALTED((byte) 1);

    private static final StatusStatusType[] BY_WIRE = new StatusStatusType[256];

    static {
        for (StatusStatusType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    StatusStatusType(byte wire) {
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
    public static StatusStatusType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
