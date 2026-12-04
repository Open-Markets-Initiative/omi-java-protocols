package omi.euronext.optiq.marketdatagateway.sbe.v5_38.enums;

import java.util.Optional;

/**
 * instrumentCategory
 *
 * <p>Backed by short. Values correspond to the wire integer encoding.</p>
 */
public enum InstrumentCategory {

    /**
     * Equities
     */
    EQUITIES((short) 1, "Equities"),

    /**
     * Fixed_Income
     */
    FIXED_INCOME((short) 2, "Fixed_Income"),

    /**
     * Warrants_And_Certificates
     */
    WARRANTS_AND_CERTIFICATES((short) 3, "Warrants_And_Certificates"),

    /**
     * Trackers
     */
    TRACKERS((short) 6, "Trackers"),

    /**
     * Futures
     */
    FUTURES((short) 7, "Futures"),

    /**
     * Options
     */
    OPTIONS((short) 10, "Options"),

    /**
     * Indices
     */
    INDICES((short) 11, "Indices"),

    /**
     * Euronext_Funds_Services
     */
    EURONEXT_FUNDS_SERVICES((short) 12, "Euronext_Funds_Services"),

    /**
     * iNAV_Indicative_Net_Asset_Value
     */
    INAV_INDICATIVE_NET_ASSET_VALUE((short) 14, "iNAV_Indicative_Net_Asset_Value"),

    /**
     * Fund
     */
    FUND((short) 15, "Fund"),

    /**
     * Forex
     */
    FOREX((short) 16, "Forex"),

    /**
     * Miscellaneous
     */
    MISCELLANEOUS((short) 254, "Miscellaneous");

    private final short wire;

    private final String description;

    InstrumentCategory(short wire, String description) {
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
    public static Optional<InstrumentCategory> fromWire(short wire) {
        return switch (wire) {
            case 1 -> Optional.of(EQUITIES);
            case 2 -> Optional.of(FIXED_INCOME);
            case 3 -> Optional.of(WARRANTS_AND_CERTIFICATES);
            case 6 -> Optional.of(TRACKERS);
            case 7 -> Optional.of(FUTURES);
            case 10 -> Optional.of(OPTIONS);
            case 11 -> Optional.of(INDICES);
            case 12 -> Optional.of(EURONEXT_FUNDS_SERVICES);
            case 14 -> Optional.of(INAV_INDICATIVE_NET_ASSET_VALUE);
            case 15 -> Optional.of(FUND);
            case 16 -> Optional.of(FOREX);
            case 254 -> Optional.of(MISCELLANEOUS);
            default -> Optional.empty();
        };
    }
}
