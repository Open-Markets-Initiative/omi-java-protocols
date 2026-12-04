package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums;

/**
 * Indicates the authority which required the short sale change
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum Authority {

    /**
     * Wse
     */
    WSE('1'),

    /**
     * Kdpw
     */
    KDPW('2'),

    /**
     * Knf
     */
    KNF('3');

    private static final Authority[] BY_WIRE = new Authority[256];

    static {
        for (Authority value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    Authority(char wire) {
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
    public static Authority get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
