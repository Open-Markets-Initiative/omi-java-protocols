package omi.flyweights.nasdaq.utp.input.utp.v4_0_a.enums;

/**
 * Odd Lot Attachment Type (2=Short form, 3=Long form, 5=ADF MPID form)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OlAttachmenType {

    /**
     * Short Form Odd Lot Price Levels Attached
     */
    SHORT_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED('2'),

    /**
     * Long Form Odd Lot Price Levels Attached
     */
    LONG_FORM_ODD_LOT_PRICE_LEVELS_ATTACHED('3'),

    /**
     * Adf Mpid Odd Lot Price Levels Attached
     */
    ADF_MPID_ODD_LOT_PRICE_LEVELS_ATTACHED('5');

    private static final OlAttachmenType[] BY_WIRE = new OlAttachmenType[256];

    static {
        for (OlAttachmenType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OlAttachmenType(char wire) {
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
    public static OlAttachmenType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
