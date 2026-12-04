package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums;

/**
 * Field defines the character or nature of the message being sent
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum MsgTypeIndicator {

    /**
     * Functional
     */
    FUNCTIONAL('F'),

    /**
     * Technical
     */
    TECHNICAL('T'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ');

    private static final MsgTypeIndicator[] BY_WIRE = new MsgTypeIndicator[256];

    static {
        for (MsgTypeIndicator value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    MsgTypeIndicator(char wire) {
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
    public static MsgTypeIndicator get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
