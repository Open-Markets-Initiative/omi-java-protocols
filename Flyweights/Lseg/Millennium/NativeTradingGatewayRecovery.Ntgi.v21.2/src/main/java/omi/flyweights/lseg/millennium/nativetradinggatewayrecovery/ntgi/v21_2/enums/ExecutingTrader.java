package omi.flyweights.lseg.millennium.nativetradinggatewayrecovery.ntgi.v21_2.enums;

/**
 * Identifier of the trading member/participant who made the execution decision.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum ExecutingTrader {

    /**
     * Client
     */
    CLIENT(0x3L);

    private static final ExecutingTrader[] VALUES = values();

    private final long wire;

    ExecutingTrader(long wire) {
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
    public static ExecutingTrader get(long wire) {
        for (ExecutingTrader value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
