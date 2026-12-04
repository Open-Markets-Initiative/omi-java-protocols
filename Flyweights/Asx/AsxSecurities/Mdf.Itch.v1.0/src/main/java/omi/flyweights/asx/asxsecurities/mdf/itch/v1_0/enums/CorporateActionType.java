package omi.flyweights.asx.asxsecurities.mdf.itch.v1_0.enums;

/**
 * The type of the CA Code.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CorporateActionType {

    /**
     * Basis of Quotation
     */
    BASIS_OF_QUOTATION('B'),

    /**
     * Status Note
     */
    STATUS_NOTE('S');

    private static final CorporateActionType[] BY_WIRE = new CorporateActionType[256];

    static {
        for (CorporateActionType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CorporateActionType(char wire) {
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
    public static CorporateActionType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
