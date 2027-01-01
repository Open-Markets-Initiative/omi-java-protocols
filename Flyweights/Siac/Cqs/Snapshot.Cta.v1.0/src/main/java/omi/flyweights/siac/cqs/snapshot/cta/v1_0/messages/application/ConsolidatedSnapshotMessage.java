package omi.flyweights.siac.cqs.snapshot.cta.v1_0.messages.application;

import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.FinancialStatusIndicator;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.HaltReason;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.InstrumentType;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.NationalBboLuldIndicator;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.NationalBestBidParticipantId;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.NationalBestBidQuoteCondition;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.NationalBestOfferParticipantId;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.NationalBestOfferQuoteCondition;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.ParticipantId;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.PrimaryListingMarketParticipantId;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.enums.ShortSaleRestrictionIndicator;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.Codec;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.Flyweight;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.Message;
import omi.flyweights.siac.cqs.snapshot.cta.v1_0.types.TextView;

/**
 * Represents the ConsolidatedSnapshotMessage message from the Snapshot protocol.
 *
 * <p>
 * a SIP Generated Message used to report information for each Security Symbol
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ConsolidatedSnapshotMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Consolidated Snapshot Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 96;

    /**
     * Where {@link #participantId()} starts, from the message's start.
     */
    public static final int PARTICIPANT_ID_OFFSET = 0;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 1;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 12;

    /**
     * Where {@link #lowerLimitPriceBand()} starts, from the message's start.
     */
    public static final int LOWER_LIMIT_PRICE_BAND_OFFSET = 13;

    /**
     * The decimal places of {@link #lowerLimitPriceBand()}: its raw integer is the value times ten to this power.
     */
    public static final int LOWER_LIMIT_PRICE_BAND_DECIMALS = 6;

    /**
     * Where {@link #upperLimitPriceBand()} starts, from the message's start.
     */
    public static final int UPPER_LIMIT_PRICE_BAND_OFFSET = 21;

    /**
     * The decimal places of {@link #upperLimitPriceBand()}: its raw integer is the value times ten to this power.
     */
    public static final int UPPER_LIMIT_PRICE_BAND_DECIMALS = 6;

    /**
     * Where {@link #auctionCollarReferencePrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_REFERENCE_PRICE_OFFSET = 29;

    /**
     * The decimal places of {@link #auctionCollarReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #auctionCollarUpperThresholdPrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_OFFSET = 37;

    /**
     * The decimal places of {@link #auctionCollarUpperThresholdPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_DECIMALS = 6;

    /**
     * Where {@link #auctionCollarLowerThresholdPrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_OFFSET = 45;

    /**
     * The decimal places of {@link #auctionCollarLowerThresholdPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_DECIMALS = 6;

    /**
     * Where {@link #numberOfExtensions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_EXTENSIONS_OFFSET = 53;

    /**
     * Where {@link #nationalBestBidParticipantId()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_BID_PARTICIPANT_ID_OFFSET = 54;

    /**
     * Where {@link #nationalBestBidQuoteCondition()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_BID_QUOTE_CONDITION_OFFSET = 55;

    /**
     * Where {@link #nationalBestBidPrice()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_BID_PRICE_OFFSET = 56;

    /**
     * The decimal places of {@link #nationalBestBidPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NATIONAL_BEST_BID_PRICE_DECIMALS = 6;

    /**
     * Where {@link #nationalBestBidSize()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_BID_SIZE_OFFSET = 64;

    /**
     * Where {@link #finraBestBidMarketMakerId()} starts, from the message's start.
     */
    public static final int FINRA_BEST_BID_MARKET_MAKER_ID_OFFSET = 68;

    /**
     * Where {@link #nationalBestOfferParticipantId()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_OFFER_PARTICIPANT_ID_OFFSET = 72;

    /**
     * Where {@link #nationalBestOfferQuoteCondition()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_OFFER_QUOTE_CONDITION_OFFSET = 73;

    /**
     * Where {@link #nationalBestOfferPrice()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_OFFER_PRICE_OFFSET = 74;

    /**
     * The decimal places of {@link #nationalBestOfferPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int NATIONAL_BEST_OFFER_PRICE_DECIMALS = 6;

    /**
     * Where {@link #nationalBestOfferSize()} starts, from the message's start.
     */
    public static final int NATIONAL_BEST_OFFER_SIZE_OFFSET = 82;

    /**
     * Where {@link #finraBestOfferMarketMakerId()} starts, from the message's start.
     */
    public static final int FINRA_BEST_OFFER_MARKET_MAKER_ID_OFFSET = 86;

    /**
     * Where {@link #nationalBboLuldIndicator()} starts, from the message's start.
     */
    public static final int NATIONAL_BBO_LULD_INDICATOR_OFFSET = 90;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 91;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 92;

    /**
     * Where {@link #shortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 93;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 94;

    /**
     * Where {@link #future()} starts, from the message's start.
     */
    public static final int FUTURE_OFFSET = 95;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView finraBestBidMarketMakerIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView finraBestOfferMarketMakerIdView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ConsolidatedSnapshotMessage() {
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
     * Identifies the instrument type relevant to the quote
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Identifies the instrument type relevant to the quote
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * It represents the lower price band value for a security.
     *
     * @return the raw integer, the value times ten to the power of LOWER_LIMIT_PRICE_BAND_DECIMALS
     */
    public long lowerLimitPriceBand() {
        return Codec.getLongBE(buffer, offset + LOWER_LIMIT_PRICE_BAND_OFFSET);
    }

    /**
     * It represents the upper price band value for a security
     *
     * @return the raw integer, the value times ten to the power of UPPER_LIMIT_PRICE_BAND_DECIMALS
     */
    public long upperLimitPriceBand() {
        return Codec.getLongBE(buffer, offset + UPPER_LIMIT_PRICE_BAND_OFFSET);
    }

    /**
     * The Auction Collar Reference Price represents the price used by the exchange to establish the Auction Collar.
     *
     * @return the raw integer, the value times ten to the power of AUCTION_COLLAR_REFERENCE_PRICE_DECIMALS
     */
    public long auctionCollarReferencePrice() {
        return Codec.getLongBE(buffer, offset + AUCTION_COLLAR_REFERENCE_PRICE_OFFSET);
    }

    /**
     * Represents the latest upper threshold price of the Auction Collar
     *
     * @return the raw integer, the value times ten to the power of AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_DECIMALS
     */
    public long auctionCollarUpperThresholdPrice() {
        return Codec.getLongBE(buffer, offset + AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_OFFSET);
    }

    /**
     * Represents the latest lower threshold price of the Auction Collar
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
     * Identifies the Participant that submitted the Best Bid on a consolidated basis
     *
     * @return the value, or null when the protocol declares none for {@link #nationalBestBidParticipantIdRaw()}
     */
    public NationalBestBidParticipantId nationalBestBidParticipantId() {
        return NationalBestBidParticipantId.get(nationalBestBidParticipantIdRaw());
    }

    /**
     * Identifies the Participant that submitted the Best Bid on a consolidated basis
     *
     * @return the value as it was sent
     */
    public char nationalBestBidParticipantIdRaw() {
        return (char) (buffer.getByte(offset + NATIONAL_BEST_BID_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Quote Condition associated with the Best Bid Price on a consolidated basis
     *
     * @return the value, or null when the protocol declares none for {@link #nationalBestBidQuoteConditionRaw()}
     */
    public NationalBestBidQuoteCondition nationalBestBidQuoteCondition() {
        return NationalBestBidQuoteCondition.get(nationalBestBidQuoteConditionRaw());
    }

    /**
     * Identifies the Quote Condition associated with the Best Bid Price on a consolidated basis
     *
     * @return the value as it was sent
     */
    public char nationalBestBidQuoteConditionRaw() {
        return (char) (buffer.getByte(offset + NATIONAL_BEST_BID_QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Represents the Best Bid Price on a consolidated basis
     *
     * @return the raw integer, the value times ten to the power of NATIONAL_BEST_BID_PRICE_DECIMALS
     */
    public long nationalBestBidPrice() {
        return Codec.getLongBE(buffer, offset + NATIONAL_BEST_BID_PRICE_OFFSET);
    }

    /**
     * Represents the Best Bid Size associated with the Best Bid Price on a consolidated basis
     *
     * @return the value
     */
    public long nationalBestBidSize() {
        return Codec.getIntBE(buffer, offset + NATIONAL_BEST_BID_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Bid Market Maker identifier of the Market Maker that had the FINRA Best Bid (FBBO).
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView finraBestBidMarketMakerId() {
        return finraBestBidMarketMakerIdView.wrap(buffer, offset + FINRA_BEST_BID_MARKET_MAKER_ID_OFFSET);
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Bid Market Maker identifier of the Market Maker that had the FINRA Best Bid (FBBO).
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long finraBestBidMarketMakerIdRaw() {
        return (Codec.getIntBE(buffer, offset + FINRA_BEST_BID_MARKET_MAKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Identifies the Participant that submitted the Best Offer on a consolidated basis
     *
     * @return the value, or null when the protocol declares none for {@link #nationalBestOfferParticipantIdRaw()}
     */
    public NationalBestOfferParticipantId nationalBestOfferParticipantId() {
        return NationalBestOfferParticipantId.get(nationalBestOfferParticipantIdRaw());
    }

    /**
     * Identifies the Participant that submitted the Best Offer on a consolidated basis
     *
     * @return the value as it was sent
     */
    public char nationalBestOfferParticipantIdRaw() {
        return (char) (buffer.getByte(offset + NATIONAL_BEST_OFFER_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Quote Condition associated with the Best Offer Price on a consolidated basis
     *
     * @return the value, or null when the protocol declares none for {@link #nationalBestOfferQuoteConditionRaw()}
     */
    public NationalBestOfferQuoteCondition nationalBestOfferQuoteCondition() {
        return NationalBestOfferQuoteCondition.get(nationalBestOfferQuoteConditionRaw());
    }

    /**
     * Identifies the Quote Condition associated with the Best Offer Price on a consolidated basis
     *
     * @return the value as it was sent
     */
    public char nationalBestOfferQuoteConditionRaw() {
        return (char) (buffer.getByte(offset + NATIONAL_BEST_OFFER_QUOTE_CONDITION_OFFSET) & 0xFF);
    }

    /**
     * Represents the Best Bid Price on a consolidated basis
     *
     * @return the raw integer, the value times ten to the power of NATIONAL_BEST_OFFER_PRICE_DECIMALS
     */
    public long nationalBestOfferPrice() {
        return Codec.getLongBE(buffer, offset + NATIONAL_BEST_OFFER_PRICE_OFFSET);
    }

    /**
     * Represents the Best Offer Size associated with the Best Bid Price on a consolidated basis
     *
     * @return the value
     */
    public long nationalBestOfferSize() {
        return Codec.getIntBE(buffer, offset + NATIONAL_BEST_OFFER_SIZE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Offer Market Maker identifier of the Market Maker that had the FINRA Best Offer
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView finraBestOfferMarketMakerId() {
        return finraBestOfferMarketMakerIdView.wrap(buffer, offset + FINRA_BEST_OFFER_MARKET_MAKER_ID_OFFSET);
    }

    /**
     * Contains the FINRA ADF provided FINRA Best Offer Market Maker identifier of the Market Maker that had the FINRA Best Offer
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long finraBestOfferMarketMakerIdRaw() {
        return (Codec.getIntBE(buffer, offset + FINRA_BEST_OFFER_MARKET_MAKER_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Indicates the affect that the Limit Up-Limit Down Price Band changes have on the National Best Bid and National Best Offer
     *
     * @return the value, or null when the protocol declares none for {@link #nationalBboLuldIndicatorRaw()}
     */
    public NationalBboLuldIndicator nationalBboLuldIndicator() {
        return NationalBboLuldIndicator.get(nationalBboLuldIndicatorRaw());
    }

    /**
     * Indicates the affect that the Limit Up-Limit Down Price Band changes have on the National Best Bid and National Best Offer
     *
     * @return the value as it was sent
     */
    public char nationalBboLuldIndicatorRaw() {
        return (char) (buffer.getByte(offset + NATIONAL_BBO_LULD_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Primary Listing Market for a security
     *
     * @return the value, or null when the protocol declares none for {@link #primaryListingMarketParticipantIdRaw()}
     */
    public PrimaryListingMarketParticipantId primaryListingMarketParticipantId() {
        return PrimaryListingMarketParticipantId.get(primaryListingMarketParticipantIdRaw());
    }

    /**
     * Identifies the Primary Listing Market for a security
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
     * Identifies whether or not a Short Sale Restriction is in effect
     *
     * @return the value, or null when the protocol declares none for {@link #shortSaleRestrictionIndicatorRaw()}
     */
    public ShortSaleRestrictionIndicator shortSaleRestrictionIndicator() {
        return ShortSaleRestrictionIndicator.get(shortSaleRestrictionIndicatorRaw());
    }

    /**
     * Identifies whether or not a Short Sale Restriction is in effect
     *
     * @return the value as it was sent
     */
    public char shortSaleRestrictionIndicatorRaw() {
        return (char) (buffer.getByte(offset + SHORT_SALE_RESTRICTION_INDICATOR_OFFSET) & 0xFF);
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

    /**
     * Field is reserved for future use.
     *
     * @return the character
     */
    public char future() {
        return (char) (buffer.getByte(offset + FUTURE_OFFSET) & 0xFF);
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
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", lowerLimitPriceBand=").append(Long.toUnsignedString(lowerLimitPriceBand()));
        builder.append(", upperLimitPriceBand=").append(Long.toUnsignedString(upperLimitPriceBand()));
        builder.append(", auctionCollarReferencePrice=").append(Long.toUnsignedString(auctionCollarReferencePrice()));
        builder.append(", auctionCollarUpperThresholdPrice=").append(Long.toUnsignedString(auctionCollarUpperThresholdPrice()));
        builder.append(", auctionCollarLowerThresholdPrice=").append(Long.toUnsignedString(auctionCollarLowerThresholdPrice()));
        builder.append(", numberOfExtensions=").append(numberOfExtensions());
        NationalBestBidParticipantId nationalBestBidParticipantId = nationalBestBidParticipantId();
        if (nationalBestBidParticipantId == null) {
            builder.append(", nationalBestBidParticipantId=").append(nationalBestBidParticipantIdRaw());
        }
        else {
            builder.append(", nationalBestBidParticipantId=").append(nationalBestBidParticipantId.name());
        }
        NationalBestBidQuoteCondition nationalBestBidQuoteCondition = nationalBestBidQuoteCondition();
        if (nationalBestBidQuoteCondition == null) {
            builder.append(", nationalBestBidQuoteCondition=").append(nationalBestBidQuoteConditionRaw());
        }
        else {
            builder.append(", nationalBestBidQuoteCondition=").append(nationalBestBidQuoteCondition.name());
        }
        builder.append(", nationalBestBidPrice=").append(Long.toUnsignedString(nationalBestBidPrice()));
        builder.append(", nationalBestBidSize=").append(nationalBestBidSize());
        builder.append(", finraBestBidMarketMakerId=").append(finraBestBidMarketMakerId());
        NationalBestOfferParticipantId nationalBestOfferParticipantId = nationalBestOfferParticipantId();
        if (nationalBestOfferParticipantId == null) {
            builder.append(", nationalBestOfferParticipantId=").append(nationalBestOfferParticipantIdRaw());
        }
        else {
            builder.append(", nationalBestOfferParticipantId=").append(nationalBestOfferParticipantId.name());
        }
        NationalBestOfferQuoteCondition nationalBestOfferQuoteCondition = nationalBestOfferQuoteCondition();
        if (nationalBestOfferQuoteCondition == null) {
            builder.append(", nationalBestOfferQuoteCondition=").append(nationalBestOfferQuoteConditionRaw());
        }
        else {
            builder.append(", nationalBestOfferQuoteCondition=").append(nationalBestOfferQuoteCondition.name());
        }
        builder.append(", nationalBestOfferPrice=").append(Long.toUnsignedString(nationalBestOfferPrice()));
        builder.append(", nationalBestOfferSize=").append(nationalBestOfferSize());
        builder.append(", finraBestOfferMarketMakerId=").append(finraBestOfferMarketMakerId());
        NationalBboLuldIndicator nationalBboLuldIndicator = nationalBboLuldIndicator();
        if (nationalBboLuldIndicator == null) {
            builder.append(", nationalBboLuldIndicator=").append(nationalBboLuldIndicatorRaw());
        }
        else {
            builder.append(", nationalBboLuldIndicator=").append(nationalBboLuldIndicator.name());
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
        ShortSaleRestrictionIndicator shortSaleRestrictionIndicator = shortSaleRestrictionIndicator();
        if (shortSaleRestrictionIndicator == null) {
            builder.append(", shortSaleRestrictionIndicator=").append(shortSaleRestrictionIndicatorRaw());
        }
        else {
            builder.append(", shortSaleRestrictionIndicator=").append(shortSaleRestrictionIndicator.name());
        }
        HaltReason haltReason = haltReason();
        if (haltReason == null) {
            builder.append(", haltReason=").append(haltReasonRaw());
        }
        else {
            builder.append(", haltReason=").append(haltReason.name());
        }
        builder.append(", future=").append(future());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
