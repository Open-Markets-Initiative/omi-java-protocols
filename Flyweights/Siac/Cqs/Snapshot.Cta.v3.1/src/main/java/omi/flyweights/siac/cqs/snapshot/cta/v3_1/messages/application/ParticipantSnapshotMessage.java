package omi.flyweights.siac.cqs.snapshot.cta.v3_1.messages.application;

import omi.flyweights.siac.cqs.snapshot.cta.v3_1.enums.HaltReason;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.enums.LimitUpLimitDownLuldIndicator;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.enums.MarketCondition;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.enums.ParticipantId;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.enums.QuoteCondition;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.enums.RetailInterestIndicator;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.enums.SettlementCondition;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.types.Codec;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.types.Flyweight;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.types.Message;
import omi.flyweights.siac.cqs.snapshot.cta.v3_1.types.TextView;

/**
 * Represents the ParticipantSnapshotMessage message from the Snapshot protocol.
 *
 * <p>
 * SIP generated message reporting latest participant quote, LULD indicator, price and trading range indications, and halt reason per symbol
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ParticipantSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Participant Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #quoteCondition()} starts, from the message's start.
     */
    public static final int QUOTE_CONDITION_OFFSET = 12;

    /**
     * Where {@link #roundLotBidPrice()} starts, from the message's start.
     */
    public static final int ROUND_LOT_BID_PRICE_OFFSET = 13;

    /**
     * The decimal places of {@link #roundLotBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ROUND_LOT_BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #roundLotBidSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_BID_SIZE_OFFSET = 21;

    /**
     * Where {@link #roundLotOfferPrice()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFER_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #roundLotOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int ROUND_LOT_OFFER_PRICE_DECIMALS = 6;

    /**
     * Where {@link #roundLotOfferSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_OFFER_SIZE_OFFSET = 33;

    /**
     * Where {@link #retailInterestIndicator()} starts, from the message's start.
     */
    public static final int RETAIL_INTEREST_INDICATOR_OFFSET = 37;

    /**
     * Where {@link #settlementCondition()} starts, from the message's start.
     */
    public static final int SETTLEMENT_CONDITION_OFFSET = 38;

    /**
     * Where {@link #marketCondition()} starts, from the message's start.
     */
    public static final int MARKET_CONDITION_OFFSET = 39;

    /**
     * Where {@link #limitUpLimitDownLuldIndicator()} starts, from the message's start.
     */
    public static final int LIMIT_UP_LIMIT_DOWN_LULD_INDICATOR_OFFSET = 40;

    /**
     * Where {@link #highIndicationPrice()} starts, from the message's start.
     */
    public static final int HIGH_INDICATION_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #highIndicationPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_INDICATION_PRICE_DECIMALS = 6;

    /**
     * Where {@link #lowIndicationPrice()} starts, from the message's start.
     */
    public static final int LOW_INDICATION_PRICE_OFFSET = 49;

    /**
     * The decimal places of {@link #lowIndicationPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_INDICATION_PRICE_DECIMALS = 6;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 57;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ParticipantSnapshotMessage() {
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
     * Identifies the Participant or Processor that generated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Identifies the Participant or Processor that generated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains the security symbol, left justified, space filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Denotes a particular condition applicable to the quote, used to determine whether a quote qualifies for the Best Bid and Best Offer calculation
     *
     * @return the value, or null when the protocol declares none for {@link #quoteConditionRaw()}
     */
    public QuoteCondition quoteCondition() {
        return QuoteCondition.get(quoteConditionRaw());
    }

    /**
     * Denotes a particular condition applicable to the quote, used to determine whether a quote qualifies for the Best Bid and Best Offer calculation
     *
     * @return the value as it was sent
     */
    public char quoteConditionRaw() {
        return (char) (buffer.getByte(offset + QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Represents the highest protected bid price for a Participant at a particular time for a security
     *
     * @return the raw integer, the value times ten to the power of ROUND_LOT_BID_PRICE_DECIMALS
     */
    public long roundLotBidPrice() {
        return Codec.getLongBE(buffer, offset + ROUND_LOT_BID_PRICE_OFFSET);
    }

    /**
     * Integer has a maximum size of 4,294,967,295
     *
     * @return the value
     */
    public long roundLotBidSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Represents the lowest protected offer price for a Participant at a particular time for a security
     *
     * @return the raw integer, the value times ten to the power of ROUND_LOT_OFFER_PRICE_DECIMALS
     */
    public long roundLotOfferPrice() {
        return Codec.getLongBE(buffer, offset + ROUND_LOT_OFFER_PRICE_OFFSET);
    }

    /**
     * Identifies the number of shares for a symbol rounded down to the nearest multiple of its Round Lot Size
     *
     * @return the value
     */
    public long roundLotOfferSize() {
        return Codec.getIntBE(buffer, offset + ROUND_LOT_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates Retail Price Improvement (RPI) interest priced better than the Protected Best Bid or Offer (PBBO) by a minimum of $0.001
     *
     * @return the value, or null when the protocol declares none for {@link #retailInterestIndicatorRaw()}
     */
    public RetailInterestIndicator retailInterestIndicator() {
        return RetailInterestIndicator.get(retailInterestIndicatorRaw());
    }

    /**
     * Indicates Retail Price Improvement (RPI) interest priced better than the Protected Best Bid or Offer (PBBO) by a minimum of $0.001
     *
     * @return the value as it was sent
     */
    public char retailInterestIndicatorRaw() {
        return (char) (buffer.getByte(offset + RETAIL_INTEREST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the settlement condition for a security
     *
     * @return the value, or null when the protocol declares none for {@link #settlementConditionRaw()}
     */
    public SettlementCondition settlementCondition() {
        return SettlementCondition.get(settlementConditionRaw());
    }

    /**
     * Identifies the settlement condition for a security
     *
     * @return the value as it was sent
     */
    public char settlementConditionRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Identifies the market condition of a quote for a security
     *
     * @return the value, or null when the protocol declares none for {@link #marketConditionRaw()}
     */
    public MarketCondition marketCondition() {
        return MarketCondition.get(marketConditionRaw());
    }

    /**
     * Identifies the market condition of a quote for a security
     *
     * @return the value as it was sent
     */
    public char marketConditionRaw() {
        return (char) (buffer.getByte(offset + MARKET_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Indicates the effect the Quote has on the Limit Up-Limit Down Price Band range
     *
     * @return the value, or null when the protocol declares none for {@link #limitUpLimitDownLuldIndicatorRaw()}
     */
    public LimitUpLimitDownLuldIndicator limitUpLimitDownLuldIndicator() {
        return LimitUpLimitDownLuldIndicator.get(limitUpLimitDownLuldIndicatorRaw());
    }

    /**
     * Indicates the effect the Quote has on the Limit Up-Limit Down Price Band range
     *
     * @return the value as it was sent
     */
    public char limitUpLimitDownLuldIndicatorRaw() {
        return (char) (buffer.getByte(offset + LIMIT_UP_LIMIT_DOWN_LULD_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Represents an approximation of what the high end Offer price of a security's trading range may be, used for Trading Range Indication or Price Indication following a Trading Halt
     *
     * @return the raw integer, the value times ten to the power of HIGH_INDICATION_PRICE_DECIMALS
     */
    public long highIndicationPrice() {
        return Codec.getLongBE(buffer, offset + HIGH_INDICATION_PRICE_OFFSET);
    }

    /**
     * Represents an approximation of what the low end Bid price of a security's trading range may be, used for Trading Range Indication or Price Indication following a Trading Halt
     *
     * @return the raw integer, the value times ten to the power of LOW_INDICATION_PRICE_DECIMALS
     */
    public long lowIndicationPrice() {
        return Codec.getLongBE(buffer, offset + LOW_INDICATION_PRICE_OFFSET);
    }

    /**
     * Denotes the reason for the Trading Halt
     *
     * @return the value, or null when the protocol declares none for {@link #haltReasonRaw()}
     */
    public HaltReason haltReason() {
        return HaltReason.get(haltReasonRaw());
    }

    /**
     * Denotes the reason for the Trading Halt
     *
     * @return the value as it was sent
     */
    public char haltReasonRaw() {
        return (char) (buffer.getByte(offset + HALT_REASON_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        ParticipantId participantId = participantId();
        if (participantId == null) {
            builder.append("participantId=").append(participantIdRaw());
        }
        else {
            builder.append("participantId=").append(participantId.name());
        }
        builder.append(", securitySymbol=").append(securitySymbol());
        QuoteCondition quoteCondition = quoteCondition();
        if (quoteCondition == null) {
            builder.append(", quoteCondition=").append(quoteConditionRaw());
        }
        else {
            builder.append(", quoteCondition=").append(quoteCondition.name());
        }
        builder.append(", roundLotBidPrice=").append(Long.toUnsignedString(roundLotBidPrice()));
        builder.append(", roundLotBidSize=").append(roundLotBidSize());
        builder.append(", roundLotOfferPrice=").append(Long.toUnsignedString(roundLotOfferPrice()));
        builder.append(", roundLotOfferSize=").append(roundLotOfferSize());
        RetailInterestIndicator retailInterestIndicator = retailInterestIndicator();
        if (retailInterestIndicator == null) {
            builder.append(", retailInterestIndicator=").append(retailInterestIndicatorRaw());
        }
        else {
            builder.append(", retailInterestIndicator=").append(retailInterestIndicator.name());
        }
        SettlementCondition settlementCondition = settlementCondition();
        if (settlementCondition == null) {
            builder.append(", settlementCondition=").append(settlementConditionRaw());
        }
        else {
            builder.append(", settlementCondition=").append(settlementCondition.name());
        }
        MarketCondition marketCondition = marketCondition();
        if (marketCondition == null) {
            builder.append(", marketCondition=").append(marketConditionRaw());
        }
        else {
            builder.append(", marketCondition=").append(marketCondition.name());
        }
        LimitUpLimitDownLuldIndicator limitUpLimitDownLuldIndicator = limitUpLimitDownLuldIndicator();
        if (limitUpLimitDownLuldIndicator == null) {
            builder.append(", limitUpLimitDownLuldIndicator=").append(limitUpLimitDownLuldIndicatorRaw());
        }
        else {
            builder.append(", limitUpLimitDownLuldIndicator=").append(limitUpLimitDownLuldIndicator.name());
        }
        builder.append(", highIndicationPrice=").append(Long.toUnsignedString(highIndicationPrice()));
        builder.append(", lowIndicationPrice=").append(Long.toUnsignedString(lowIndicationPrice()));
        HaltReason haltReason = haltReason();
        if (haltReason == null) {
            builder.append(", haltReason=").append(haltReasonRaw());
        }
        else {
            builder.append(", haltReason=").append(haltReason.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
