package omi.miax.emeraldoptions.clearingtradedrop.ctd.v1_1_a.enums;

import java.util.Optional;

/**
 * ContraTimeInForce
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum ContraTimeInForce {

    /**
     * Day
     */
    DAY('0', "Day"),

    /**
     * GTC (Good Till Canceled)
     */
    GTC('1', "GTC (Good Till Canceled)"),

    /**
     * OPG (Opening transaction only or Cancel)
     */
    OPG('2', "OPG (Opening transaction only or Cancel)"),

    /**
     * IOC (Immediate or Cancel)
     */
    IOC('3', "IOC (Immediate or Cancel)"),

    /**
     * FOK (Fill or Kill)
     */
    FOK('4', "FOK (Fill or Kill)"),

    /**
     * AtCrossing (Use only in the Liquidity gathering event specified in EventID; Auction or Cancel Order)
     */
    AT_CROSSING('9', "AtCrossing (Use only in the Liquidity gathering event specified in EventID; Auction or Cancel Order)"),

    /**
     * SAO (Settlement Auction Only: Use only for Index Settlement Auctions on Settlement Day) – future use
     */
    SAO('A', "SAO (Settlement Auction Only: Use only for Index Settlement Auctions on Settlement Day) \u2013 future use"),

    /**
     * ‘*’ (asterisk) = downgraded for older version
     */
    DOWNGRADED_FOR_OLDER_VERSION('*', "\u2018*\u2019 (asterisk) = downgraded for older version");

    private final char wire;

    private final String description;

    ContraTimeInForce(char wire, String description) {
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
    public static Optional<ContraTimeInForce> fromWire(char wire) {
        return switch (wire) {
            case '0' -> Optional.of(DAY);
            case '1' -> Optional.of(GTC);
            case '2' -> Optional.of(OPG);
            case '3' -> Optional.of(IOC);
            case '4' -> Optional.of(FOK);
            case '9' -> Optional.of(AT_CROSSING);
            case 'A' -> Optional.of(SAO);
            case '*' -> Optional.of(DOWNGRADED_FOR_OLDER_VERSION);
            default -> Optional.empty();
        };
    }
}
