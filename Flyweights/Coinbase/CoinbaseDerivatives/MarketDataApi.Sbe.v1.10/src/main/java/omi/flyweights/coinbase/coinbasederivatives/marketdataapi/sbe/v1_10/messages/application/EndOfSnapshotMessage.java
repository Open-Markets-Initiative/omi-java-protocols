package omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.messages.application;

import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Codec;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Flyweight;
import omi.flyweights.coinbase.coinbasederivatives.marketdataapi.sbe.v1_10.types.Message;

/**
 * Represents the EndOfSnapshotMessage message from the MarketDataApi protocol.
 *
 * <p>
 * EndOfSnapshotMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EndOfSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "End Of Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 216;

    /**
     * Where {@link #snapshotSeqNum()} starts, from the message's start.
     */
    public static final int SNAPSHOT_SEQ_NUM_OFFSET = 0;

    /**
     * Where {@link #tradeVolume()} starts, from the message's start.
     */
    public static final int TRADE_VOLUME_OFFSET = 2;

    /**
     * Where {@link #indicativeOpenPrice()} starts, from the message's start.
     */
    public static final int INDICATIVE_OPEN_PRICE_OFFSET = 6;

    /**
     * The decimal places of {@link #indicativeOpenPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int INDICATIVE_OPEN_PRICE_DECIMALS = 9;

    /**
     * Where {@link #dayOpenPrice()} starts, from the message's start.
     */
    public static final int DAY_OPEN_PRICE_OFFSET = 14;

    /**
     * The decimal places of {@link #dayOpenPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int DAY_OPEN_PRICE_DECIMALS = 9;

    /**
     * Where {@link #closePrice()} starts, from the message's start.
     */
    public static final int CLOSE_PRICE_OFFSET = 22;

    /**
     * The decimal places of {@link #closePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CLOSE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 30;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 9;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 38;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 9;

    /**
     * Where {@link #vwapPriceOptional()} starts, from the message's start.
     */
    public static final int VWAP_PRICE_OPTIONAL_OFFSET = 46;

    /**
     * The decimal places of {@link #vwapPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int VWAP_PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #settlementPrice()} starts, from the message's start.
     */
    public static final int SETTLEMENT_PRICE_OFFSET = 54;

    /**
     * The decimal places of {@link #settlementPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int SETTLEMENT_PRICE_DECIMALS = 9;

    /**
     * Where {@link #lastTradePrice()} starts, from the message's start.
     */
    public static final int LAST_TRADE_PRICE_OFFSET = 62;

    /**
     * The decimal places of {@link #lastTradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_TRADE_PRICE_DECIMALS = 9;

    /**
     * Where {@link #lastTradeTime()} starts, from the message's start.
     */
    public static final int LAST_TRADE_TIME_OFFSET = 70;

    /**
     * Where {@link #bestBidImpliedPrice()} starts, from the message's start.
     */
    public static final int BEST_BID_IMPLIED_PRICE_OFFSET = 78;

    /**
     * The decimal places of {@link #bestBidImpliedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_BID_IMPLIED_PRICE_DECIMALS = 9;

    /**
     * Where {@link #bestAskImpliedPrice()} starts, from the message's start.
     */
    public static final int BEST_ASK_IMPLIED_PRICE_OFFSET = 86;

    /**
     * The decimal places of {@link #bestAskImpliedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int BEST_ASK_IMPLIED_PRICE_DECIMALS = 9;

    /**
     * Where {@link #nextBidImpliedPrice()} starts, from the message's start.
     */
    public static final int NEXT_BID_IMPLIED_PRICE_OFFSET = 94;

    /**
     * The decimal places of {@link #nextBidImpliedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEXT_BID_IMPLIED_PRICE_DECIMALS = 9;

    /**
     * Where {@link #nextAskImpliedPrice()} starts, from the message's start.
     */
    public static final int NEXT_ASK_IMPLIED_PRICE_OFFSET = 102;

    /**
     * The decimal places of {@link #nextAskImpliedPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NEXT_ASK_IMPLIED_PRICE_DECIMALS = 9;

    /**
     * Where {@link #limitDownPrice()} starts, from the message's start.
     */
    public static final int LIMIT_DOWN_PRICE_OFFSET = 110;

    /**
     * The decimal places of {@link #limitDownPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_DOWN_PRICE_DECIMALS = 9;

    /**
     * Where {@link #limitUpPrice()} starts, from the message's start.
     */
    public static final int LIMIT_UP_PRICE_OFFSET = 118;

    /**
     * The decimal places of {@link #limitUpPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LIMIT_UP_PRICE_DECIMALS = 9;

    /**
     * Where {@link #lastTradeQty()} starts, from the message's start.
     */
    public static final int LAST_TRADE_QTY_OFFSET = 126;

    /**
     * Where {@link #openInterest()} starts, from the message's start.
     */
    public static final int OPEN_INTEREST_OFFSET = 130;

    /**
     * Where {@link #bestBidImpliedQty()} starts, from the message's start.
     */
    public static final int BEST_BID_IMPLIED_QTY_OFFSET = 134;

    /**
     * Where {@link #bestAskImpliedQty()} starts, from the message's start.
     */
    public static final int BEST_ASK_IMPLIED_QTY_OFFSET = 138;

    /**
     * Where {@link #nextBidImpliedQty()} starts, from the message's start.
     */
    public static final int NEXT_BID_IMPLIED_QTY_OFFSET = 142;

    /**
     * Where {@link #nextAskImpliedQty()} starts, from the message's start.
     */
    public static final int NEXT_ASK_IMPLIED_QTY_OFFSET = 146;

    /**
     * Where {@link #priorSettlementPriceOptional()} starts, from the message's start.
     */
    public static final int PRIOR_SETTLEMENT_PRICE_OPTIONAL_OFFSET = 150;

    /**
     * The decimal places of {@link #priorSettlementPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int PRIOR_SETTLEMENT_PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #definitionFlags()} starts, from the message's start.
     */
    public static final int DEFINITION_FLAGS_OFFSET = 158;

    /**
     * Where {@link #finalFundingRate()} starts, from the message's start.
     */
    public static final int FINAL_FUNDING_RATE_OFFSET = 160;

    /**
     * The decimal places of {@link #finalFundingRate()}: its raw integer is the value times ten to this power.
     */
    public static final int FINAL_FUNDING_RATE_DECIMALS = 9;

    /**
     * Where {@link #finalFuturesMarkPrice()} starts, from the message's start.
     */
    public static final int FINAL_FUTURES_MARK_PRICE_OFFSET = 168;

    /**
     * The decimal places of {@link #finalFuturesMarkPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int FINAL_FUTURES_MARK_PRICE_DECIMALS = 9;

    /**
     * Where {@link #finalFundingRateTimestamp()} starts, from the message's start.
     */
    public static final int FINAL_FUNDING_RATE_TIMESTAMP_OFFSET = 176;

    /**
     * Where {@link #futuresMarkPriceOptional()} starts, from the message's start.
     */
    public static final int FUTURES_MARK_PRICE_OPTIONAL_OFFSET = 184;

    /**
     * The decimal places of {@link #futuresMarkPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int FUTURES_MARK_PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #predictedFundingRate()} starts, from the message's start.
     */
    public static final int PREDICTED_FUNDING_RATE_OFFSET = 192;

    /**
     * The decimal places of {@link #predictedFundingRate()}: its raw integer is the value times ten to this power.
     */
    public static final int PREDICTED_FUNDING_RATE_DECIMALS = 9;

    /**
     * Where {@link #spotMarkPriceOptional()} starts, from the message's start.
     */
    public static final int SPOT_MARK_PRICE_OPTIONAL_OFFSET = 200;

    /**
     * The decimal places of {@link #spotMarkPriceOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int SPOT_MARK_PRICE_OPTIONAL_DECIMALS = 9;

    /**
     * Where {@link #fairValueOptional()} starts, from the message's start.
     */
    public static final int FAIR_VALUE_OPTIONAL_OFFSET = 208;

    /**
     * The decimal places of {@link #fairValueOptional()}: its raw integer is the value times ten to this power.
     */
    public static final int FAIR_VALUE_OPTIONAL_DECIMALS = 9;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EndOfSnapshotMessage() {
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
     * snapshotSeqNum
     *
     * @return the value
     */
    public int snapshotSeqNum() {
        return Codec.getShortLE(buffer, offset + SNAPSHOT_SEQ_NUM_OFFSET) & 0xFFFF;
    }

    /**
     * tradeVolume
     *
     * @return the value
     */
    public int tradeVolume() {
        return Codec.getIntLE(buffer, offset + TRADE_VOLUME_OFFSET);
    }

    /**
     * indicativeOpenPrice
     *
     * @return the raw integer, the value times ten to the power of INDICATIVE_OPEN_PRICE_DECIMALS
     */
    public long indicativeOpenPrice() {
        return Codec.getLongLE(buffer, offset + INDICATIVE_OPEN_PRICE_OFFSET);
    }

    /**
     * dayOpenPrice
     *
     * @return the raw integer, the value times ten to the power of DAY_OPEN_PRICE_DECIMALS
     */
    public long dayOpenPrice() {
        return Codec.getLongLE(buffer, offset + DAY_OPEN_PRICE_OFFSET);
    }

    /**
     * closePrice
     *
     * @return the raw integer, the value times ten to the power of CLOSE_PRICE_DECIMALS
     */
    public long closePrice() {
        return Codec.getLongLE(buffer, offset + CLOSE_PRICE_OFFSET);
    }

    /**
     * lowPrice
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS
     */
    public long lowPrice() {
        return Codec.getLongLE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * highPrice
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS
     */
    public long highPrice() {
        return Codec.getLongLE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * vwapPrice
     *
     * @return the raw integer, the value times ten to the power of VWAP_PRICE_OPTIONAL_DECIMALS
     */
    public long vwapPriceOptional() {
        return Codec.getLongLE(buffer, offset + VWAP_PRICE_OPTIONAL_OFFSET);
    }

    /**
     * settlementPrice
     *
     * @return the raw integer, the value times ten to the power of SETTLEMENT_PRICE_DECIMALS
     */
    public long settlementPrice() {
        return Codec.getLongLE(buffer, offset + SETTLEMENT_PRICE_OFFSET);
    }

    /**
     * lastTradePrice
     *
     * @return the raw integer, the value times ten to the power of LAST_TRADE_PRICE_DECIMALS
     */
    public long lastTradePrice() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_PRICE_OFFSET);
    }

    /**
     * lastTradeTime
     *
     * @return nanoseconds since the Unix epoch
     */
    public long lastTradeTime() {
        return Codec.getLongLE(buffer, offset + LAST_TRADE_TIME_OFFSET);
    }

    /**
     * bestBidImpliedPrice
     *
     * @return the raw integer, the value times ten to the power of BEST_BID_IMPLIED_PRICE_DECIMALS
     */
    public long bestBidImpliedPrice() {
        return Codec.getLongLE(buffer, offset + BEST_BID_IMPLIED_PRICE_OFFSET);
    }

    /**
     * bestAskImpliedPrice
     *
     * @return the raw integer, the value times ten to the power of BEST_ASK_IMPLIED_PRICE_DECIMALS
     */
    public long bestAskImpliedPrice() {
        return Codec.getLongLE(buffer, offset + BEST_ASK_IMPLIED_PRICE_OFFSET);
    }

    /**
     * nextBidImpliedPrice
     *
     * @return the raw integer, the value times ten to the power of NEXT_BID_IMPLIED_PRICE_DECIMALS
     */
    public long nextBidImpliedPrice() {
        return Codec.getLongLE(buffer, offset + NEXT_BID_IMPLIED_PRICE_OFFSET);
    }

    /**
     * nextAskImpliedPrice
     *
     * @return the raw integer, the value times ten to the power of NEXT_ASK_IMPLIED_PRICE_DECIMALS
     */
    public long nextAskImpliedPrice() {
        return Codec.getLongLE(buffer, offset + NEXT_ASK_IMPLIED_PRICE_OFFSET);
    }

    /**
     * limitDownPrice
     *
     * @return the raw integer, the value times ten to the power of LIMIT_DOWN_PRICE_DECIMALS
     */
    public long limitDownPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_DOWN_PRICE_OFFSET);
    }

    /**
     * limitUpPrice
     *
     * @return the raw integer, the value times ten to the power of LIMIT_UP_PRICE_DECIMALS
     */
    public long limitUpPrice() {
        return Codec.getLongLE(buffer, offset + LIMIT_UP_PRICE_OFFSET);
    }

    /**
     * lastTradeQty
     *
     * @return the value
     */
    public int lastTradeQty() {
        return Codec.getIntLE(buffer, offset + LAST_TRADE_QTY_OFFSET);
    }

    /**
     * openInterest
     *
     * @return the value
     */
    public int openInterest() {
        return Codec.getIntLE(buffer, offset + OPEN_INTEREST_OFFSET);
    }

    /**
     * bestBidImpliedQty
     *
     * @return the value
     */
    public int bestBidImpliedQty() {
        return Codec.getIntLE(buffer, offset + BEST_BID_IMPLIED_QTY_OFFSET);
    }

    /**
     * bestAskImpliedQty
     *
     * @return the value
     */
    public int bestAskImpliedQty() {
        return Codec.getIntLE(buffer, offset + BEST_ASK_IMPLIED_QTY_OFFSET);
    }

    /**
     * nextBidImpliedQty
     *
     * @return the value
     */
    public int nextBidImpliedQty() {
        return Codec.getIntLE(buffer, offset + NEXT_BID_IMPLIED_QTY_OFFSET);
    }

    /**
     * nextAskImpliedQty
     *
     * @return the value
     */
    public int nextAskImpliedQty() {
        return Codec.getIntLE(buffer, offset + NEXT_ASK_IMPLIED_QTY_OFFSET);
    }

    /**
     * priorSettlementPrice
     *
     * @return the raw integer, the value times ten to the power of PRIOR_SETTLEMENT_PRICE_OPTIONAL_DECIMALS
     */
    public long priorSettlementPriceOptional() {
        return Codec.getLongLE(buffer, offset + PRIOR_SETTLEMENT_PRICE_OPTIONAL_OFFSET);
    }

    /**
     * InstrumentDefinitionFlags bit set
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short definitionFlags() {
        return Codec.getShortLE(buffer, offset + DEFINITION_FLAGS_OFFSET);
    }

    /**
     * isPriorSettlementTheoretical
     *
     * @return bit 0 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsPriorSettlementTheoretical() {
        return (definitionFlags() & 1L) != 0L;
    }

    /**
     * isAnnounced
     *
     * @return bit 1 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsAnnounced() {
        return ((definitionFlags() >>> 1) & 1L) != 0L;
    }

    /**
     * isCall
     *
     * @return bit 2 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsCall() {
        return ((definitionFlags() >>> 2) & 1L) != 0L;
    }

    /**
     * isStrikeDelisted
     *
     * @return bit 3 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsIsStrikeDelisted() {
        return ((definitionFlags() >>> 3) & 1L) != 0L;
    }

    /**
     * fundingRateApplicable
     *
     * @return bit 4 of {@link #definitionFlags()}
     */
    public boolean definitionFlagsFundingRateApplicable() {
        return ((definitionFlags() >>> 4) & 1L) != 0L;
    }

    /**
     * 11 reserved bits
     *
     * @return bits 5 through 15 of {@link #definitionFlags()}
     */
    public int definitionFlagsReserved6To() {
        return (int) ((definitionFlags() >>> 5) & 0x7FFL);
    }

    /**
     * finalFundingRate
     *
     * @return the raw integer, the value times ten to the power of FINAL_FUNDING_RATE_DECIMALS
     */
    public long finalFundingRate() {
        return Codec.getLongLE(buffer, offset + FINAL_FUNDING_RATE_OFFSET);
    }

    /**
     * finalFuturesMarkPrice
     *
     * @return the raw integer, the value times ten to the power of FINAL_FUTURES_MARK_PRICE_DECIMALS
     */
    public long finalFuturesMarkPrice() {
        return Codec.getLongLE(buffer, offset + FINAL_FUTURES_MARK_PRICE_OFFSET);
    }

    /**
     * finalFundingRateTimestamp
     *
     * @return nanoseconds since the Unix epoch
     */
    public long finalFundingRateTimestamp() {
        return Codec.getLongLE(buffer, offset + FINAL_FUNDING_RATE_TIMESTAMP_OFFSET);
    }

    /**
     * futuresMarkPrice
     *
     * @return the raw integer, the value times ten to the power of FUTURES_MARK_PRICE_OPTIONAL_DECIMALS
     */
    public long futuresMarkPriceOptional() {
        return Codec.getLongLE(buffer, offset + FUTURES_MARK_PRICE_OPTIONAL_OFFSET);
    }

    /**
     * predictedFundingRate
     *
     * @return the raw integer, the value times ten to the power of PREDICTED_FUNDING_RATE_DECIMALS
     */
    public long predictedFundingRate() {
        return Codec.getLongLE(buffer, offset + PREDICTED_FUNDING_RATE_OFFSET);
    }

    /**
     * spotMarkPrice
     *
     * @return the raw integer, the value times ten to the power of SPOT_MARK_PRICE_OPTIONAL_DECIMALS
     */
    public long spotMarkPriceOptional() {
        return Codec.getLongLE(buffer, offset + SPOT_MARK_PRICE_OPTIONAL_OFFSET);
    }

    /**
     * fairValue
     *
     * @return the raw integer, the value times ten to the power of FAIR_VALUE_OPTIONAL_DECIMALS
     */
    public long fairValueOptional() {
        return Codec.getLongLE(buffer, offset + FAIR_VALUE_OPTIONAL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("snapshotSeqNum=").append(snapshotSeqNum());
        builder.append(", tradeVolume=").append(tradeVolume());
        builder.append(", indicativeOpenPrice=").append(indicativeOpenPrice());
        builder.append(", dayOpenPrice=").append(dayOpenPrice());
        builder.append(", closePrice=").append(closePrice());
        builder.append(", lowPrice=").append(lowPrice());
        builder.append(", highPrice=").append(highPrice());
        builder.append(", vwapPriceOptional=").append(vwapPriceOptional());
        builder.append(", settlementPrice=").append(settlementPrice());
        builder.append(", lastTradePrice=").append(lastTradePrice());
        builder.append(", lastTradeTime=").append(lastTradeTime());
        builder.append(", bestBidImpliedPrice=").append(bestBidImpliedPrice());
        builder.append(", bestAskImpliedPrice=").append(bestAskImpliedPrice());
        builder.append(", nextBidImpliedPrice=").append(nextBidImpliedPrice());
        builder.append(", nextAskImpliedPrice=").append(nextAskImpliedPrice());
        builder.append(", limitDownPrice=").append(limitDownPrice());
        builder.append(", limitUpPrice=").append(limitUpPrice());
        builder.append(", lastTradeQty=").append(lastTradeQty());
        builder.append(", openInterest=").append(openInterest());
        builder.append(", bestBidImpliedQty=").append(bestBidImpliedQty());
        builder.append(", bestAskImpliedQty=").append(bestAskImpliedQty());
        builder.append(", nextBidImpliedQty=").append(nextBidImpliedQty());
        builder.append(", nextAskImpliedQty=").append(nextAskImpliedQty());
        builder.append(", priorSettlementPriceOptional=").append(priorSettlementPriceOptional());
        builder.append(", definitionFlags=").append(definitionFlags());
        builder.append(", finalFundingRate=").append(finalFundingRate());
        builder.append(", finalFuturesMarkPrice=").append(finalFuturesMarkPrice());
        builder.append(", finalFundingRateTimestamp=").append(finalFundingRateTimestamp());
        builder.append(", futuresMarkPriceOptional=").append(futuresMarkPriceOptional());
        builder.append(", predictedFundingRate=").append(predictedFundingRate());
        builder.append(", spotMarkPriceOptional=").append(spotMarkPriceOptional());
        builder.append(", fairValueOptional=").append(fairValueOptional());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
