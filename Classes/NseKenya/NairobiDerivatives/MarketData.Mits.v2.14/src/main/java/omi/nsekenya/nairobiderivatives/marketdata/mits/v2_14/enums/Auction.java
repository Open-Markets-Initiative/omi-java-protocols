package omi.nsekenya.nairobiderivatives.marketdata.mits.v2_14.enums;

import java.util.Optional;

/**
 * Indicates if this contract is in auction.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Auction {

    /**
     * Contract Is Open
     */
    CONTRACT_IS_OPEN((short) 0, "Contract Is Open"),

    /**
     * Contract Is In Auction
     */
    CONTRACT_IS_IN_AUCTION((short) 1, "Contract Is In Auction"),

    /**
     * Contract Is Closed
     */
    CONTRACT_IS_CLOSED((short) 2, "Contract Is Closed"),

    /**
     * Contract Is Suspended
     */
    CONTRACT_IS_SUSPENDED((short) 3, "Contract Is Suspended"),

    /**
     * Contract In Open Order Period
     */
    CONTRACT_IN_OPEN_ORDER_PERIOD((short) 4, "Contract In Open Order Period"),

    /**
     * Contract Is After Open Period
     */
    CONTRACT_IS_AFTER_OPEN_PERIOD((short) 5, "Contract Is After Open Period"),

    /**
     * Contract Instrument Has Been Halted
     */
    CONTRACT_INSTRUMENT_HAS_BEEN_HALTED((short) 6, "Contract Instrument Has Been Halted");

    private final short wire;

    private final String description;

    Auction(short wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public short wire() {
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
    public static Optional<Auction> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(CONTRACT_IS_OPEN);
            case 1 -> Optional.of(CONTRACT_IS_IN_AUCTION);
            case 2 -> Optional.of(CONTRACT_IS_CLOSED);
            case 3 -> Optional.of(CONTRACT_IS_SUSPENDED);
            case 4 -> Optional.of(CONTRACT_IN_OPEN_ORDER_PERIOD);
            case 5 -> Optional.of(CONTRACT_IS_AFTER_OPEN_PERIOD);
            case 6 -> Optional.of(CONTRACT_INSTRUMENT_HAS_BEEN_HALTED);
            default -> Optional.empty();
        };
    }
}
