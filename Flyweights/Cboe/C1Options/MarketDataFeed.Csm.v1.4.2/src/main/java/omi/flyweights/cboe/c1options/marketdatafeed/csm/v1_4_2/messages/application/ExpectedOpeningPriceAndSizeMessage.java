package omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.messages.application;

import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums.EopType;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.enums.LegalMarket;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Codec;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Flyweight;
import omi.flyweights.cboe.c1options.marketdatafeed.csm.v1_4_2.types.Message;

/**
 * Represents the ExpectedOpeningPriceAndSizeMessage message from the MarketDataFeed protocol.
 *
 * <p>
 * The EOP message contains expected opening price and size information for a security.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExpectedOpeningPriceAndSizeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Expected Opening Price And Size Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #classKey()} starts, from the message's start.
     */
    public static final int CLASS_KEY_OFFSET = 0;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 4;

    /**
     * Where {@link #eopExponent()} starts, from the message's start.
     */
    public static final int EOP_EXPONENT_OFFSET = 8;

    /**
     * Where {@link #eopMantissa()} starts, from the message's start.
     */
    public static final int EOP_MANTISSA_OFFSET = 9;

    /**
     * Where {@link #eos()} starts, from the message's start.
     */
    public static final int EOS_OFFSET = 13;

    /**
     * Where {@link #eopType()} starts, from the message's start.
     */
    public static final int EOP_TYPE_OFFSET = 17;

    /**
     * Where {@link #legalMarket()} starts, from the message's start.
     */
    public static final int LEGAL_MARKET_OFFSET = 18;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExpectedOpeningPriceAndSizeMessage() {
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
     * Class key
     *
     * @return the value
     */
    public long classKey() {
        return Codec.getIntBE(buffer, offset + CLASS_KEY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Product key
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getIntBE(buffer, offset + SECURITY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The expected opening price
     *
     * @return the value
     */
    public byte eopExponent() {
        return buffer.getByte(offset + EOP_EXPONENT_OFFSET);
    }

    /**
     * The expected opening price
     *
     * @return the value
     */
    public int eopMantissa() {
        return Codec.getIntBE(buffer, offset + EOP_MANTISSA_OFFSET);
    }

    /**
     * The expected opening size
     *
     * @return the value
     */
    public long eos() {
        return Codec.getIntBE(buffer, offset + EOS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Eop Type
     *
     * @return the value, or null when the protocol declares none for {@link #eopTypeRaw()}
     */
    public EopType eopType() {
        return EopType.get(eopTypeRaw());
    }

    /**
     * Eop Type
     *
     * @return the value as it was sent
     */
    public short eopTypeRaw() {
        return (short) (buffer.getByte(offset + EOP_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Legal Market
     *
     * @return the value, or null when the protocol declares none for {@link #legalMarketRaw()}
     */
    public LegalMarket legalMarket() {
        return LegalMarket.get(legalMarketRaw());
    }

    /**
     * Legal Market
     *
     * @return the value as it was sent
     */
    public short legalMarketRaw() {
        return (short) (buffer.getByte(offset + LEGAL_MARKET_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("classKey=").append(classKey());
        builder.append(", securityId=").append(securityId());
        builder.append(", eopExponent=").append(eopExponent());
        builder.append(", eopMantissa=").append(eopMantissa());
        builder.append(", eos=").append(eos());
        EopType eopType = eopType();
        if (eopType == null) {
            builder.append(", eopType=").append(eopTypeRaw());
        }
        else {
            builder.append(", eopType=").append(eopType.name());
        }
        LegalMarket legalMarket = legalMarket();
        if (legalMarket == null) {
            builder.append(", legalMarket=").append(legalMarketRaw());
        }
        else {
            builder.append(", legalMarket=").append(legalMarket.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
