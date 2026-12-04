package omi.flyweights.gpw.bondspot.marketinformation.xdp.v6_8.enums;

/**
 * The ID of the originating Exchange/System of the message
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum SystemId {

    /**
     * All Non Utp Systems
     */
    ALL_NON_UTP_SYSTEMS(0x1L),

    /**
     * Utp Trading Unit 1
     */
    UTP_TRADING_UNIT_1(0xBL),

    /**
     * Utp Trading Unit 2
     */
    UTP_TRADING_UNIT_2(0xCL);

    private static final SystemId[] VALUES = values();

    private final long wire;

    SystemId(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static SystemId get(long wire) {
        for (SystemId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
