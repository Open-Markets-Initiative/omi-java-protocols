package omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.messages.application;

import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Codec;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Flyweight;
import omi.flyweights.hkex.hkexsecurities.combinedrefresh.omd.v1_44.types.Message;

/**
 * Represents the YieldMessage message from the CombinedRefresh protocol.
 *
 * <p>
 * The Yield message is generated for bond securities when their yield percentage changes.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class YieldMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Yield Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #securityCode()} starts, from the message's start.
     */
    public static final int SECURITY_CODE_OFFSET = 0;

    /**
     * Where {@link #yield()} starts, from the message's start.
     */
    public static final int YIELD_OFFSET = 4;

    /**
     * The decimal places of {@link #yield()}: its raw integer is the value times ten to this power.
     */
    public static final int YIELD_DECIMALS = 3;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public YieldMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Uniquely identifies a security available for trading.
     *
     * @return the value
     */
    public long securityCode() {
        return Codec.getIntLE(buffer, offset + SECURITY_CODE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Current yield of the bond security based on its coupon rate and nominal price. 3 implied decimal places. 0 means Not available.
     *
     * @return the raw integer, the value times ten to the power of YIELD_DECIMALS
     */
    public int yield() {
        return Codec.getIntLE(buffer, offset + YIELD_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityCode=").append(securityCode());
        builder.append(", yield=").append(this.yield());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
