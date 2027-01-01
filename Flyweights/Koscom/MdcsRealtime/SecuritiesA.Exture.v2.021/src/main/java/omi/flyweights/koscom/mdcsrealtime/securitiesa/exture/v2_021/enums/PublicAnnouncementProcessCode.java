package omi.flyweights.koscom.mdcsrealtime.securitiesa.exture.v2_021.enums;

/**
 * Public Announcement_Process Code 1: Normal 2: Revision 3: Deleted.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PublicAnnouncementProcessCode {

    /**
     * Normal
     */
    NORMAL('1'),

    /**
     * Revision
     */
    REVISION('2'),

    /**
     * Deleted
     */
    DELETED('3');

    private static final PublicAnnouncementProcessCode[] BY_WIRE = new PublicAnnouncementProcessCode[256];

    static {
        for (PublicAnnouncementProcessCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PublicAnnouncementProcessCode(char wire) {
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
    public static PublicAnnouncementProcessCode get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
