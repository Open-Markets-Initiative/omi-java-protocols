package omi.flyweights.miax.onyxfutures.expressinterface.fei.v1_3_a.enums;

/**
 * CTI Code values
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum CtiCode {

    /**
     * Transactions initiated and executed by an individual Market Participant for his/her own account, for an account he/she controls, or for an account in which he/she has ownership or financial interest.
     */
    CTI_1('1'),

    /**
     * Transactions executed for the proprietary account of a Clearing Member.
     */
    CTI_2('2'),

    /**
     * Transactions where a Market Participant executes for the personal account of another Market Participant, for an account the other Market Participant controls or for an account in which the other Market Participant has ownership or financial interest.
     */
    CTI_3('3'),

    /**
     * Any transaction not meeting the definition of CTI 1, 2 or 3.
     */
    CTI_4('4');

    private static final CtiCode[] BY_WIRE = new CtiCode[256];

    static {
        for (CtiCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    CtiCode(char wire) {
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
    public static CtiCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
