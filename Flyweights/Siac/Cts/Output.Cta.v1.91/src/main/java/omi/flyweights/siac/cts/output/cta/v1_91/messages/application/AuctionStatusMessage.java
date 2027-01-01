package omi.flyweights.siac.cts.output.cta.v1_91.messages.application;

import omi.flyweights.siac.cts.output.cta.v1_91.enums.FinancialStatusIndicator;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.ParticipantId;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.PrimaryListingMarketParticipantId;
import omi.flyweights.siac.cts.output.cta.v1_91.enums.ShortSaleRestrictionIndicator;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Codec;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v1_91.types.Message;
import omi.flyweights.siac.cts.output.cta.v1_91.types.TextView;

/**
 * Represents the AuctionStatusMessage message from the Output protocol.
 *
 * <p>
 * The Auction Status message is used when a Participant in a Cta eligible security, Local Issue or a Bond requires Auction Information
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AuctionStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Auction Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 124;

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
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 33;

    /**
     * Where {@link #auctionCollarReferencePrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_REFERENCE_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #auctionCollarReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #auctionCollarUpperThresholdPrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_OFFSET = 42;

    /**
     * The decimal places of {@link #auctionCollarUpperThresholdPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_DECIMALS = 6;

    /**
     * Where {@link #auctionCollarLowerThresholdPrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_OFFSET = 50;

    /**
     * The decimal places of {@link #auctionCollarLowerThresholdPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_DECIMALS = 6;

    /**
     * Where {@link #numberOfExtensions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_EXTENSIONS_OFFSET = 58;

    /**
     * Where {@link #shortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 59;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 60;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 61;

    /**
     * Where {@link #futureUse()} starts, from the message's start.
     */
    public static final int FUTURE_USE_OFFSET = 62;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView futureUseView = new TextView(62, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AuctionStatusMessage() {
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
     * Participant or Processor that generated the message
     *
     * @return the value, or null when the protocol declares none for {@link #participantIdRaw()}
     */
    public ParticipantId participantId() {
        return ParticipantId.get(participantIdRaw());
    }

    /**
     * Participant or Processor that generated the message
     *
     * @return the value as it was sent
     */
    public char participantIdRaw() {
        return (char) (buffer.getByte(offset + PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * contains the number of seconds from Epoch 1/1/1970, 00:00:00 UTC
     *
     * @return the value
     */
    public long seconds() {
        return Codec.getIntBE(buffer, offset + SECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Nanosecond portion of the time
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
     * The Transaction Id will be populated by CQS and is Reserved for Internal Use only
     *
     * @return the value
     */
    public long transactionId() {
        return Codec.getIntBE(buffer, offset + TRANSACTION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Participant Reference Number is a pass-thru of the inbound Participant Reference number assigned to a transaction
     *
     * @return the value
     */
    public long participantReferenceNumber() {
        return Codec.getLongBE(buffer, offset + PARTICIPANT_REFERENCE_NUMBER_OFFSET);
    }

    /**
     * Contains the security symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * The Auction Collar Reference Price represents the price used by the exchange to establish the Auction Collar
     *
     * @return the raw integer, the value times ten to the power of AUCTION_COLLAR_REFERENCE_PRICE_DECIMALS
     */
    public long auctionCollarReferencePrice() {
        return Codec.getLongBE(buffer, offset + AUCTION_COLLAR_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Represents the latest upper threshold price of the Auction Collar. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_DECIMALS
     */
    public long auctionCollarUpperThresholdPrice() {
        return Codec.getLongBE(buffer, offset + AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_OFFSET);
    }

    /**
     * Represents the latest lower threshold price of the Auction Collar. The lower threshold price of the Auction Collar is the lowest price of the auction collar, if any
     *
     * @return the raw integer, the value times ten to the power of AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_DECIMALS
     */
    public long auctionCollarLowerThresholdPrice() {
        return Codec.getLongBE(buffer, offset + AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_OFFSET);
    }

    /**
     * Identifies the number of manual or automatic extensions the applicable auction has received
     *
     * @return the value
     */
    public short numberOfExtensions() {
        return (short) (buffer.getByte(offset + NUMBER_OF_EXTENSIONS_OFFSET) & 0xFF);
    }

    /**
     * Identifies whether or not a Short Sale Restriction is in effect for a security
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleRestrictionIndicatorRaw()}
     */
    public ShortSaleRestrictionIndicator shortSaleRestrictionIndicator() {
        return ShortSaleRestrictionIndicator.get(shortSaleRestrictionIndicatorRaw());
    }

    /**
     * Identifies whether or not a Short Sale Restriction is in effect for a security
     *
     * @return the value as it was sent
     */
    public char shortSaleRestrictionIndicatorRaw() {
        return (char) (buffer.getByte(offset + SHORT_SALE_RESTRICTION_INDICATOR_OFFSET) & 0xFF);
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
     * Identifies the financial status of the security.
     *
     * @return the value, or null when the protocol declares none for {@link #financialStatusIndicatorRaw()}
     */
    public FinancialStatusIndicator financialStatusIndicator() {
        return FinancialStatusIndicator.get(financialStatusIndicatorRaw());
    }

    /**
     * Identifies the financial status of the security.
     *
     * @return the value as it was sent
     */
    public char financialStatusIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_STATUS_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Field is reserved for future use.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView futureUse() {
        return futureUseView.wrap(buffer, offset + FUTURE_USE_OFFSET);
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
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", auctionCollarReferencePrice=").append(Long.toUnsignedString(auctionCollarReferencePrice()));
        builder.append(", auctionCollarUpperThresholdPrice=").append(Long.toUnsignedString(auctionCollarUpperThresholdPrice()));
        builder.append(", auctionCollarLowerThresholdPrice=").append(Long.toUnsignedString(auctionCollarLowerThresholdPrice()));
        builder.append(", numberOfExtensions=").append(numberOfExtensions());
        ShortSaleRestrictionIndicator shortSaleRestrictionIndicator = shortSaleRestrictionIndicator();
        if (shortSaleRestrictionIndicator == null) {
            builder.append(", shortSaleRestrictionIndicator=").append(shortSaleRestrictionIndicatorRaw());
        }
        else {
            builder.append(", shortSaleRestrictionIndicator=").append(shortSaleRestrictionIndicator.name());
        }
        PrimaryListingMarketParticipantId primaryListingMarketParticipantId = primaryListingMarketParticipantId();
        if (primaryListingMarketParticipantId == null) {
            builder.append(", primaryListingMarketParticipantId=").append(primaryListingMarketParticipantIdRaw());
        }
        else {
            builder.append(", primaryListingMarketParticipantId=").append(primaryListingMarketParticipantId.name());
        }
        FinancialStatusIndicator financialStatusIndicator = financialStatusIndicator();
        if (financialStatusIndicator == null) {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicatorRaw());
        }
        else {
            builder.append(", financialStatusIndicator=").append(financialStatusIndicator.name());
        }
        builder.append(", futureUse=").append(futureUse());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
