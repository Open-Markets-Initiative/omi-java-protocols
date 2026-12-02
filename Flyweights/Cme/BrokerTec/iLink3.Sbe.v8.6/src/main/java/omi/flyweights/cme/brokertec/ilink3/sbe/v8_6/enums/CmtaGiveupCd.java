package omi.flyweights.cme.brokertec.ilink3.sbe.v8_6.enums;

/**
 * Indicates if the order is a give-up or SGX offset. Reject if greater than max length or not containing valid value.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CmtaGiveupCd {

    /**
     * Give Up
     */
    GIVE_UP('G'),

    /**
     * SGX offset
     */
    SG_XOFFSET('S');

    private static final CmtaGiveupCd[] BY_WIRE = new CmtaGiveupCd[256];

    static {
        for (CmtaGiveupCd value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CmtaGiveupCd(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static CmtaGiveupCd get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
