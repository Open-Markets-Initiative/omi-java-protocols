package omi.flyweights.cboe.cboeeurope.multicasttradereporting.pitch.v6_70.enums;

/**
 * MMT Level 3.8
 *
 * <p>Each value corresponds to the ASCII character used as the wire discriminator.</p>
 */
public enum PriceFormationDiscoveryProcess {

    /**
     * Standard Trade For The Specified Market Mechanism Or Trading Mode
     */
    STANDARD_TRADE_FOR_THE_SPECIFIED_MARKET_MECHANISM_OR_TRADING_MODE('P'),

    /**
     * Npft Non Price Forming Trade Formerly Known As Technical Trade
     */
    NON_PRICE_FORMING_TRADE('T'),

    /**
     * Tncp Trade Not Contributing To Price Discovery Process Formerly Technical Trade
     */
    TRADE_NOT_CONTRIBUTING_TO_PRICE_DISCOVERY_PROCESS('J'),

    /**
     * Pndg Price Is Currently Not Available But Pending
     */
    PRICE_IS_CURRENTLY_NOT_AVAILABLE_BUT_PENDING('N'),

    /**
     * Noap Price Is Not Applicable
     */
    PRICE_IS_NOT_APPLICABLE('Z');

    private static final PriceFormationDiscoveryProcess[] BY_WIRE = new PriceFormationDiscoveryProcess[256];

    static {
        for (PriceFormationDiscoveryProcess value : values()) {
            if (BY_WIRE[value.wire & 0xFF] == null) {
                BY_WIRE[value.wire & 0xFF] = value;
            }
        }
    }

    private final char wire;

    PriceFormationDiscoveryProcess(char wire) {
        this.wire = wire;
    }

    /**
     * Gets the value as it is sent.
     *
     * @return the wire value
     */
    public char wire() {
        return wire;
    }

    /**
     * Looks a value up from its wire form, allocating nothing.
     *
     * @param wire the wire value
     * @return the value, or null when the protocol declares none for it
     */
    public static PriceFormationDiscoveryProcess get(char wire) {
        return wire < BY_WIRE.length ? BY_WIRE[wire] : null;
    }
}
