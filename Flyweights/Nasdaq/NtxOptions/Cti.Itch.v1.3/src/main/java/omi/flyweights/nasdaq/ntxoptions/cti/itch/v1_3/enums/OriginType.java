package omi.flyweights.nasdaq.ntxoptions.cti.itch.v1_3.enums;

/**
 * Origin of this side of the trade
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OriginType {

    /**
     * FIX Order
     */
    FIX_ORDER('O'),

    /**
     * OTTO/QUO Order
     */
    OTTO_QUO_ORDER('T'),

    /**
     * OTTO Sweep
     */
    OTTO_SWEEP('E'),

    /**
     * SQF Quote
     */
    SQF_QUOTE('Q'),

    /**
     * SQF Sweep
     */
    SQF_SWEEP('W'),

    /**
     * PIXL/PRISM Primary FIX Order
     */
    PIXL_PRISM_PRIMARY_FIX_ORDER('G'),

    /**
     * PIXL/PRISM Contra FIX Order
     */
    PIXL_PRISM_CONTRA_FIX_ORDER('H'),

    /**
     * PIXL/PRISM Response FIX Order
     */
    PIXL_PRISM_RESPONSE_FIX_ORDER('I'),

    /**
     * PIXL/PRISM Response SQF Sweep
     */
    PIXL_PRISM_RESPONSE_SQF_SWEEP('J'),

    /**
     * Others
     */
    OTHERS(' ');

    private static final OriginType[] BY_WIRE = new OriginType[256];

    static {
        for (OriginType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OriginType(char wire) {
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
    public static OriginType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
