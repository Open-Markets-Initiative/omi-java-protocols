package omi.flyweights.lseg.ndfmatching.marketdata.sbe.v1_6.enums;

/**
 * TerminationCode
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TerminationCode {

    /**
     * Finished
     */
    FINISHED('F'),

    /**
     * UnspecifiedError
     */
    UNSPECIFIED_ERROR('U'),

    /**
     * ReRequestOutOfBounds
     */
    RE_REQUEST_OUT_OF_BOUNDS('O'),

    /**
     * ReRequestInProgress
     */
    RE_REQUEST_IN_PROGRESS('R');

    private static final TerminationCode[] BY_WIRE = new TerminationCode[256];

    static {
        for (TerminationCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TerminationCode(char wire) {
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
    public static TerminationCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
