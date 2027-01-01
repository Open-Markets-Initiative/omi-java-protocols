package omi.flyweights.jpx.tseequities.indexstatistics.flex.v19_5.enums;

/**
 * Indicates the distinction between net change.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NetChangeDistinction {

    /**
     * Up
     */
    UP('1'),

    /**
     * Down
     */
    DOWN('2');

    private static final NetChangeDistinction[] BY_WIRE = new NetChangeDistinction[256];

    static {
        for (NetChangeDistinction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NetChangeDistinction(char wire) {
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
    public static NetChangeDistinction get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
