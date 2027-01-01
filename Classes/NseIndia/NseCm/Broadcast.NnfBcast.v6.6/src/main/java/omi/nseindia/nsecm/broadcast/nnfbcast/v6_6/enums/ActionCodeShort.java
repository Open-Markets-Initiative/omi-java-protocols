package omi.nseindia.nsecm.broadcast.nnfbcast.v6_6.enums;

import java.util.Optional;

/**
 * Action code indicating the status the security moved to.
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum ActionCodeShort {

    /**
     * Security Preopened
     */
    SECURITY_PREOPENED((short) 6531, "Security Preopened"),

    /**
     * Security Preopen Period Ended
     */
    SECURITY_PREOPEN_PERIOD_ENDED((short) 6571, "Security Preopen Period Ended"),

    /**
     * Security Opened
     */
    SECURITY_OPENED((short) 6511, "Security Opened"),

    /**
     * Security Closed
     */
    SECURITY_CLOSED((short) 6521, "Security Closed"),

    /**
     * Security Closing Session Opened
     */
    SECURITY_CLOSING_SESSION_OPENED((short) 6583, "Security Closing Session Opened"),

    /**
     * Security Closing Session Closed
     */
    SECURITY_CLOSING_SESSION_CLOSED((short) 6584, "Security Closing Session Closed"),

    /**
     * Normal Market Closed For Securities Participating In The Closing Auction Session
     */
    NORMAL_MARKET_CLOSED_FOR_SECURITIES_PARTICIPATING_IN_THE_CLOSING_AUCTION_SESSION((short) 6651, "Normal Market Closed For Securities Participating In The Closing Auction Session"),

    /**
     * Price Band Of Securities Revised For The Closing Auction Session
     */
    PRICE_BAND_OF_SECURITIES_REVISED_FOR_THE_CLOSING_AUCTION_SESSION((short) 6652, "Price Band Of Securities Revised For The Closing Auction Session"),

    /**
     * Closing Auction Session Started
     */
    CLOSING_AUCTION_SESSION_STARTED((short) 6653, "Closing Auction Session Started"),

    /**
     * Market Orders Restricted For The Closing Auction Session
     */
    MARKET_ORDERS_RESTRICTED_FOR_THE_CLOSING_AUCTION_SESSION((short) 6654, "Market Orders Restricted For The Closing Auction Session"),

    /**
     * Closing Auction Session Ended
     */
    CLOSING_AUCTION_SESSION_ENDED((short) 6655, "Closing Auction Session Ended");

    private final short wire;

    private final String description;

    ActionCodeShort(short wire, String description) {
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
    public static Optional<ActionCodeShort> fromWire(short wire) {
        return switch (wire) {
            case 6531 -> Optional.of(SECURITY_PREOPENED);
            case 6571 -> Optional.of(SECURITY_PREOPEN_PERIOD_ENDED);
            case 6511 -> Optional.of(SECURITY_OPENED);
            case 6521 -> Optional.of(SECURITY_CLOSED);
            case 6583 -> Optional.of(SECURITY_CLOSING_SESSION_OPENED);
            case 6584 -> Optional.of(SECURITY_CLOSING_SESSION_CLOSED);
            case 6651 -> Optional.of(NORMAL_MARKET_CLOSED_FOR_SECURITIES_PARTICIPATING_IN_THE_CLOSING_AUCTION_SESSION);
            case 6652 -> Optional.of(PRICE_BAND_OF_SECURITIES_REVISED_FOR_THE_CLOSING_AUCTION_SESSION);
            case 6653 -> Optional.of(CLOSING_AUCTION_SESSION_STARTED);
            case 6654 -> Optional.of(MARKET_ORDERS_RESTRICTED_FOR_THE_CLOSING_AUCTION_SESSION);
            case 6655 -> Optional.of(CLOSING_AUCTION_SESSION_ENDED);
            default -> Optional.empty();
        };
    }
}
