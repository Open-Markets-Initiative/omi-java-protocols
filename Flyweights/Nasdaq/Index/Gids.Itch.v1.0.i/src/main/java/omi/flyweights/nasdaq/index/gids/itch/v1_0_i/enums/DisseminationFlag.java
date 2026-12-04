package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums;

/**
 * Flag to indicate if the index detail messages will be disseminated via GIDS 2.0 for the Instrument ID during the current system date.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum DisseminationFlag {

    /**
     * Index Detail messages are being disseminated
     */
    DISSEMINATED('Y'),

    /**
     * Index Detail messages are not being disseminated
     */
    NOT_DISSEMINATED('N');

    private static final DisseminationFlag[] BY_WIRE = new DisseminationFlag[256];

    static {
        for (DisseminationFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    DisseminationFlag(char wire) {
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
    public static DisseminationFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
