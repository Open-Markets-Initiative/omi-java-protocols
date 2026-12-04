package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums;

/**
 * Bulletin request No, of which only the file request, value 0, is currently allowed.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum BulletinReqId {

    /**
     * File Request
     */
    FILE_REQUEST(0x0L);

    private static final BulletinReqId[] VALUES = values();

    private final long wire;

    BulletinReqId(long wire) {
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
    public static BulletinReqId get(long wire) {
        for (BulletinReqId value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
