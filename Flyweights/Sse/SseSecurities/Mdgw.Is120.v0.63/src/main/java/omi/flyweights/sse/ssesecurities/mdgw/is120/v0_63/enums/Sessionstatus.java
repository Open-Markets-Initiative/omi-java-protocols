package omi.flyweights.sse.ssesecurities.mdgw.is120.v0_63.enums;

/**
 * Session status at logout. 1–999 = Logout in general circumstances, reconnecting can recover; 1000–9999 = Logout in serious circumstances, switching servers is recommended.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum Sessionstatus {

    /**
     * Normal logout
     */
    NORMAL_LOGOUT(0x0L);

    private static final Sessionstatus[] VALUES = values();

    private final long wire;

    Sessionstatus(long wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public long wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static Sessionstatus get(long wire) {
        for (Sessionstatus value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
