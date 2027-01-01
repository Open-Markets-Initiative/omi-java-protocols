package omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.messages.application;

import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.CustOrderCapacity;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.DisplayMethod;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.OrdType;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.OrderCapacity;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.PegPriceType;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.RepriceBehavior;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.RepriceFrequency;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.ReserveReplenishTiming;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.SelfTradePrevention;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.Side;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.enums.TimeInForce;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.types.Codec;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.types.Flyweight;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.types.Message;
import omi.flyweights.ltse.ltseequities.memo.sbe.v1_12.types.TextView;

/**
 * Represents the NewOrderSingleMessage message from the Memo protocol.
 *
 * <p>
 * NewOrderSingleMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class NewOrderSingleMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "New Order Single Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 100;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 0;

    /**
     * Where {@link #mpidOptional()} starts, from the message's start.
     */
    public static final int MPID_OPTIONAL_OFFSET = 16;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 20;

    /**
     * Where {@link #symbolSfx()} starts, from the message's start.
     */
    public static final int SYMBOL_SFX_OFFSET = 26;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 32;

    /**
     * Where {@link #orderQty()} starts, from the message's start.
     */
    public static final int ORDER_QTY_OFFSET = 33;

    /**
     * Where {@link #ordType()} starts, from the message's start.
     */
    public static final int ORD_TYPE_OFFSET = 37;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 6;

    /**
     * Where {@link #timeInForce()} starts, from the message's start.
     */
    public static final int TIME_IN_FORCE_OFFSET = 46;

    /**
     * Where {@link #orderCapacity()} starts, from the message's start.
     */
    public static final int ORDER_CAPACITY_OFFSET = 47;

    /**
     * Where {@link #custOrderCapacity()} starts, from the message's start.
     */
    public static final int CUST_ORDER_CAPACITY_OFFSET = 48;

    /**
     * Where {@link #execInst()} starts, from the message's start.
     */
    public static final int EXEC_INST_OFFSET = 49;

    /**
     * Where {@link #pegOffsetValue()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_OFFSET = 51;

    /**
     * The decimal places of {@link #pegOffsetValue()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_OFFSET_VALUE_DECIMALS = 6;

    /**
     * Where {@link #pegPriceType()} starts, from the message's start.
     */
    public static final int PEG_PRICE_TYPE_OFFSET = 59;

    /**
     * Where {@link #expireTime()} starts, from the message's start.
     */
    public static final int EXPIRE_TIME_OFFSET = 60;

    /**
     * Where {@link #minQty()} starts, from the message's start.
     */
    public static final int MIN_QTY_OFFSET = 68;

    /**
     * Where {@link #displayQty()} starts, from the message's start.
     */
    public static final int DISPLAY_QTY_OFFSET = 72;

    /**
     * Where {@link #displayMethod()} starts, from the message's start.
     */
    public static final int DISPLAY_METHOD_OFFSET = 76;

    /**
     * Where {@link #reserveReplenishTiming()} starts, from the message's start.
     */
    public static final int RESERVE_REPLENISH_TIMING_OFFSET = 77;

    /**
     * Where {@link #displayMinIncr()} starts, from the message's start.
     */
    public static final int DISPLAY_MIN_INCR_OFFSET = 78;

    /**
     * Where {@link #locateReqd()} starts, from the message's start.
     */
    public static final int LOCATE_REQD_OFFSET = 82;

    /**
     * Where {@link #repriceFrequency()} starts, from the message's start.
     */
    public static final int REPRICE_FREQUENCY_OFFSET = 83;

    /**
     * Where {@link #repriceBehavior()} starts, from the message's start.
     */
    public static final int REPRICE_BEHAVIOR_OFFSET = 84;

    /**
     * Where {@link #cancelGroupId()} starts, from the message's start.
     */
    public static final int CANCEL_GROUP_ID_OFFSET = 85;

    /**
     * Where {@link #stpGroupId()} starts, from the message's start.
     */
    public static final int STP_GROUP_ID_OFFSET = 87;

    /**
     * Where {@link #selfTradePrevention()} starts, from the message's start.
     */
    public static final int SELF_TRADE_PREVENTION_OFFSET = 89;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 90;

    /**
     * Where {@link #linkIdOptional()} starts, from the message's start.
     */
    public static final int LINK_ID_OPTIONAL_OFFSET = 92;

    /**
     * Where {@link #locateBrokerOptional()} starts, from the message's start.
     */
    public static final int LOCATE_BROKER_OPTIONAL_OFFSET = 96;

    private final TextView clordidView = new TextView(16, (byte) '\u0000', false, true);

    private final TextView mpidOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView symbolView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView symbolSfxView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView linkIdOptionalView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView locateBrokerOptionalView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public NewOrderSingleMessage() {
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
     * ClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * MPID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpidOptional() {
        return mpidOptionalView.wrap(buffer, offset + MPID_OPTIONAL_OFFSET);
    }

    /**
     * MPID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * SymbolSfx
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbolSfx() {
        return symbolSfxView.wrap(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * SymbolSfx
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolSfxRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_SFX_OFFSET);
    }

    /**
     * Side
     *
     * @return the value, or null when the protocol declares none for {@link #sideRaw()}
     */
    public Side side() {
        return Side.get(sideRaw());
    }

    /**
     * Side
     *
     * @return the value as it was sent
     */
    public char sideRaw() {
        return (char) (buffer.getByte(offset + SIDE_OFFSET) & 0xFF);
    }

    /**
     * OrderQty
     *
     * @return the value
     */
    public long orderQty() {
        return Codec.getIntBE(buffer, offset + ORDER_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * OrdType
     *
     * @return the value, or null when the protocol declares none for {@link #ordTypeRaw()}
     */
    public OrdType ordType() {
        return OrdType.get(ordTypeRaw());
    }

    /**
     * OrdType
     *
     * @return the value as it was sent
     */
    public char ordTypeRaw() {
        return (char) (buffer.getByte(offset + ORD_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Price
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongBE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * TimeInForce
     *
     * @return the value, or null when the protocol declares none for {@link #timeInForceRaw()}
     */
    public TimeInForce timeInForce() {
        return TimeInForce.get(timeInForceRaw());
    }

    /**
     * TimeInForce
     *
     * @return the value as it was sent
     */
    public char timeInForceRaw() {
        return (char) (buffer.getByte(offset + TIME_IN_FORCE_OFFSET) & 0xFF);
    }

    /**
     * OrderCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #orderCapacityRaw()}
     */
    public OrderCapacity orderCapacity() {
        return OrderCapacity.get(orderCapacityRaw());
    }

    /**
     * OrderCapacity
     *
     * @return the value as it was sent
     */
    public char orderCapacityRaw() {
        return (char) (buffer.getByte(offset + ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * CustOrderCapacity
     *
     * @return the value, or null when the protocol declares none for {@link #custOrderCapacityRaw()}
     */
    public CustOrderCapacity custOrderCapacity() {
        return CustOrderCapacity.get(custOrderCapacityRaw());
    }

    /**
     * CustOrderCapacity
     *
     * @return the value as it was sent
     */
    public short custOrderCapacityRaw() {
        return (short) (buffer.getByte(offset + CUST_ORDER_CAPACITY_OFFSET) & 0xFF);
    }

    /**
     * ExecInstType bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short execInst() {
        return Codec.getShortBE(buffer, offset + EXEC_INST_OFFSET);
    }

    /**
     * ParticipateDoNotInitiate
     *
     * @return bit 0 of {@link #execInst()}
     */
    public boolean execInstParticipateDoNotInitiate() {
        return (execInst() & 1L) != 0L;
    }

    /**
     * IntermarketSweep
     *
     * @return bit 1 of {@link #execInst()}
     */
    public boolean execInstIntermarketSweep() {
        return ((execInst() >>> 1) & 1L) != 0L;
    }

    /**
     * ExternalRoutingNotAllowed
     *
     * @return bit 2 of {@link #execInst()}
     */
    public boolean execInstExternalRoutingNotAllowed() {
        return ((execInst() >>> 2) & 1L) != 0L;
    }

    /**
     * 13 reserved bits
     *
     * @return bits 3 through 15 of {@link #execInst()}
     */
    public int execInstReserved4To() {
        return (int) ((execInst() >>> 3) & 0x1FFFL);
    }

    /**
     * PegOffsetValue
     *
     * @return the raw integer, the value times ten to the power of PEG_OFFSET_VALUE_DECIMALS
     */
    public long pegOffsetValue() {
        return Codec.getLongBE(buffer, offset + PEG_OFFSET_VALUE_OFFSET);
    }

    /**
     * PegPriceType
     *
     * @return the value, or null when the protocol declares none for {@link #pegPriceTypeRaw()}
     */
    public PegPriceType pegPriceType() {
        return PegPriceType.get(pegPriceTypeRaw());
    }

    /**
     * PegPriceType
     *
     * @return the value as it was sent
     */
    public short pegPriceTypeRaw() {
        return (short) (buffer.getByte(offset + PEG_PRICE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * ExpireTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long expireTime() {
        return Codec.getLongBE(buffer, offset + EXPIRE_TIME_OFFSET);
    }

    /**
     * MinQty
     *
     * @return the value
     */
    public long minQty() {
        return Codec.getIntBE(buffer, offset + MIN_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * DisplayQty
     *
     * @return the value
     */
    public long displayQty() {
        return Codec.getIntBE(buffer, offset + DISPLAY_QTY_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * DisplayMethod
     *
     * @return the value, or null when the protocol declares none for {@link #displayMethodRaw()}
     */
    public DisplayMethod displayMethod() {
        return DisplayMethod.get(displayMethodRaw());
    }

    /**
     * DisplayMethod
     *
     * @return the value as it was sent
     */
    public char displayMethodRaw() {
        return (char) (buffer.getByte(offset + DISPLAY_METHOD_OFFSET) & 0xFF);
    }

    /**
     * ReserveReplenishTiming
     *
     * @return the value, or null when the protocol declares none for {@link #reserveReplenishTimingRaw()}
     */
    public ReserveReplenishTiming reserveReplenishTiming() {
        return ReserveReplenishTiming.get(reserveReplenishTimingRaw());
    }

    /**
     * ReserveReplenishTiming
     *
     * @return the value as it was sent
     */
    public short reserveReplenishTimingRaw() {
        return (short) (buffer.getByte(offset + RESERVE_REPLENISH_TIMING_OFFSET) & 0xFF);
    }

    /**
     * DisplayMinIncr
     *
     * @return the value
     */
    public long displayMinIncr() {
        return Codec.getIntBE(buffer, offset + DISPLAY_MIN_INCR_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * LocateReqd
     *
     * @return the character
     */
    public char locateReqd() {
        return (char) (buffer.getByte(offset + LOCATE_REQD_OFFSET) & 0xFF);
    }

    /**
     * RepriceFrequency
     *
     * @return the value, or null when the protocol declares none for {@link #repriceFrequencyRaw()}
     */
    public RepriceFrequency repriceFrequency() {
        return RepriceFrequency.get(repriceFrequencyRaw());
    }

    /**
     * RepriceFrequency
     *
     * @return the value as it was sent
     */
    public short repriceFrequencyRaw() {
        return (short) (buffer.getByte(offset + REPRICE_FREQUENCY_OFFSET) & 0xFF);
    }

    /**
     * RepriceBehavior
     *
     * @return the value, or null when the protocol declares none for {@link #repriceBehaviorRaw()}
     */
    public RepriceBehavior repriceBehavior() {
        return RepriceBehavior.get(repriceBehaviorRaw());
    }

    /**
     * RepriceBehavior
     *
     * @return the value as it was sent
     */
    public short repriceBehaviorRaw() {
        return (short) (buffer.getByte(offset + REPRICE_BEHAVIOR_OFFSET) & 0xFF);
    }

    /**
     * CancelGroupId
     *
     * @return the value
     */
    public int cancelGroupId() {
        return Codec.getShortBE(buffer, offset + CANCEL_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * StpGroupId
     *
     * @return the value
     */
    public int stpGroupId() {
        return Codec.getShortBE(buffer, offset + STP_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * SelfTradePrevention
     *
     * @return the value, or null when the protocol declares none for {@link #selfTradePreventionRaw()}
     */
    public SelfTradePrevention selfTradePrevention() {
        return SelfTradePrevention.get(selfTradePreventionRaw());
    }

    /**
     * SelfTradePrevention
     *
     * @return the value as it was sent
     */
    public short selfTradePreventionRaw() {
        return (short) (buffer.getByte(offset + SELF_TRADE_PREVENTION_OFFSET) & 0xFF);
    }

    /**
     * RiskGroupId
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortBE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * LnkId
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView linkIdOptional() {
        return linkIdOptionalView.wrap(buffer, offset + LINK_ID_OPTIONAL_OFFSET);
    }

    /**
     * LnkId
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long linkIdOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + LINK_ID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * LocateBroker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView locateBrokerOptional() {
        return locateBrokerOptionalView.wrap(buffer, offset + LOCATE_BROKER_OPTIONAL_OFFSET);
    }

    /**
     * LocateBroker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long locateBrokerOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + LOCATE_BROKER_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clordid=").append(clordid());
        builder.append(", mpidOptional=").append(mpidOptional());
        builder.append(", symbol=").append(symbol());
        builder.append(", symbolSfx=").append(symbolSfx());
        Side side = side();
        if (side == null) {
            builder.append(", side=").append(sideRaw());
        }
        else {
            builder.append(", side=").append(side.name());
        }
        builder.append(", orderQty=").append(orderQty());
        OrdType ordType = ordType();
        if (ordType == null) {
            builder.append(", ordType=").append(ordTypeRaw());
        }
        else {
            builder.append(", ordType=").append(ordType.name());
        }
        builder.append(", price=").append(price());
        TimeInForce timeInForce = timeInForce();
        if (timeInForce == null) {
            builder.append(", timeInForce=").append(timeInForceRaw());
        }
        else {
            builder.append(", timeInForce=").append(timeInForce.name());
        }
        OrderCapacity orderCapacity = orderCapacity();
        if (orderCapacity == null) {
            builder.append(", orderCapacity=").append(orderCapacityRaw());
        }
        else {
            builder.append(", orderCapacity=").append(orderCapacity.name());
        }
        CustOrderCapacity custOrderCapacity = custOrderCapacity();
        if (custOrderCapacity == null) {
            builder.append(", custOrderCapacity=").append(custOrderCapacityRaw());
        }
        else {
            builder.append(", custOrderCapacity=").append(custOrderCapacity.name());
        }
        builder.append(", execInst=").append(execInst());
        builder.append(", pegOffsetValue=").append(pegOffsetValue());
        PegPriceType pegPriceType = pegPriceType();
        if (pegPriceType == null) {
            builder.append(", pegPriceType=").append(pegPriceTypeRaw());
        }
        else {
            builder.append(", pegPriceType=").append(pegPriceType.name());
        }
        builder.append(", expireTime=").append(expireTime());
        builder.append(", minQty=").append(minQty());
        builder.append(", displayQty=").append(displayQty());
        DisplayMethod displayMethod = displayMethod();
        if (displayMethod == null) {
            builder.append(", displayMethod=").append(displayMethodRaw());
        }
        else {
            builder.append(", displayMethod=").append(displayMethod.name());
        }
        ReserveReplenishTiming reserveReplenishTiming = reserveReplenishTiming();
        if (reserveReplenishTiming == null) {
            builder.append(", reserveReplenishTiming=").append(reserveReplenishTimingRaw());
        }
        else {
            builder.append(", reserveReplenishTiming=").append(reserveReplenishTiming.name());
        }
        builder.append(", displayMinIncr=").append(displayMinIncr());
        builder.append(", locateReqd=").append(locateReqd());
        RepriceFrequency repriceFrequency = repriceFrequency();
        if (repriceFrequency == null) {
            builder.append(", repriceFrequency=").append(repriceFrequencyRaw());
        }
        else {
            builder.append(", repriceFrequency=").append(repriceFrequency.name());
        }
        RepriceBehavior repriceBehavior = repriceBehavior();
        if (repriceBehavior == null) {
            builder.append(", repriceBehavior=").append(repriceBehaviorRaw());
        }
        else {
            builder.append(", repriceBehavior=").append(repriceBehavior.name());
        }
        builder.append(", cancelGroupId=").append(cancelGroupId());
        builder.append(", stpGroupId=").append(stpGroupId());
        SelfTradePrevention selfTradePrevention = selfTradePrevention();
        if (selfTradePrevention == null) {
            builder.append(", selfTradePrevention=").append(selfTradePreventionRaw());
        }
        else {
            builder.append(", selfTradePrevention=").append(selfTradePrevention.name());
        }
        builder.append(", riskGroupId=").append(riskGroupId());
        builder.append(", linkIdOptional=").append(linkIdOptional());
        builder.append(", locateBrokerOptional=").append(locateBrokerOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
