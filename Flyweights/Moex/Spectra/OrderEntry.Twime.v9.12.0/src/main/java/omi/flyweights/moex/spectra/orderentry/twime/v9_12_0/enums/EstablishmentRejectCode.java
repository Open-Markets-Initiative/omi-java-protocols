package omi.flyweights.moex.spectra.orderentry.twime.v9_12_0.enums;

/**
 * EstablishmentRejectCode
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum EstablishmentRejectCode {

    /**
     * Unnegotiated
     */
    UNNEGOTIATED((short) 0),

    /**
     * AlreadyEstablished
     */
    ALREADY_ESTABLISHED((short) 1),

    /**
     * SessionBlocked
     */
    SESSION_BLOCKED((short) 2),

    /**
     * KeepaliveInterval
     */
    KEEPALIVE_INTERVAL((short) 3),

    /**
     * Credentials
     */
    CREDENTIALS((short) 4),

    /**
     * Unspecified
     */
    UNSPECIFIED((short) 5),

    /**
     * TooFastReconnect
     */
    TOO_FAST_RECONNECT((short) 6);

    private static final EstablishmentRejectCode[] BY_WIRE = new EstablishmentRejectCode[256];

    static {
        for (EstablishmentRejectCode value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    EstablishmentRejectCode(short wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public short wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static EstablishmentRejectCode get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
