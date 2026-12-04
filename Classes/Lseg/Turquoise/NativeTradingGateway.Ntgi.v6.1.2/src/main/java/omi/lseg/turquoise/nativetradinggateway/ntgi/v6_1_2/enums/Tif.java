package omi.lseg.turquoise.nativetradinggateway.ntgi.v6_1_2.enums;

import java.util.Optional;

/**
 * Time qualifier of the order.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum Tif {

    /**
     * Day
     */
    DAY((short) 0, "Day"),

    /**
     * Immediate Or Cancel Ioc
     */
    IMMEDIATE_OR_CANCEL_IOC((short) 3, "Immediate Or Cancel Ioc"),

    /**
     * Fill Or Kill Fok
     */
    FILL_OR_KILL_FOK((short) 4, "Fill Or Kill Fok"),

    /**
     * Good Till Time Gtt
     */
    GOOD_TILL_TIME_GTT((short) 8, "Good Till Time Gtt"),

    /**
     * Good For Auction Gfa
     */
    GOOD_FOR_AUCTION_GFA((short) 9, "Good For Auction Gfa");

    private final short wire;

    private final String description;

    Tif(short wire, String description) {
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
    public static Optional<Tif> fromWire(short wire) {
        return switch (wire) {
            case 0 -> Optional.of(DAY);
            case 3 -> Optional.of(IMMEDIATE_OR_CANCEL_IOC);
            case 4 -> Optional.of(FILL_OR_KILL_FOK);
            case 8 -> Optional.of(GOOD_TILL_TIME_GTT);
            case 9 -> Optional.of(GOOD_FOR_AUCTION_GFA);
            default -> Optional.empty();
        };
    }
}
