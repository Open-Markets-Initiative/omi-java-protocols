package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.messages.application;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityRequestType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.SecurityType;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Message;

/**
 * Represents the SecurityDefinitionRequestCreateFlexMessage message from the Bgw protocol.
 *
 * <p>
 * SecurityDefinitionRequest_CreateFlexMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SecurityDefinitionRequestCreateFlexMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Security Definition Request Create Flex Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 28;

    /**
     * Where {@link #securityReqId()} starts, from the message's start.
     */
    public static final int SECURITY_REQ_ID_OFFSET = 0;

    /**
     * Where {@link #securityRequestType()} starts, from the message's start.
     */
    public static final int SECURITY_REQUEST_TYPE_OFFSET = 4;

    /**
     * Where {@link #marketTypeId()} starts, from the message's start.
     */
    public static final int MARKET_TYPE_ID_OFFSET = 5;

    /**
     * Where {@link #securityType()} starts, from the message's start.
     */
    public static final int SECURITY_TYPE_OFFSET = 9;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 10;

    /**
     * Where {@link #productIDOptional()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OPTIONAL_OFFSET = 12;

    /**
     * Where {@link #symbolOptional()} starts, from the message's start.
     */
    public static final int SYMBOL_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #strikePrice()} starts, from the message's start.
     */
    public static final int STRIKE_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #strikePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int STRIKE_PRICE_DECIMALS = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SecurityDefinitionRequestCreateFlexMessage() {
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
     * securityReqID
     *
     * @return the value
     */
    public int securityReqId() {
        return Codec.getIntLE(buffer, offset + SECURITY_REQ_ID_OFFSET);
    }

    /**
     * securityRequestType
     *
     * @return the value, or null when the protocol declares none for {@link #securityRequestTypeRaw()}
     */
    public SecurityRequestType securityRequestType() {
        return SecurityRequestType.get(securityRequestTypeRaw());
    }

    /**
     * securityRequestType
     *
     * @return the value as it was sent
     */
    public short securityRequestTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * marketTypeID
     *
     * @return the value
     */
    public int marketTypeId() {
        return Codec.getIntLE(buffer, offset + MARKET_TYPE_ID_OFFSET);
    }

    /**
     * securityType
     *
     * @return the value, or null when the protocol declares none for {@link #securityTypeRaw()}
     */
    public SecurityType securityType() {
        return SecurityType.get(securityTypeRaw());
    }

    /**
     * securityType
     *
     * @return the value as it was sent
     */
    public short securityTypeRaw() {
        return (short) (buffer.getByte(offset + SECURITY_TYPE_OFFSET) & 0xFF);
    }

    /**
     * maturityDate
     *
     * @return the value
     */
    public int maturityDate() {
        return Codec.getShortLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * productID
     *
     * @return the value
     */
    public int productIDOptional() {
        return Codec.getIntLE(buffer, offset + PRODUCT_ID_OPTIONAL_OFFSET);
    }

    /**
     * symbol
     *
     * @return the value
     */
    public int symbolOptional() {
        return Codec.getIntLE(buffer, offset + SYMBOL_OPTIONAL_OFFSET);
    }

    /**
     * strikePrice
     *
     * @return the raw integer, the value times ten to the power of STRIKE_PRICE_DECIMALS
     */
    public long strikePrice() {
        return Codec.getLongLE(buffer, offset + STRIKE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityReqId=").append(securityReqId());
        SecurityRequestType securityRequestType = securityRequestType();
        if (securityRequestType == null) {
            builder.append(", securityRequestType=").append(securityRequestTypeRaw());
        }
        else {
            builder.append(", securityRequestType=").append(securityRequestType.name());
        }
        builder.append(", marketTypeId=").append(marketTypeId());
        SecurityType securityType = securityType();
        if (securityType == null) {
            builder.append(", securityType=").append(securityTypeRaw());
        }
        else {
            builder.append(", securityType=").append(securityType.name());
        }
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", productIDOptional=").append(productIDOptional());
        builder.append(", symbolOptional=").append(symbolOptional());
        builder.append(", strikePrice=").append(strikePrice());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
