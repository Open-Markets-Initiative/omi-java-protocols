package omi.flyweights.nasdaq.uqdf.output.utp.v3_0_hft.enums;

/**
 * Odd Lot Attachment Type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OddLotAttachmentType {

    /**
     * No Odd Lot Price Levels Attached
     */
    NO_ODD_LOT_PRICE_LEVELS_ATTACHED('0'),

    /**
     * Short Form Odd Lot Price Levels Attached
     */
    SHORT_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED('2'),

    /**
     * Long Form Odd Lot Price Levels Attached
     */
    LONG_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED('3'),

    /**
     * Mpid Form Odd Lot Price Levels Attached
     */
    MPID_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED('5');

    private static final OddLotAttachmentType[] BY_WIRE = new OddLotAttachmentType[256];

    static {
        for (OddLotAttachmentType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OddLotAttachmentType(char wire) {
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
    public static OddLotAttachmentType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
