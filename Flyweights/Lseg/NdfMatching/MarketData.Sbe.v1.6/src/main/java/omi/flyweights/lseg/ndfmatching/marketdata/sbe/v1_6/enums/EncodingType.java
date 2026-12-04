package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * Always Big Endian, represented by unicode char 0x5BE0
 *
 * <p>Backed by int. Values correspond to the wire integer encoding.</p>
 */
public enum EncodingType {

    /**
     * Sbe big endian (0x5BE0)
     */
    SBE_BIG_ENDIAN(23520);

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
