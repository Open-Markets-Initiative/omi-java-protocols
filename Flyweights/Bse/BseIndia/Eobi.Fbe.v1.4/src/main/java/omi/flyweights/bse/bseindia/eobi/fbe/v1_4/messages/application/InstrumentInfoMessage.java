package omi.flyweights.bse.bseindia.eobi.fbe.v1_4.messages.application;

import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Codec;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Flyweight;
import omi.flyweights.bse.bseindia.eobi.fbe.v1_4.types.Message;

/**
 * Represents the InstrumentInfoMessage message from the Eobi protocol.
 *
 * <p>
 * Published whenever there is a change in the daily price range of the instrument.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentInfoMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Info Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 40;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #closePrice()} starts, from the message's start.
     */
    public static final int CLOSE_PRICE_OFFSET = 8;

    /**
     * The decimal places of {@link #closePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #prevClosePrice()} starts, from the message's start.
     */
    public static final int PREV_CLOSE_PRICE_OFFSET = 16;

    /**
     * The decimal places of {@link #prevClosePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PREV_CLOSE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #upperCktLimit()} starts, from the message's start.
     */
    public static final int UPPER_CKT_LIMIT_OFFSET = 24;

    /**
     * The decimal places of {@link #upperCktLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_CKT_LIMIT_DECIMALS = 6;

    /**
     * Where {@link #lowerCktLimit()} starts, from the message's start.
     */
    public static final int LOWER_CKT_LIMIT_OFFSET = 32;

    /**
     * The decimal places of {@link #lowerCktLimit()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_CKT_LIMIT_DECIMALS = 6;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentInfoMessage() {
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
     * Unique instrument identifier.
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Close Price
     *
     * @return the raw integer, the value times ten to the power of CLOSE_PRICE_DECIMALS
     */
    public long closePrice() {
        return Codec.getLongLE(buffer, offset + CLOSE_PRICE_OFFSET);
    }

    /**
     * Previous Close Price
     *
     * @return the raw integer, the value times ten to the power of PREV_CLOSE_PRICE_DECIMALS
     */
    public long prevClosePrice() {
        return Codec.getLongLE(buffer, offset + PREV_CLOSE_PRICE_OFFSET);
    }

    /**
     * Upper Circuit Limit Price
     *
     * @return the raw integer, the value times ten to the power of UPPER_CKT_LIMIT_DECIMALS
     */
    public long upperCktLimit() {
        return Codec.getLongLE(buffer, offset + UPPER_CKT_LIMIT_OFFSET);
    }

    /**
     * Lower Circuit Limit Price
     *
     * @return the raw integer, the value times ten to the power of LOWER_CKT_LIMIT_DECIMALS
     */
    public long lowerCktLimit() {
        return Codec.getLongLE(buffer, offset + LOWER_CKT_LIMIT_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", closePrice=").append(closePrice());
        builder.append(", prevClosePrice=").append(prevClosePrice());
        builder.append(", upperCktLimit=").append(upperCktLimit());
        builder.append(", lowerCktLimit=").append(lowerCktLimit());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
