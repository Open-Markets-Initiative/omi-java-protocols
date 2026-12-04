package omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.messages.application;

import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.MultiLegPriceModel;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.MultiLegReportingType;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.TradeCondition;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.enums.TrdType;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Codec;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Flyweight;
import omi.flyweights.eex.eexderivatives.eobi.fbe.v14_1.types.Message;

/**
 * Represents the TesTradeReport message from the Eobi protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TesTradeReport extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Tes Trade Report";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 72;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 0;

    /**
     * Where {@link #transactTime()} starts, from the message's start.
     */
    public static final int TRANSACT_TIME_OFFSET = 8;

    /**
     * Where {@link #lastQty()} starts, from the message's start.
     */
    public static final int LAST_QTY_OFFSET = 16;

    /**
     * The decimal places of {@link #lastQty()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_QTY_DECIMALS = 4;

    /**
     * Where {@link #lastPx()} starts, from the message's start.
     */
    public static final int LAST_PX_OFFSET = 24;

    /**
     * The decimal places of {@link #lastPx()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PX_DECIMALS = 8;

    /**
     * Where {@link #trdMatchId()} starts, from the message's start.
     */
    public static final int TRD_MATCH_ID_OFFSET = 32;

    /**
     * Where {@link #trdType()} starts, from the message's start.
     */
    public static final int TRD_TYPE_OFFSET = 36;

    /**
     * Where {@link #tradeCondition()} starts, from the message's start.
     */
    public static final int TRADE_CONDITION_OFFSET = 38;

    /**
     * Where {@link #multiLegReportingType()} starts, from the message's start.
     */
    public static final int MULTI_LEG_REPORTING_TYPE_OFFSET = 40;

    /**
     * Where {@link #multiLegPriceModel()} starts, from the message's start.
     */
    public static final int MULTI_LEG_PRICE_MODEL_OFFSET = 41;

    /**
     * Where {@link #nonDisclosedTradeVolume()} starts, from the message's start.
     */
    public static final int NON_DISCLOSED_TRADE_VOLUME_OFFSET = 48;

    /**
     * The decimal places of {@link #nonDisclosedTradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int NON_DISCLOSED_TRADE_VOLUME_DECIMALS = 4;

    /**
     * Where {@link #transBkdTime()} starts, from the message's start.
     */
    public static final int TRANS_BKD_TIME_OFFSET = 56;

    /**
     * Where {@link #numberOfBuySides()} starts, from the message's start.
     */
    public static final int NUMBER_OF_BUY_SIDES_OFFSET = 64;

    /**
     * Where {@link #numberOfSellSides()} starts, from the message's start.
     */
    public static final int NUMBER_OF_SELL_SIDES_OFFSET = 66;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TesTradeReport() {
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
     * Unique instrument identifier
     *
     * @return the value
     */
    public long securityId() {
        return Codec.getLongLE(buffer, offset + SECURITY_ID_OFFSET);
    }

    /**
     * Matching-engine transaction time in nanoseconds since Unix epoch
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactTime() {
        return Codec.getLongLE(buffer, offset + TRANSACT_TIME_OFFSET);
    }

    /**
     * Total executed matched quantity of this match event
     *
     * @return the raw integer, the value times ten to the power of LAST_QTY_DECIMALS
     */
    public long lastQty() {
        return Codec.getLongLE(buffer, offset + LAST_QTY_OFFSET);
    }

    /**
     * Last Px
     *
     * @return the raw integer, the value times ten to the power of LAST_PX_DECIMALS
     */
    public long lastPx() {
        return Codec.getLongLE(buffer, offset + LAST_PX_OFFSET);
    }

    /**
     * Trd Match Id
     *
     * @return the value
     */
    public long trdMatchId() {
        return Codec.getIntLE(buffer, offset + TRD_MATCH_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trd Type
     *
     * @return the value, or null when the protocol declares none for {@link #trdTypeRaw()}
     */
    public TrdType trdType() {
        return TrdType.get(trdTypeRaw());
    }

    /**
     * Trd Type
     *
     * @return the value as it was sent
     */
    public int trdTypeRaw() {
        return Codec.getShortLE(buffer, offset + TRD_TYPE_OFFSET) & 0xFFFF;
    }

    /**
     * Trade Condition
     *
     * @return the value, or null when the protocol declares none for {@link #tradeConditionRaw()}
     */
    public TradeCondition tradeCondition() {
        return TradeCondition.get(tradeConditionRaw());
    }

    /**
     * Trade Condition
     *
     * @return the value as it was sent
     */
    public int tradeConditionRaw() {
        return Codec.getShortLE(buffer, offset + TRADE_CONDITION_OFFSET) & 0xFFFF;
    }

    /**
     * Multi Leg Reporting Type
     *
     * @return the value, or null when the protocol declares none for {@link #multiLegReportingTypeRaw()}
     */
    public MultiLegReportingType multiLegReportingType() {
        return MultiLegReportingType.get(multiLegReportingTypeRaw());
    }

    /**
     * Multi Leg Reporting Type
     *
     * @return the value as it was sent
     */
    public short multiLegReportingTypeRaw() {
        return (short) (buffer.getByte(offset + MULTI_LEG_REPORTING_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Multi Leg Price Model
     *
     * @return the value, or null when the protocol declares none for {@link #multiLegPriceModelRaw()}
     */
    public MultiLegPriceModel multiLegPriceModel() {
        return MultiLegPriceModel.get(multiLegPriceModelRaw());
    }

    /**
     * Multi Leg Price Model
     *
     * @return the value as it was sent
     */
    public short multiLegPriceModelRaw() {
        return (short) (buffer.getByte(offset + MULTI_LEG_PRICE_MODEL_OFFSET) & 0xFF);
    }

    /**
     * Non Disclosed Trade Volume
     *
     * @return the raw integer, the value times ten to the power of NON_DISCLOSED_TRADE_VOLUME_DECIMALS
     */
    public long nonDisclosedTradeVolume() {
        return Codec.getLongLE(buffer, offset + NON_DISCLOSED_TRADE_VOLUME_OFFSET);
    }

    /**
     * Trans Bkd Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transBkdTime() {
        return Codec.getLongLE(buffer, offset + TRANS_BKD_TIME_OFFSET);
    }

    /**
     * Number Of Buy Sides
     *
     * @return the value
     */
    public int numberOfBuySides() {
        return Codec.getShortLE(buffer, offset + NUMBER_OF_BUY_SIDES_OFFSET) & 0xFFFF;
    }

    /**
     * Number Of Sell Sides
     *
     * @return the value
     */
    public int numberOfSellSides() {
        return Codec.getShortLE(buffer, offset + NUMBER_OF_SELL_SIDES_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securityId=").append(securityId());
        builder.append(", transactTime=").append(transactTime());
        builder.append(", lastQty=").append(lastQty());
        builder.append(", lastPx=").append(lastPx());
        builder.append(", trdMatchId=").append(trdMatchId());
        TrdType trdType = trdType();
        if (trdType == null) {
            builder.append(", trdType=").append(trdTypeRaw());
        }
        else {
            builder.append(", trdType=").append(trdType.name());
        }
        TradeCondition tradeCondition = tradeCondition();
        if (tradeCondition == null) {
            builder.append(", tradeCondition=").append(tradeConditionRaw());
        }
        else {
            builder.append(", tradeCondition=").append(tradeCondition.name());
        }
        MultiLegReportingType multiLegReportingType = multiLegReportingType();
        if (multiLegReportingType == null) {
            builder.append(", multiLegReportingType=").append(multiLegReportingTypeRaw());
        }
        else {
            builder.append(", multiLegReportingType=").append(multiLegReportingType.name());
        }
        MultiLegPriceModel multiLegPriceModel = multiLegPriceModel();
        if (multiLegPriceModel == null) {
            builder.append(", multiLegPriceModel=").append(multiLegPriceModelRaw());
        }
        else {
            builder.append(", multiLegPriceModel=").append(multiLegPriceModel.name());
        }
        builder.append(", nonDisclosedTradeVolume=").append(nonDisclosedTradeVolume());
        builder.append(", transBkdTime=").append(transBkdTime());
        builder.append(", numberOfBuySides=").append(numberOfBuySides());
        builder.append(", numberOfSellSides=").append(numberOfSellSides());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
