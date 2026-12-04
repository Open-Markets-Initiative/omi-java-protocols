package omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_47.groups;

import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_47.types.Codec;
import omi.flyweights.hkex.hkexsecurities.fulltickrefresh.omd.v1_47.types.Flyweight;

/**
 * One entry of Liquidity Provider.
 *
 * <p>
 * Repeating group of liquidity providers.
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class LiquidityProviderEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 2;

    /**
     * Where {@link #lpBrokerNumber()} starts, from the entry's start.
     */
    public static final int LP_BROKER_NUMBER_OFFSET = 0;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public LiquidityProviderEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Broker number of the liquidity provider.
     *
     * @return the value
     */
    public int lpBrokerNumber() {
        return Codec.getShortLE(buffer, offset + LP_BROKER_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("lpBrokerNumber=").append(lpBrokerNumber());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
