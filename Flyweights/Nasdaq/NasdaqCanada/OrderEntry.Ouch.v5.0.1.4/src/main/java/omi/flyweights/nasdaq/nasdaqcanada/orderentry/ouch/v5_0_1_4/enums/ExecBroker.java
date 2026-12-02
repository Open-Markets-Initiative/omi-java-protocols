package omi.flyweights.nasdaq.nasdaqcanada.orderentry.ouch.v5_0_1_4.enums;

/**
 * See Appendix F
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ExecBroker {

    /**
     * Unspecified
     */
    UNSPECIFIED(' '),

    /**
     * CHIX
     */
    CHIX('A'),

    /**
     * CX2
     */
    CX_2('B'),

    /**
     * CXD
     */
    CXD('C'),

    /**
     * TSX
     */
    TSX('D'),

    /**
     * PURE
     */
    PURE('E'),

    /**
     * ALPH
     */
    ALPH('F'),

    /**
     * MATCH
     */
    MATCH('G'),

    /**
     * OMGA
     */
    OMGA('H'),

    /**
     * LYNX
     */
    LYNX('I'),

    /**
     * AEQN
     */
    AEQN('J'),

    /**
     * AEQL
     */
    AEQL('K'),

    /**
     * CSE2
     */
    CSE_2('L'),

    /**
     * ALPX
     */
    ALPX('M'),

    /**
     * ALPD
     */
    ALPD('N'),

    /**
     * ICX
     */
    ICX('O');

    private static final ExecBroker[] BY_WIRE = new ExecBroker[256];

    static {
        for (ExecBroker value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ExecBroker(char wire) {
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
    public static ExecBroker get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
