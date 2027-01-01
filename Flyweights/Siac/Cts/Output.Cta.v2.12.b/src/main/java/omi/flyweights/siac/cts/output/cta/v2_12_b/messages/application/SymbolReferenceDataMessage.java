package omi.flyweights.siac.cts.output.cta.v2_12_b.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.EtpIdentifier;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.FinancialStatusIndicator;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.HaltReason;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.Ipo;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.LuldTier;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.MinimumPriceIncrementIndicator;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.ParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.PrimaryListingMarketParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.ShortSaleRestrictionIndicator;
import omi.flyweights.siac.cts.output.cta.v2_12_b.enums.Test;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_12_b.types.TextView;

/**
 * Represents the SymbolReferenceDataMessage message from the Output protocol.
 *
 * <p>
 * Symbol Reference Data message
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SymbolReferenceDataMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Symbol Reference Data Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 205;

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
     * Where {@link #priorSecuritySymbol()} starts, from the message's start.
     */
    public static final int PRIOR_SECURITY_SYMBOL_OFFSET = 33;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 44;

    /**
     * Where {@link #primaryListingMarketPreviousClosingPrice()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PREVIOUS_CLOSING_PRICE_OFFSET = 45;

    /**
     * The decimal places of {@link #primaryListingMarketPreviousClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRIMARY_LISTING_MARKET_PREVIOUS_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #consolidatedClosingPrice()} starts, from the message's start.
     */
    public static final int CONSOLIDATED_CLOSING_PRICE_OFFSET = 53;

    /**
     * The decimal places of {@link #consolidatedClosingPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int CONSOLIDATED_CLOSING_PRICE_DECIMALS = 6;

    /**
     * Where {@link #roundLotSize()} starts, from the message's start.
     */
    public static final int ROUND_LOT_SIZE_OFFSET = 61;

    /**
     * Where {@link #minimumPriceIncrementIndicator()} starts, from the message's start.
     */
    public static final int MINIMUM_PRICE_INCREMENT_INDICATOR_OFFSET = 63;

    /**
     * Where {@link #luldTier()} starts, from the message's start.
     */
    public static final int LULD_TIER_OFFSET = 64;

    /**
     * Where {@link #luldLeverageRatio()} starts, from the message's start.
     */
    public static final int LULD_LEVERAGE_RATIO_OFFSET = 65;

    /**
     * The decimal places of {@link #luldLeverageRatio()}: its raw integer is the value times ten to this power.
     */
    public static final int LULD_LEVERAGE_RATIO_DECIMALS = 6;

    /**
     * Where {@link #test()} starts, from the message's start.
     */
    public static final int TEST_OFFSET = 69;

    /**
     * Where {@link #ipo()} starts, from the message's start.
     */
    public static final int IPO_OFFSET = 70;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 71;

    /**
     * Where {@link #shortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 72;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 73;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 74;

    /**
     * Where {@link #etpIdentifier()} starts, from the message's start.
     */
    public static final int ETP_IDENTIFIER_OFFSET = 75;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    private final TextView priorSecuritySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SymbolReferenceDataMessage() {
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
     * Contains the prior Security Symbol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priorSecuritySymbol() {
        return priorSecuritySymbolView.wrap(buffer, offset + PRIOR_SECURITY_SYMBOL_OFFSET);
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
     * Represents the previous closing price for the primary listing market. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of PRIMARY_LISTING_MARKET_PREVIOUS_CLOSING_PRICE_DECIMALS
     */
    public long primaryListingMarketPreviousClosingPrice() {
        return Codec.getLongBE(buffer, offset + PRIMARY_LISTING_MARKET_PREVIOUS_CLOSING_PRICE_OFFSET);
    }

    /**
     * Represents the consolidated closing price. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of CONSOLIDATED_CLOSING_PRICE_DECIMALS
     */
    public long consolidatedClosingPrice() {
        return Codec.getLongBE(buffer, offset + CONSOLIDATED_CLOSING_PRICE_OFFSET);
    }

    /**
     * Round-lot size for a symbol can consist of 1, 10, 40 or 100 shares
     *
     * @return the value
     */
    public int roundLotSize() {
        return Codec.getShortBE(buffer, offset + ROUND_LOT_SIZE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifies the applicable tick size for a symbol
     *
     * @return the value, or null when the protocol declares none for {@link #minimumPriceIncrementIndicatorRaw()}
     */
    public MinimumPriceIncrementIndicator minimumPriceIncrementIndicator() {
        return MinimumPriceIncrementIndicator.get(minimumPriceIncrementIndicatorRaw());
    }

    /**
     * Identifies the applicable tick size for a symbol
     *
     * @return the value as it was sent
     */
    public char minimumPriceIncrementIndicatorRaw() {
        return (char) (buffer.getByte(offset + MINIMUM_PRICE_INCREMENT_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Identifies the Limit Up Limit Down tier of the security symbol
     *
     * @return the value, or null when the protocol declares none for {@link #luldTierRaw()}
     */
    public LuldTier luldTier() {
        return LuldTier.get(luldTierRaw());
    }

    /**
     * Identifies the Limit Up Limit Down tier of the security symbol
     *
     * @return the value as it was sent
     */
    public char luldTierRaw() {
        return (char) (buffer.getByte(offset + LULD_TIER_OFFSET) & 0xFF);
    }

    /**
     * Represents the Leverage ratio associated with the LULD Tier of the security symbol. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of LULD_LEVERAGE_RATIO_DECIMALS
     */
    public long luldLeverageRatio() {
        return Codec.getIntBE(buffer, offset + LULD_LEVERAGE_RATIO_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies whether the security symbol is a test symbol
     *
     * @return the value, or null when the protocol declares none for {@link #testRaw()}
     */
    public Test test() {
        return Test.get(testRaw());
    }

    /**
     * Identifies whether the security symbol is a test symbol
     *
     * @return the value as it was sent
     */
    public char testRaw() {
        return (char) (buffer.getByte(offset + TEST_OFFSET) & 0xFF);
    }

    /**
     * Identifies whether the security symbol is an IPO
     *
     * @return the value, or null when the protocol declares none for {@link #ipoRaw()}
     */
    public Ipo ipo() {
        return Ipo.get(ipoRaw());
    }

    /**
     * Identifies whether the security symbol is an IPO
     *
     * @return the value as it was sent
     */
    public char ipoRaw() {
        return (char) (buffer.getByte(offset + IPO_OFFSET) & 0xFF);
    }

    /**
     * Identifies the financial status of the security
     *
     * @return the value, or null when the protocol declares none for {@link #financialStatusIndicatorRaw()}
     */
    public FinancialStatusIndicator financialStatusIndicator() {
        return FinancialStatusIndicator.get(financialStatusIndicatorRaw());
    }

    /**
     * Identifies the financial status of the security
     *
     * @return the value as it was sent
     */
    public char financialStatusIndicatorRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_STATUS_INDICATOR_OFFSET) & 0xFF);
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
     * Identifies whether the symbol is an ETP
     *
     * @return the value, or null when the protocol declares none for {@link #etpIdentifierRaw()}
     */
    public EtpIdentifier etpIdentifier() {
        return EtpIdentifier.get(etpIdentifierRaw());
    }

    /**
     * Identifies whether the symbol is an ETP
     *
     * @return the value as it was sent
     */
    public char etpIdentifierRaw() {
        return (char) (buffer.getByte(offset + ETP_IDENTIFIER_OFFSET) & 0xFF);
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
        builder.append(", priorSecuritySymbol=").append(priorSecuritySymbol());
        PrimaryListingMarketParticipantId primaryListingMarketParticipantId = primaryListingMarketParticipantId();
        if (primaryListingMarketParticipantId == null) {
            builder.append(", primaryListingMarketParticipantId=").append(primaryListingMarketParticipantIdRaw());
        }
        else {
            builder.append(", primaryListingMarketParticipantId=").append(primaryListingMarketParticipantId.name());
        }
        builder.append(", primaryListingMarketPreviousClosingPrice=").append(Long.toUnsignedString(primaryListingMarketPreviousClosingPrice()));
        builder.append(", consolidatedClosingPrice=").append(Long.toUnsignedString(consolidatedClosingPrice()));
        builder.append(", roundLotSize=").append(roundLotSize());
        MinimumPriceIncrementIndicator minimumPriceIncrementIndicator = minimumPriceIncrementIndicator();
        if (minimumPriceIncrementIndicator == null) {
            builder.append(", minimumPriceIncrementIndicator=").append(minimumPriceIncrementIndicatorRaw());
        }
        else {
            builder.append(", minimumPriceIncrementIndicator=").append(minimumPriceIncrementIndicator.name());
        }
        LuldTier luldTier = luldTier();
        if (luldTier == null) {
            builder.append(", luldTier=").append(luldTierRaw());
        }
        else {
            builder.append(", luldTier=").append(luldTier.name());
        }
        builder.append(", luldLeverageRatio=").append(luldLeverageRatio());
        Test test = test();
        if (test == null) {
            builder.append(", test=").append(testRaw());
        }
        else {
            builder.append(", test=").append(test.name());
        }
        Ipo ipo = ipo();
        if (ipo == null) {
            builder.append(", ipo=").append(ipoRaw());
        }
        else {
            builder.append(", ipo=").append(ipo.name());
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
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        EtpIdentifier etpIdentifier = etpIdentifier();
        if (etpIdentifier == null) {
            builder.append(", etpIdentifier=").append(etpIdentifierRaw());
        }
        else {
            builder.append(", etpIdentifier=").append(etpIdentifier.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
