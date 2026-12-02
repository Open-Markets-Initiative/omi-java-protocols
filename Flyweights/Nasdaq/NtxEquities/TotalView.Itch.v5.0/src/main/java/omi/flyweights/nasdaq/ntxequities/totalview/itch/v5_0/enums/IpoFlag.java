package omi.flyweights.nasdaq.ntxequities.totalview.itch.v5_0.enums;

/**
 * Indicates if the Nasdaq security is set up for IPO release.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum IpoFlag {

    /**
     * Nasdaq system only accepts round lots orders for this security.
     */
    IPO_SECURITY('Y'),

    /**
     * Nasdaq system does not have any order size restrictions for this security. Odd and mixed lot orders are allowed.
     */
    NOT_IPO_SECURITY('N'),

    /**
     * Not available
     */
    NOT_AVAILABLE(' ');

    private static final IpoFlag[] BY_WIRE = new IpoFlag[256];

    static {
        for (IpoFlag value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    IpoFlag(char wire) {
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
    public static IpoFlag get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
