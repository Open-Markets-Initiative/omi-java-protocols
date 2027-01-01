package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_009.enums;

/**
 * 1: Korean 2: English.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PublicAnnouncementLanguageTypeCode {

    /**
     * Korean
     */
    KOREAN('1'),

    /**
     * English
     */
    ENGLISH('2');

    private static final PublicAnnouncementLanguageTypeCode[] BY_WIRE = new PublicAnnouncementLanguageTypeCode[256];

    static {
        for (PublicAnnouncementLanguageTypeCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PublicAnnouncementLanguageTypeCode(char wire) {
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
    public static PublicAnnouncementLanguageTypeCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
