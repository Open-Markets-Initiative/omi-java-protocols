package omi.sse.ssesecurities.mdgw.is120.v0_63.enums;

import java.util.Optional;

/**
 * Session status at logout. 1–999 = Logout in general circumstances, reconnecting can recover; 1000–9999 = Logout in serious circumstances, switching servers is recommended.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum Sessionstatus {

    /**
     * Normal logout
     */
    NORMAL_LOGOUT(0x0L, "Normal logout");

    private final long wire;

    private final String description;

    Sessionstatus(long wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Returns the description the protocol specification gives this value.
     *
     * @return the description
     */
    public String description() {
        return description;
    }

    /**
     * Returns the value with the given wire encoding.
     *
     * @param wire the encoding read from the wire
     * @return the matching value, or empty when the protocol declares no value for it
     */
    public static Optional<Sessionstatus> fromWire(long wire) {
        if (wire == 0L) {
            return Optional.of(NORMAL_LOGOUT);
        }
        return Optional.empty();
    }
}
