package omi.flyweights.nasdaq.nomoptions.cti.itch.v3_0.enums;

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
     * OTTO Order
     */
    OTTO_ORDER('T'),

    /**
     * OTTO Sweep (NOM only)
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
     * Block Order
     */
    BLOCK_ORDER('P'),

    /**
     * Block Response
     */
    BLOCK_RESPONSE('X'),

    /**
     * PIXL/PRISM/PIM Primary Order
     */
    PIM_PRIMARY_ORDER('G'),

    /**
     * PIXL/PRISM/PIM Contra Order
     */
    PIM_CONTRA_ORDER('H'),

    /**
     * PIXL/PRISM/PIM Response Order
     */
    PIM_RESPONSE_ORDER('I'),

    /**
     * PIXL/PRISM/PIM Response SQF Sweep
     */
    PIM_RESPONSE_SQF_SWEEP('J'),

    /**
     * FBMS Floor Trade
     */
    FBMS_FLOOR_TRADE('B'),

    /**
     * QCC Primary
     */
    QCC_PRIMARY('K'),

    /**
     * QCC Contra
     */
    QCC_CONTRA('L'),

    /**
     * Solicitation Primary Order
     */
    SOLICITATION_PRIMARY_ORDER('M'),

    /**
     * Solicitation Contra Order
     */
    SOLICITATION_CONTRA_ORDER('N'),

    /**
     * Solicitation Response Order
     */
    SOLICITATION_RESPONSE_ORDER('U'),

    /**
     * Solicitation Response SQF Sweep
     */
    SOLICITATION_RESPONSE_SQF_SWEEP('V'),

    /**
     * Facilitation Primary Order
     */
    FACILITATION_PRIMARY_ORDER('F'),

    /**
     * Facilitation Contra Order
     */
    FACILITATION_CONTRA_ORDER('A'),

    /**
     * Facilitation Response Order
     */
    FACILITATION_RESPONSE_ORDER('D'),

    /**
     * Facilitation Response SQF Sweep
     */
    FACILITATION_RESPONSE_SQF_SWEEP('Y'),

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
