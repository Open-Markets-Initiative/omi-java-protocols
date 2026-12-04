package omi.flyweights.euronext.optiq.marketdatagateway.sbe.v6_64.enums;

/**
 * derivativesMarketModel
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum DerivativesMarketModel {

    /**
     * NoSyntheticQuote
     */
    NO_SYNTHETIC_QUOTE((short) 0),

    /**
     * SpontaneousImpliedMatching
     */
    SPONTANEOUS_IMPLIED_MATCHING((short) 1),

    /**
     * EventDrivenImpliedMatching
     */
    EVENT_DRIVEN_IMPLIED_MATCHING((short) 2),

    /**
     * derivativesMarketModel
     */
    NO_VALUE((short) 255);

    private static final DerivativesMarketModel[] BY_WIRE = new DerivativesMarketModel[256];

    static {
        for (DerivativesMarketModel value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    DerivativesMarketModel(short wire) {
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
    public static DerivativesMarketModel get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
