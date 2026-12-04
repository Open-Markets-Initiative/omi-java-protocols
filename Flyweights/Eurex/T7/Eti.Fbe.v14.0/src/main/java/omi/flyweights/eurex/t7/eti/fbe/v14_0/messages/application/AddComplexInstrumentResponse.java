package omi.flyweights.eurex.t7.eti.fbe.v14_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ImpliedMarketIndicator;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.LastFragment;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.MultilegModel;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.InstrmtLegGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.groups.InstrmtLegGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v14_0.types.Message;

/**
 * Represents the AddComplexInstrumentResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddComplexInstrumentResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Complex Instrument Response";

    /**
     * The least length of the message in bytes, with no Instrmt Leg Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 122;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #trdRegTsTimeIn()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_IN_OFFSET = 10;

    /**
     * Where {@link #trdRegTsTimeOut()} starts, from the message's start.
     */
    public static final int TRD_REG_TS_TIME_OUT_OFFSET = 18;

    /**
     * Where {@link #responseIn()} starts, from the message's start.
     */
    public static final int RESPONSE_IN_OFFSET = 26;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 34;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 42;

    /**
     * Where {@link #lastFragment()} starts, from the message's start.
     */
    public static final int LAST_FRAGMENT_OFFSET = 46;

    /**
     * Where {@link #lowLimitPrice()} starts, from the message's start.
     */
    public static final int LOW_LIMIT_PRICE_OFFSET = 50;

    /**
     * The decimal places of {@link #lowLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #highLimitPrice()} starts, from the message's start.
     */
    public static final int HIGH_LIMIT_PRICE_OFFSET = 58;

    /**
     * The decimal places of {@link #highLimitPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_LIMIT_PRICE_DECIMALS = 8;

    /**
     * Where {@link #relatedPx()} starts, from the message's start.
     */
    public static final int RELATED_PX_OFFSET = 66;

    /**
     * The decimal places of {@link #relatedPx()}: its raw integer is the value times ten to this power.
     */
    public static final int RELATED_PX_DECIMALS = 8;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 74;

    /**
     * Where {@link #lastUpdateTime()} starts, from the message's start.
     */
    public static final int LAST_UPDATE_TIME_OFFSET = 82;

    /**
     * Where {@link #securityResponseId()} starts, from the message's start.
     */
    public static final int SECURITY_RESPONSE_ID_OFFSET = 90;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 98;

    /**
     * Where {@link #numberOfSecurities()} starts, from the message's start.
     */
    public static final int NUMBER_OF_SECURITIES_OFFSET = 102;

    /**
     * Where {@link #securitySubType()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OFFSET = 106;

    /**
     * Where {@link #quantityScalingFactor()} starts, from the message's start.
     */
    public static final int QUANTITY_SCALING_FACTOR_OFFSET = 110;

    /**
     * Where {@link #multilegModel()} starts, from the message's start.
     */
    public static final int MULTILEG_MODEL_OFFSET = 112;

    /**
     * Where {@link #impliedMarketIndicator()} starts, from the message's start.
     */
    public static final int IMPLIED_MARKET_INDICATOR_OFFSET = 113;

    /**
     * Where {@link #productComplex()} starts, from the message's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 114;

    /**
     * Where {@link #noLegOnbooks()} starts, from the message's start.
     */
    public static final int NO_LEG_ONBOOKS_OFFSET = 115;

    /**
     * Where {@link #instrmtLegGrpComp()} starts, from the message's start.
     */
    public static final int INSTRMT_LEG_GRP_COMP_OFFSET = 122;

    private final InstrmtLegGrpCompList instrmtLegGrpCompList = new InstrmtLegGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddComplexInstrumentResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Instrmt Leg Grp Comp entries as {@link #noLegOnbooks()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = INSTRMT_LEG_GRP_COMP_OFFSET + (long) noLegOnbooks() * InstrmtLegGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Trd Reg Ts Time In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeIn() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_IN_OFFSET);
    }

    /**
     * Trd Reg Ts Time Out
     *
     * @return nanoseconds since the Unix epoch
     */
    public long trdRegTsTimeOut() {
        return Codec.getLongLE(buffer, offset + TRD_REG_TS_TIME_OUT_OFFSET);
    }

    /**
     * Response In
     *
     * @return nanoseconds since the Unix epoch
     */
    public long responseIn() {
        return Codec.getLongLE(buffer, offset + RESPONSE_IN_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Last Fragment
     *
     * @return the value, or null when the protocol declares none for {@link #lastFragmentRaw()}
     */
    public LastFragment lastFragment() {
        return LastFragment.get(lastFragmentRaw());
    }

    /**
     * Last Fragment
     *
     * @return the value as it was sent
     */
    public short lastFragmentRaw() {
        return (short) (buffer.getByte(offset + LAST_FRAGMENT_OFFSET) & 0xFF);
    }

    /**
     * Low Limit Price
     *
     * @return the raw integer, the value times ten to the power of LOW_LIMIT_PRICE_DECIMALS
     */
    public long lowLimitPrice() {
        return Codec.getLongLE(buffer, offset + LOW_LIMIT_PRICE_OFFSET);
    }

    /**
     * High Limit Price
     *
     * @return the raw integer, the value times ten to the power of HIGH_LIMIT_PRICE_DECIMALS
     */
    public long highLimitPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_LIMIT_PRICE_OFFSET);
    }

    /**
     * Related Px
     *
     * @return the raw integer, the value times ten to the power of RELATED_PX_DECIMALS
     */
    public long relatedPx() {
        return Codec.getLongLE(buffer, offset + RELATED_PX_OFFSET);
    }

    /**
     * Security Id
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Last Update Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastUpdateTime() {
        return Codec.getLongLE(buffer, offset + LAST_UPDATE_TIME_OFFSET);
    }

    /**
     * Security Response Id
     *
     * @return nanoseconds since the Unix epoch
     */
    public long securityResponseId() {
        return Codec.getLongLE(buffer, offset + SECURITY_RESPONSE_ID_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Number Of Securities
     *
     * @return the value
     */
    public int numberOfSecurities() {
        return Codec.getIntLE(buffer, offset + NUMBER_OF_SECURITIES_OFFSET);
    }

    /**
     * Security Sub Type
     *
     * @return the value
     */
    public int securitySubType() {
        return Codec.getIntLE(buffer, offset + SECURITY_SUB_TYPE_OFFSET);
    }

    /**
     * Quantity Scaling Factor
     *
     * @return the value
     */
    public int quantityScalingFactor() {
        return Codec.getShortLE(buffer, offset + QUANTITY_SCALING_FACTOR_OFFSET) & 0xFFFF;
    }

    /**
     * Multileg Model
     *
     * @return the value, or null when the protocol declares none for {@link #multilegModelRaw()}
     */
    public MultilegModel multilegModel() {
        return MultilegModel.get(multilegModelRaw());
    }

    /**
     * Multileg Model
     *
     * @return the value as it was sent
     */
    public short multilegModelRaw() {
        return (short) (buffer.getByte(offset + MULTILEG_MODEL_OFFSET) & 0xFF);
    }

    /**
     * Implied Market Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #impliedMarketIndicatorRaw()}
     */
    public ImpliedMarketIndicator impliedMarketIndicator() {
        return ImpliedMarketIndicator.get(impliedMarketIndicatorRaw());
    }

    /**
     * Implied Market Indicator
     *
     * @return the value as it was sent
     */
    public short impliedMarketIndicatorRaw() {
        return (short) (buffer.getByte(offset + IMPLIED_MARKET_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Product Complex
     *
     * @return the value, or null when the protocol declares none for {@link #productComplexRaw()}
     */
    public ProductComplex productComplex() {
        return ProductComplex.get(productComplexRaw());
    }

    /**
     * Product Complex
     *
     * @return the value as it was sent
     */
    public short productComplexRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_COMPLEX_OFFSET) & 0xFF);
    }

    /**
     * No Leg Onbooks
     *
     * @return the value
     */
    public short noLegOnbooks() {
        return (short) (buffer.getByte(offset + NO_LEG_ONBOOKS_OFFSET) & 0xFF);
    }

    /**
     * Instrmt Leg Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLegOnbooks()} counts
     */
    public InstrmtLegGrpCompList instrmtLegGrpComp() {
        return instrmtLegGrpCompList.wrap(buffer, offset + INSTRMT_LEG_GRP_COMP_OFFSET, (int) noLegOnbooks());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", trdRegTsTimeIn=").append(trdRegTsTimeIn());
        builder.append(", trdRegTsTimeOut=").append(trdRegTsTimeOut());
        builder.append(", responseIn=").append(responseIn());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        LastFragment lastFragment = lastFragment();
        if (lastFragment == null) {
            builder.append(", lastFragment=").append(lastFragmentRaw());
        }
        else {
            builder.append(", lastFragment=").append(lastFragment.name());
        }
        builder.append(", lowLimitPrice=").append(lowLimitPrice());
        builder.append(", highLimitPrice=").append(highLimitPrice());
        builder.append(", relatedPx=").append(relatedPx());
        builder.append(", securityId=").append(securityId());
        builder.append(", lastUpdateTime=").append(lastUpdateTime());
        builder.append(", securityResponseId=").append(securityResponseId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", numberOfSecurities=").append(numberOfSecurities());
        builder.append(", securitySubType=").append(securitySubType());
        builder.append(", quantityScalingFactor=").append(quantityScalingFactor());
        MultilegModel multilegModel = multilegModel();
        if (multilegModel == null) {
            builder.append(", multilegModel=").append(multilegModelRaw());
        }
        else {
            builder.append(", multilegModel=").append(multilegModel.name());
        }
        ImpliedMarketIndicator impliedMarketIndicator = impliedMarketIndicator();
        if (impliedMarketIndicator == null) {
            builder.append(", impliedMarketIndicator=").append(impliedMarketIndicatorRaw());
        }
        else {
            builder.append(", impliedMarketIndicator=").append(impliedMarketIndicator.name());
        }
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        builder.append(", noLegOnbooks=").append(noLegOnbooks());
        builder.append(", instrmtLegGrpComp=[");
        InstrmtLegGrpCompList entries = instrmtLegGrpComp();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
