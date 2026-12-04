package omi.flyweights.taifex.taifexderivatives.orderentry.tmp.v2_18_7.enums;

/**
 * Application type, naming who applies for the product definition.
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ApplicationType {

    /**
     * Traders Delegated Application
     */
    TRADERS_DELEGATED_APPLICATION('1'),

    /**
     * Proprietary Traders Self Application
     */
    PROPRIETARY_TRADERS_SELF_APPLICATION('2'),

    /**
     * Fcms Self Application
     */
    FCMS_SELF_APPLICATION('3');

    private static final ApplicationType[] BY_WIRE = new ApplicationType[256];

    static {
        for (ApplicationType value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    ApplicationType(char wire) {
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
    public static ApplicationType get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
