package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_1_4.enums;

/**
 * N=Do not persist, P=Persist (Reinstate on System Failure)
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PersistInst {

    /**
     * Do not persist
     */
    DO_NOT_PERSIST('N'),

    /**
     * Persist (Reinstate on System Failure)
     */
    PERSIST_REINSTATE_ON_SYSTEM_FAILURE('P');

    private static final PersistInst[] BY_WIRE = new PersistInst[256];

    static {
        for (PersistInst value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PersistInst(char wire) {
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
    public static PersistInst get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
