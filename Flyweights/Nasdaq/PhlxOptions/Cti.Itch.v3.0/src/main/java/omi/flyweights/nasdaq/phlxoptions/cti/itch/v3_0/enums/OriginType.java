package omi.flyweights.nasdaq.phlxoptions.cti.itch.v3_0.enums;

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
     * FIX Complex Order
     */
    FIX_COMPLEX_ORDER('C'),

    /**
     * OTTO Order
     */
    OTTO_ORDER('T'),

    /**
     * OTTO Complex Order
     */
    OTTO_COMPLEX_ORDER('Z'),

    /**
     * SQF Quote
     */
    SQF_QUOTE('Q'),

    /**
     * SQF Sweep
     */
    SQF_SWEEP('W'),

    /**
     * SQF Complex Sweep
     */
    SQF_COMPLEX_SWEEP('S'),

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
     * PIXL/PIM Primary Complex Order
     */
    PIM_PRIMARY_COMPLEX_ORDER('g'),

    /**
     * PIXL/PIM Contra Complex Order
     */
    PIM_CONTRA_COMPLEX_ORDER('h'),

    /**
     * PIXL/PIM Response Complex Order
     */
    PIM_RESPONSE_COMPLEX_ORDER('i'),

    /**
     * PIXL/PIM Response SQF Complex Sweep
     */
    PIM_RESPONSE_SQF_COMPLEX_SWEEP('j'),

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
     * Solicitation Primary Complex Order
     */
    SOLICITATION_PRIMARY_COMPLEX_ORDER('m'),

    /**
     * Solicitation Contra Complex Order
     */
    SOLICITATION_CONTRA_COMPLEX_ORDER('n'),

    /**
     * Solicitation Response Complex Order
     */
    SOLICITATION_RESPONSE_COMPLEX_ORDER('u'),

    /**
     * Solicitation Response SQF Complex Sweep
     */
    SOLICITATION_RESPONSE_SQF_COMPLEX_SWEEP('v'),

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
     * Facilitation Primary Complex Order
     */
    FACILITATION_PRIMARY_COMPLEX_ORDER('f'),

    /**
     * Facilitation Contra Complex Order
     */
    FACILITATION_CONTRA_COMPLEX_ORDER('a'),

    /**
     * Facilitation Response Complex Order
     */
    FACILITATION_RESPONSE_COMPLEX_ORDER('d'),

    /**
     * Facilitation Response SQF Complex Sweep
     */
    FACILITATION_RESPONSE_SQF_COMPLEX_SWEEP('y'),

    /**
     * Others
     */
    OTHERS(' '),

    /**
     * Simple Flex Initiator
     */
    SIMPLE_FLEX_INITIATOR('0'),

    /**
     * Simple Flex Response Order
     */
    SIMPLE_FLEX_RESPONSE_ORDER('1'),

    /**
     * Simple Flex Response SQF Sweep
     */
    SIMPLE_FLEX_RESPONSE_SQF_SWEEP('2'),

    /**
     * Complex Flex Initiator
     */
    COMPLEX_FLEX_INITIATOR('3'),

    /**
     * Complex Flex Response Order
     */
    COMPLEX_FLEX_RESPONSE_ORDER('4'),

    /**
     * Complex Flex Response SQF Sweep
     */
    COMPLEX_FLEX_RESPONSE_SQF_SWEEP('5');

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
