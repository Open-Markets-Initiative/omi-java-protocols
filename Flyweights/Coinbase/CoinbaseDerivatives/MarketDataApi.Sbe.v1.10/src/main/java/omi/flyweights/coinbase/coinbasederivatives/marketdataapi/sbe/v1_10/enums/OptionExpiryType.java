package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.enums;

/**
 * optionExpiryType
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum OptionExpiryType {

    /**
     * WEEKLY
     */
    WEEKLY((byte) 0),

    /**
     * MONTHLY
     */
    MONTHLY((byte) 1);

    private static final OptionExpiryType[] BY_WIRE = new OptionExpiryType[256];

    static {
        for (OptionExpiryType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final byte wire;

    OptionExpiryType(byte wire) {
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
    public static OptionExpiryType get(byte wire) {
        return BY_WIRE[wire & 0xFF];
    }
}
