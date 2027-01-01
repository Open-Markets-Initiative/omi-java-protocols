package omi.flyweights.siac.cqs.output.cta.v1_91.enums;

/**
 * Administrative message type
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum AdministrativeMessageType {

    /**
     * Administrative Unformatted Message
     */
    ADMINISTRATIVE_UNFORMATTED_MESSAGE('H');

    private static final AdministrativeMessageType[] BY_WIRE = new AdministrativeMessageType[256];

    static {
        for (AdministrativeMessageType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    AdministrativeMessageType(char wire) {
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
    public static AdministrativeMessageType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
