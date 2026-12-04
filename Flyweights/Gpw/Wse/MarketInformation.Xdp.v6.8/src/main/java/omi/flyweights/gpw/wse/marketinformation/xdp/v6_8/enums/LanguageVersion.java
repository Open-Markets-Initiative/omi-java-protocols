package omi.flyweights.gpw.wse.marketinformation.xdp.v6_8.enums;

/**
 * Field defines the language of the contents of the message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum LanguageVersion {

    /**
     * Polish Version Of The Message
     */
    POLISH_VERSION_OF_THE_MESSAGE('P'),

    /**
     * English Version Of The Message
     */
    ENGLISH_VERSION_OF_THE_MESSAGE('E'),

    /**
     * Not Applicable
     */
    NOT_APPLICABLE(' ');

    private static final LanguageVersion[] BY_WIRE = new LanguageVersion[256];

    static {
        for (LanguageVersion value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    LanguageVersion(char wire) {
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
    public static LanguageVersion get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
