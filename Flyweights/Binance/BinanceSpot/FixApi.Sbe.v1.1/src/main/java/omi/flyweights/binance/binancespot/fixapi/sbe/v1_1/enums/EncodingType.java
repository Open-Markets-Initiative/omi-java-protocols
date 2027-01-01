package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums;

/**
 * Sbe little endian encoding type: only 0xEB50 is supported
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum EncodingType {

    /**
     * Sbe 1.0 little endian (0xEB50)
     */
    SBE_LITTLE_ENDIAN(60240);

    private static final EncodingType[] VALUES = values();

    private final int wire;

    EncodingType(int wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public int wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static EncodingType get(int wire) {
        for (EncodingType value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
