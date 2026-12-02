package omi.flyweights.bme.bmeequities.marketandorder.bmegate.v1_6.enums;

/**
 * Net Asset Value Communication Term
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum NavCommunicationTerm {

    /**
     * D 1
     */
    D1('1'),

    /**
     * D 2
     */
    D2('2'),

    /**
     * D 3
     */
    D3('3');

    private static final NavCommunicationTerm[] BY_WIRE = new NavCommunicationTerm[256];

    static {
        for (NavCommunicationTerm value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    NavCommunicationTerm(char wire) {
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
    public static NavCommunicationTerm get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
