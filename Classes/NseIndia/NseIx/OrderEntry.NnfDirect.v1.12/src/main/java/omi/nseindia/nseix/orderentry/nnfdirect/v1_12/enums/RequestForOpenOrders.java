package omi.nseindia.nseix.orderentry.nnfdirect.v1_12.enums;

import java.util.Optional;

/**
 * Whether good till cancelled and good till date orders are to be downloaded
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum RequestForOpenOrders {

    /**
     * Download Gtc And Gtd Orders
     */
    DOWNLOAD_GTC_AND_GTD_ORDERS('G', "Download Gtc And Gtd Orders"),

    /**
     * No Open Orders
     */
    NO_OPEN_ORDERS('N', "No Open Orders");

    private final char wire;

    private final String description;

    RequestForOpenOrders(char wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public char wire() {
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
    public static Optional<RequestForOpenOrders> fromWire(char wire) {
        return switch (wire) {
            case 'G' -> Optional.of(DOWNLOAD_GTC_AND_GTD_ORDERS);
            case 'N' -> Optional.of(NO_OPEN_ORDERS);
            default -> Optional.empty();
        };
    }
}
