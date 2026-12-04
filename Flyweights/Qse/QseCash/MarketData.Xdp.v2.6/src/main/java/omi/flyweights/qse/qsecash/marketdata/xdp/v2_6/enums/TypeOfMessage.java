package omi.flyweights.qse.qsecash.marketdata.xdp.v2_6.enums;

/**
 * General contents of the message
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum TypeOfMessage {

    /**
     * Market Information Contents
     */
    MARKET_INFORMATION_CONTENTS('B'),

    /**
     * Technical Information
     */
    TECHNICAL_INFORMATION('T'),

    /**
     * Market And Technical Information
     */
    MARKET_AND_TECHNICAL_INFORMATION('R');

    private static final TypeOfMessage[] BY_WIRE = new TypeOfMessage[256];

    static {
        for (TypeOfMessage value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    TypeOfMessage(char wire) {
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
    public static TypeOfMessage get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
