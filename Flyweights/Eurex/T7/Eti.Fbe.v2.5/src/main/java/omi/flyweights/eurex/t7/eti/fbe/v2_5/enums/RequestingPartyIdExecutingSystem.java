package omi.flyweights.eurex.t7.eti.fbe.v2_5.enums;

/**
 * Defines the RequestingPartyIdExecutingSystem values.
 *
 * <p>Backed by long. Values correspond to the wire integer encoding.</p>
 */
public enum RequestingPartyIdExecutingSystem {

    /**
     * Eurex Clearing
     */
    EUREX_CLEARING(0x1L),

    /**
     * Eurex Trading
     */
    EUREX_TRADING(0x2L),

    /**
     * No Value
     */
    NO_VALUE(0xFFFFFFFFL);

    private static final RequestingPartyIdExecutingSystem[] VALUES = values();

    private final long wire;

    RequestingPartyIdExecutingSystem(long wire) {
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
    public static RequestingPartyIdExecutingSystem get(long wire) {
        for (RequestingPartyIdExecutingSystem value : VALUES) {
            if (value.wire == wire) {
                return value;
            }
        }
        return null;
    }
}
