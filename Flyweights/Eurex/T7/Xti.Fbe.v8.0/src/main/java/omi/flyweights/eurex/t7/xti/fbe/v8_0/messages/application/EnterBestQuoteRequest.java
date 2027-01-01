package omi.flyweights.eurex.t7.xti.fbe.v8_0.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.ExecutingTraderQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.OrderAttributeLiquidityProvision;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.PartyIdInvestmentDecisionMakerQualifier;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.enums.ValueCheckTypeQuantity;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v8_0.types.TextView;

/**
 * Represents the EnterBestQuoteRequest message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EnterBestQuoteRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Enter Best Quote Request";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 130;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #quoteId()} starts, from the message's start.
     */
    public static final int QUOTE_ID_OFFSET = 18;

    /**
     * Where {@link #securityId()} starts, from the message's start.
     */
    public static final int SECURITY_ID_OFFSET = 26;

    /**
     * Where {@link #bidPx()} starts, from the message's start.
     */
    public static final int BID_PX_OFFSET = 34;

    /**
     * The decimal places of {@link #bidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_PX_DECIMALS = 8;

    /**
     * Where {@link #bidSize()} starts, from the message's start.
     */
    public static final int BID_SIZE_OFFSET = 42;

    /**
     * The decimal places of {@link #bidSize()}: its raw integer is the value times ten to this power.
     */
    public static final int BID_SIZE_DECIMALS = 4;

    /**
     * Where {@link #reservedBidSize()} starts, from the message's start.
     */
    public static final int RESERVED_BID_SIZE_OFFSET = 50;

    /**
     * The decimal places of {@link #reservedBidSize()}: its raw integer is the value times ten to this power.
     */
    public static final int RESERVED_BID_SIZE_DECIMALS = 4;

    /**
     * Where {@link #offerPx()} starts, from the message's start.
     */
    public static final int OFFER_PX_OFFSET = 58;

    /**
     * The decimal places of {@link #offerPx()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_PX_DECIMALS = 8;

    /**
     * Where {@link #offerSize()} starts, from the message's start.
     */
    public static final int OFFER_SIZE_OFFSET = 66;

    /**
     * The decimal places of {@link #offerSize()}: its raw integer is the value times ten to this power.
     */
    public static final int OFFER_SIZE_DECIMALS = 4;

    /**
     * Where {@link #reservedOfferSize()} starts, from the message's start.
     */
    public static final int RESERVED_OFFER_SIZE_OFFSET = 74;

    /**
     * The decimal places of {@link #reservedOfferSize()}: its raw integer is the value times ten to this power.
     */
    public static final int RESERVED_OFFER_SIZE_DECIMALS = 4;

    /**
     * Where {@link #pegOffsetValueBidPx()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_BID_PX_OFFSET = 82;

    /**
     * The decimal places of {@link #pegOffsetValueBidPx()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_OFFSET_VALUE_BID_PX_DECIMALS = 8;

    /**
     * Where {@link #pegOffsetValueOfferPx()} starts, from the message's start.
     */
    public static final int PEG_OFFSET_VALUE_OFFER_PX_OFFSET = 90;

    /**
     * The decimal places of {@link #pegOffsetValueOfferPx()}: its raw integer is the value times ten to this power.
     */
    public static final int PEG_OFFSET_VALUE_OFFER_PX_DECIMALS = 8;

    /**
     * Where {@link #partyIdInvestmentDecisionMaker()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET = 98;

    /**
     * Where {@link #executingTrader()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_OFFSET = 106;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 114;

    /**
     * Where {@link #enrichmentRuleId()} starts, from the message's start.
     */
    public static final int ENRICHMENT_RULE_ID_OFFSET = 118;

    /**
     * Where {@link #orderAttributeLiquidityProvision()} starts, from the message's start.
     */
    public static final int ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET = 120;

    /**
     * Where {@link #valueCheckTypeQuantity()} starts, from the message's start.
     */
    public static final int VALUE_CHECK_TYPE_QUANTITY_OFFSET = 121;

    /**
     * Where {@link #partyIdInvestmentDecisionMakerQualifier()} starts, from the message's start.
     */
    public static final int PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET = 122;

    /**
     * Where {@link #executingTraderQualifier()} starts, from the message's start.
     */
    public static final int EXECUTING_TRADER_QUALIFIER_OFFSET = 123;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EnterBestQuoteRequest() {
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
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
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
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Quote Id
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long quoteId() {
        return Codec.getLongLE(buffer, offset + QUOTE_ID_OFFSET);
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
     * Bid Px
     *
     * @return the raw integer, the value times ten to the power of BID_PX_DECIMALS
     */
    public long bidPx() {
        return Codec.getLongLE(buffer, offset + BID_PX_OFFSET);
    }

    /**
     * Bid Size
     *
     * @return the raw integer, the value times ten to the power of BID_SIZE_DECIMALS
     */
    public long bidSize() {
        return Codec.getLongLE(buffer, offset + BID_SIZE_OFFSET);
    }

    /**
     * Reserved Bid Size
     *
     * @return the raw integer, the value times ten to the power of RESERVED_BID_SIZE_DECIMALS
     */
    public long reservedBidSize() {
        return Codec.getLongLE(buffer, offset + RESERVED_BID_SIZE_OFFSET);
    }

    /**
     * Offer Px
     *
     * @return the raw integer, the value times ten to the power of OFFER_PX_DECIMALS
     */
    public long offerPx() {
        return Codec.getLongLE(buffer, offset + OFFER_PX_OFFSET);
    }

    /**
     * Offer Size
     *
     * @return the raw integer, the value times ten to the power of OFFER_SIZE_DECIMALS
     */
    public long offerSize() {
        return Codec.getLongLE(buffer, offset + OFFER_SIZE_OFFSET);
    }

    /**
     * Reserved Offer Size
     *
     * @return the raw integer, the value times ten to the power of RESERVED_OFFER_SIZE_DECIMALS
     */
    public long reservedOfferSize() {
        return Codec.getLongLE(buffer, offset + RESERVED_OFFER_SIZE_OFFSET);
    }

    /**
     * Peg Offset Value Bid Px
     *
     * @return the raw integer, the value times ten to the power of PEG_OFFSET_VALUE_BID_PX_DECIMALS
     */
    public long pegOffsetValueBidPx() {
        return Codec.getLongLE(buffer, offset + PEG_OFFSET_VALUE_BID_PX_OFFSET);
    }

    /**
     * Peg Offset Value Offer Px
     *
     * @return the raw integer, the value times ten to the power of PEG_OFFSET_VALUE_OFFER_PX_DECIMALS
     */
    public long pegOffsetValueOfferPx() {
        return Codec.getLongLE(buffer, offset + PEG_OFFSET_VALUE_OFFER_PX_OFFSET);
    }

    /**
     * Party Id Investment Decision Maker
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long partyIdInvestmentDecisionMaker() {
        return Codec.getLongLE(buffer, offset + PARTY_ID_INVESTMENT_DECISION_MAKER_OFFSET);
    }

    /**
     * Executing Trader
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long executingTrader() {
        return Codec.getLongLE(buffer, offset + EXECUTING_TRADER_OFFSET);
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
     * Enrichment Rule Id
     *
     * @return the value
     */
    public int enrichmentRuleId() {
        return Codec.getShortLE(buffer, offset + ENRICHMENT_RULE_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Order Attribute Liquidity Provision
     *
     * @return the value, or null when the protocol declares none for {@link #orderAttributeLiquidityProvisionRaw()}
     */
    public OrderAttributeLiquidityProvision orderAttributeLiquidityProvision() {
        return OrderAttributeLiquidityProvision.get(orderAttributeLiquidityProvisionRaw());
    }

    /**
     * Order Attribute Liquidity Provision
     *
     * @return the value as it was sent
     */
    public short orderAttributeLiquidityProvisionRaw() {
        return (short) (buffer.getByte(offset + ORDER_ATTRIBUTE_LIQUIDITY_PROVISION_OFFSET) & 0xFF);
    }

    /**
     * Value Check Type Quantity
     *
     * @return the value, or null when the protocol declares none for {@link #valueCheckTypeQuantityRaw()}
     */
    public ValueCheckTypeQuantity valueCheckTypeQuantity() {
        return ValueCheckTypeQuantity.get(valueCheckTypeQuantityRaw());
    }

    /**
     * Value Check Type Quantity
     *
     * @return the value as it was sent
     */
    public short valueCheckTypeQuantityRaw() {
        return (short) (buffer.getByte(offset + VALUE_CHECK_TYPE_QUANTITY_OFFSET) & 0xFF);
    }

    /**
     * Party Id Investment Decision Maker Qualifier
     *
     * @return the value, or null when the protocol declares none for {@link #partyIdInvestmentDecisionMakerQualifierRaw()}
     */
    public PartyIdInvestmentDecisionMakerQualifier partyIdInvestmentDecisionMakerQualifier() {
        return PartyIdInvestmentDecisionMakerQualifier.get(partyIdInvestmentDecisionMakerQualifierRaw());
    }

    /**
     * Party Id Investment Decision Maker Qualifier
     *
     * @return the value as it was sent
     */
    public short partyIdInvestmentDecisionMakerQualifierRaw() {
        return (short) (buffer.getByte(offset + PARTY_ID_INVESTMENT_DECISION_MAKER_QUALIFIER_OFFSET) & 0xFF);
    }

    /**
     * Executing Trader Qualifier
     *
     * @return the value, or null when the protocol declares none for {@link #executingTraderQualifierRaw()}
     */
    public ExecutingTraderQualifier executingTraderQualifier() {
        return ExecutingTraderQualifier.get(executingTraderQualifierRaw());
    }

    /**
     * Executing Trader Qualifier
     *
     * @return the value as it was sent
     */
    public short executingTraderQualifierRaw() {
        return (short) (buffer.getByte(offset + EXECUTING_TRADER_QUALIFIER_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", quoteId=").append(Long.toUnsignedString(quoteId()));
        builder.append(", securityId=").append(securityId());
        builder.append(", bidPx=").append(bidPx());
        builder.append(", bidSize=").append(bidSize());
        builder.append(", reservedBidSize=").append(reservedBidSize());
        builder.append(", offerPx=").append(offerPx());
        builder.append(", offerSize=").append(offerSize());
        builder.append(", reservedOfferSize=").append(reservedOfferSize());
        builder.append(", pegOffsetValueBidPx=").append(pegOffsetValueBidPx());
        builder.append(", pegOffsetValueOfferPx=").append(pegOffsetValueOfferPx());
        builder.append(", partyIdInvestmentDecisionMaker=").append(Long.toUnsignedString(partyIdInvestmentDecisionMaker()));
        builder.append(", executingTrader=").append(Long.toUnsignedString(executingTrader()));
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", enrichmentRuleId=").append(enrichmentRuleId());
        OrderAttributeLiquidityProvision orderAttributeLiquidityProvision = orderAttributeLiquidityProvision();
        if (orderAttributeLiquidityProvision == null) {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvisionRaw());
        }
        else {
            builder.append(", orderAttributeLiquidityProvision=").append(orderAttributeLiquidityProvision.name());
        }
        ValueCheckTypeQuantity valueCheckTypeQuantity = valueCheckTypeQuantity();
        if (valueCheckTypeQuantity == null) {
            builder.append(", valueCheckTypeQuantity=").append(valueCheckTypeQuantityRaw());
        }
        else {
            builder.append(", valueCheckTypeQuantity=").append(valueCheckTypeQuantity.name());
        }
        PartyIdInvestmentDecisionMakerQualifier partyIdInvestmentDecisionMakerQualifier = partyIdInvestmentDecisionMakerQualifier();
        if (partyIdInvestmentDecisionMakerQualifier == null) {
            builder.append(", partyIdInvestmentDecisionMakerQualifier=").append(partyIdInvestmentDecisionMakerQualifierRaw());
        }
        else {
            builder.append(", partyIdInvestmentDecisionMakerQualifier=").append(partyIdInvestmentDecisionMakerQualifier.name());
        }
        ExecutingTraderQualifier executingTraderQualifier = executingTraderQualifier();
        if (executingTraderQualifier == null) {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifierRaw());
        }
        else {
            builder.append(", executingTraderQualifier=").append(executingTraderQualifier.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
