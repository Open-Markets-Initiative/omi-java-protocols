package omi.flyweights.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

/**
 * Indicates if this contract is in auction.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Auction {

    /**
     * Contract Is Open
     */
    CONTRACT_IS_OPEN((short) 0),

    /**
     * Contract Is In Auction
     */
    CONTRACT_IS_IN_AUCTION((short) 1),

    /**
     * Contract Is Closed
     */
    CONTRACT_IS_CLOSED((short) 2),

    /**
     * Contract Is Suspended
     */
    CONTRACT_IS_SUSPENDED((short) 3),

    /**
     * Contract In Open Order Period
     */
    CONTRACT_IN_OPEN_ORDER_PERIOD((short) 4),

    /**
     * Contract Is After Open Period
     */
    CONTRACT_IS_AFTER_OPEN_PERIOD((short) 5),

    /**
     * Contract Instrument Has Been Halted
     */
    CONTRACT_INSTRUMENT_HAS_BEEN_HALTED((short) 6);

    private static final Auction[] BY_WIRE = new Auction[256];

    static {
        for (Auction value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final short wire;

    Auction(short wire) {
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
    public static Auction get(short wire) {
        return wire >= 0 && wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
