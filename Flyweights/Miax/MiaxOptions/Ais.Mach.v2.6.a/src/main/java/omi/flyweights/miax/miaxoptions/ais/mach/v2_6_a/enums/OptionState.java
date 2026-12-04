package omi.flyweights.miax.miaxoptions.ais.mach.v2_6_a.enums;

/**
 * Option State
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum OptionState {

    /**
     * Pre Open
     */
    PRE_OPEN('P'),

    /**
     * Open But No Fsrp
     */
    OPEN_BUT_NO_FSRP('N'),

    /**
     * Open With Fsrp
     */
    OPEN_WITH_FSRP('O');

    private static final OptionState[] BY_WIRE = new OptionState[256];

    static {
        for (OptionState value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    OptionState(char wire) {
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
    public static OptionState get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
