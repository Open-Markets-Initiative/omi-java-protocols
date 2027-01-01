package omi.flyweights.siac.cts.output.cta.v2_11_b.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_b.enums.ConsolidatedHighLowLastIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_b.enums.ParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_11_b.enums.ParticipantOpenHighLowLastIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_b.enums.PrimaryListingMarketParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_11_b.enums.SaleCondition;
import omi.flyweights.siac.cts.output.cta.v2_11_b.enums.SaleConditionCategory;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_11_b.types.TextView;

/**
 * Represents the FractionalShortTradeMessage message from the Output protocol.
 *
 * <p>
 * Used to report trade information for CTA eligible Equity only. Volume is represented as a fractional value. Not published by CTS currently, message type is reserved for future use
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalShortTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Short Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #seconds()} starts, from the message's start.
     */
    public static final int SECONDS_OFFSET = 1;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 5;

    /**
     * Where {@link #messageId()} starts, from the message's start.
     */
    public static final int MESSAGE_ID_OFFSET = 9;

    /**
     * Where {@link #transactionId()} starts, from the message's start.
     */
    public static final int TRANSACTION_ID_OFFSET = 10;

    /**
     * Where {@link #participantReferenceNumber()} starts, from the message's start.
     */
    public static final int PARTICIPANT_REFERENCE_NUMBER_OFFSET = 14;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 22;

    /**
     * Where {@link #saleCondition()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_OFFSET = 27;

    /**
     * Where {@link #saleConditionCategory()} starts, from the message's start.
     */
    public static final int SALE_CONDITION_CATEGORY_OFFSET = 28;

    /**
     * Where {@link #tradePrice()} starts, from the message's start.
     */
    public static final int TRADE_PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #tradePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int TRADE_PRICE_DECIMALS = 2;

    /**
     * Where {@link #fractionalTradeVolume()} starts, from the message's start.
     */
    public static final int FRACTIONAL_TRADE_VOLUME_OFFSET = 31;

    /**
     * The decimal places of {@link #fractionalTradeVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int FRACTIONAL_TRADE_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 35;

    /**
     * Where {@link #consolidatedHighLowLastIndicator()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_HIGH_LOW_LAST_INDICATOR_OFFSET = 36;

    /**
     * Where {@link #participantOpenHighLowLastIndicator()} starts, from the message's start.
     */
    public static final int PARTICIPANT_OPEN_HIGH_LOW_LAST_INDICATOR_OFFSET = 37;

    private final TextView securitySymbolView = new TextView(5, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalShortTradeMessage() {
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
     * Identifies the Participant or Processor that initiated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Identifies the Participant or Processor that initiated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Contains The Number Seconds From Epoch 111970000000 Utc
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Nanosecond Portion Of The Time Currently Rounded To The Nearest Microsecond
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The Message ID identifies the individual message within the block beginning with number one
     *
     * @return the value
     */
    public short messageId() {
        return (short) (buffer.getByte(offset + MESSAGE_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies the transaction
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the Participant Reference Number
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Identifies the Security Symbol. Left justified, space-filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the Security Symbol. Left justified, space-filled
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long securitySymbolRaw() {
        return Codec.getUnsigned5BE(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Denotes the sale condition associated with a trade
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionRaw()}
     */
    public SaleCondition saleCondition() {
        return SaleCondition.get(saleConditionRaw());
    }

    /**
     * Denotes the sale condition associated with a trade
     *
     * @return the value as it was sent
     */
    public char saleConditionRaw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * In the Short Trade format, identifies the Sale Condition Category level associated with a trade
     *
     * @return the value, or null when the protocol declares none for {@link #saleConditionCategoryRaw()}
     */
    public SaleConditionCategory saleConditionCategory() {
        return SaleConditionCategory.get(saleConditionCategoryRaw());
    }

    /**
     * In the Short Trade format, identifies the Sale Condition Category level associated with a trade
     *
     * @return the value as it was sent
     */
    public char saleConditionCategoryRaw() {
        return (char) (buffer.getByte(offset + SALE_CONDITION_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * Represents the monetary value of an individual share of security at the time of the trade. Has implied 2 decimal places
     *
     * @return the raw integer, the value times ten to the power of TRADE_PRICE_DECIMALS
     */
    public int tradePrice() {
        return Codec.getShortBE(buffer, offset + TRADE_PRICE_OFFSET) & 0xFFFF;
    }

    /**
     * Contains the total number of shares which traded in a single transaction for an individual security. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of FRACTIONAL_TRADE_VOLUME_DECIMALS
     */
    public long fractionalTradeVolume() {
        return Codec.getIntBE(buffer, offset + FRACTIONAL_TRADE_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the Primary Listing Market of the security symbol
     *
     * @return the value, or null when the protocol declares none for {@link #primaryListingMarketParticipantIdRaw()}
     */
    public PrimaryListingMarketParticipantId primaryListingMarketParticipantId() {
        return PrimaryListingMarketParticipantId.get(primaryListingMarketParticipantIdRaw());
    }

    /**
     * Identifies the Primary Listing Market of the security symbol
     *
     * @return the value as it was sent
     */
    public char primaryListingMarketParticipantIdRaw() {
        return (char) (buffer.getByte(offset + PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Consolidated High/Low/Last Price applicable to the trade
     *
     * @return the value, or null when the protocol declares none for {@link #consolidatedHighLowLastIndicatorRaw()}
     */
    public ConsolidatedHighLowLastIndicator consolidatedHighLowLastIndicator() {
        return ConsolidatedHighLowLastIndicator.get(consolidatedHighLowLastIndicatorRaw());
    }

    /**
     * Identifies the Consolidated High/Low/Last Price applicable to the trade
     *
     * @return the value as it was sent
     */
    public char consolidatedHighLowLastIndicatorRaw() {
        return (char) (buffer.getByte(offset + CONSOLIDATED_HIGH_LOW_LAST_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Participant Open/High/Low/Last applicable to the transaction
     *
     * @return the value, or null when the protocol declares none for {@link #participantOpenHighLowLastIndicatorRaw()}
     */
    public ParticipantOpenHighLowLastIndicator participantOpenHighLowLastIndicator() {
        return ParticipantOpenHighLowLastIndicator.get(participantOpenHighLowLastIndicatorRaw());
    }

    /**
     * Identifies the Participant Open/High/Low/Last applicable to the transaction
     *
     * @return the value as it was sent
     */
    public char participantOpenHighLowLastIndicatorRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_OPEN_HIGH_LOW_LAST_INDICATOR_OFFSET) & 0xFF);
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
        builder.append(", seconds=").append(seconds());
        builder.append(", nanoseconds=").append(nanoseconds());
        builder.append(", messageId=").append(messageId());
        builder.append(", transactionId=").append(transactionId());
        builder.append(", participantReferenceNumber=").append(participantReferenceNumber());
        builder.append(", securitySymbol=").append(securitySymbol());
        SaleCondition saleCondition = saleCondition();
        if (saleCondition == null) {
            builder.append(", saleCondition=").append(saleConditionRaw());
        }
        else {
            builder.append(", saleCondition=").append(saleCondition.name());
        }
        SaleConditionCategory saleConditionCategory = saleConditionCategory();
        if (saleConditionCategory == null) {
            builder.append(", saleConditionCategory=").append(saleConditionCategoryRaw());
        }
        else {
            builder.append(", saleConditionCategory=").append(saleConditionCategory.name());
        }
        builder.append(", tradePrice=").append(tradePrice());
        builder.append(", fractionalTradeVolume=").append(fractionalTradeVolume());
        PrimaryListingMarketParticipantId primaryListingMarketParticipantId = primaryListingMarketParticipantId();
        if (primaryListingMarketParticipantId == null) {
            builder.append(", primaryListingMarketParticipantId=").append(primaryListingMarketParticipantIdRaw());
        }
        else {
            builder.append(", primaryListingMarketParticipantId=").append(primaryListingMarketParticipantId.name());
        }
        ConsolidatedHighLowLastIndicator consolidatedHighLowLastIndicator = consolidatedHighLowLastIndicator();
        if (consolidatedHighLowLastIndicator == null) {
            builder.append(", consolidatedHighLowLastIndicator=").append(consolidatedHighLowLastIndicatorRaw());
        }
        else {
            builder.append(", consolidatedHighLowLastIndicator=").append(consolidatedHighLowLastIndicator.name());
        }
        ParticipantOpenHighLowLastIndicator participantOpenHighLowLastIndicator = participantOpenHighLowLastIndicator();
        if (participantOpenHighLowLastIndicator == null) {
            builder.append(", participantOpenHighLowLastIndicator=").append(participantOpenHighLowLastIndicatorRaw());
        }
        else {
            builder.append(", participantOpenHighLowLastIndicator=").append(participantOpenHighLowLastIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
