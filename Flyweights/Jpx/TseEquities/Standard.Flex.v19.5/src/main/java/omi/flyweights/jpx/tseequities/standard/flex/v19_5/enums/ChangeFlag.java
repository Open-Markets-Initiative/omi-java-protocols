package omi.flyweights.jpx.tseequities.standard.flex.v19_5.enums;

/**
 * For issue status, status flag or short selling regulation flag, indicates whether this has changed or not.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ChangeFlag {

    /**
     * Changed
     */
    CHANGED('1'),

    /**
     * Space is set when this tag is sent as Backup Information or All-Day Information.
     */
    NOT_CHANGED(' ');

    private static final ChangeFlag[] BY_WIRE = new ChangeFlag[256];

    static {
        for (ChangeFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ChangeFlag(char wire) {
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
    public static ChangeFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
