package omi.iex.iexoptions.marketdata.sbe.v1_04.enums;

import java.util.Optional;

/**
 * tradingStatus
 *
 * <p>Backed by byte. Values correspond to the wire integer encoding.</p>
 */
public enum TradingStatus {

    /**
     * Halted
     */
    HALTED((byte) 0, "Halted"),

    /**
     * PreOpening
     */
    PRE_OPENING((byte) 1, "PreOpening"),

    /**
     * OpeningProcess
     */
    OPENING_PROCESS((byte) 2, "OpeningProcess"),

    /**
     * ContinuousTrading
     */
    CONTINUOUS_TRADING((byte) 3, "ContinuousTrading"),

    /**
     * ReOpeningProcess
     */
    RE_OPENING_PROCESS((byte) 4, "ReOpeningProcess"),

    /**
     * Suspended
     */
    SUSPENDED((byte) 5, "Suspended"),

    /**
     * Queueing
     */
    QUEUEING((byte) 6, "Queueing");

    private final byte wire;

    private final String description;

    TradingStatus(byte wire, String description) {
        this.wire = wire;
        this.description = description;
    }

    /**
     * Returns this value's encoding on the wire.
     *
     * @return the wire value
     */
    public byte wire() {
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
    public static Optional<TradingStatus> fromWire(byte wire) {
        return switch (wire) {
            case 0 -> Optional.of(HALTED);
            case 1 -> Optional.of(PRE_OPENING);
            case 2 -> Optional.of(OPENING_PROCESS);
            case 3 -> Optional.of(CONTINUOUS_TRADING);
            case 4 -> Optional.of(RE_OPENING_PROCESS);
            case 5 -> Optional.of(SUSPENDED);
            case 6 -> Optional.of(QUEUEING);
            default -> Optional.empty();
        };
    }
}
