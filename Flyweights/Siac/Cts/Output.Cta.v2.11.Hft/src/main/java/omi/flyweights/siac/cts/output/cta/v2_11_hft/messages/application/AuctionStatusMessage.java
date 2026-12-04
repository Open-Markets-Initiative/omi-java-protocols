package omi.flyweights.siac.cts.output.cta.v2_11_hft.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.FinancialStatusIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.PrimaryListingMarketParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.ShortSaleRestrictionIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.TextView;

/**
 * Represents the AuctionStatusMessage message from the Output protocol.
 *
 * <p>
 * Used when a Participant in a CTA eligible security, Local Issue or a Bond requires Auction Information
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
    public static final int BYTE_LENGTH = 102;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 11;

    /**
     * Where {@link #auctionCollarReferencePrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_REFERENCE_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #auctionCollarReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_REFERENCE_PRICE_DECIMALS = 6;

    /**
     * Where {@link #auctionCollarUpperThresholdPrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_OFFSET = 20;

    /**
     * The decimal places of {@link #auctionCollarUpperThresholdPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_UPPER_THRESHOLD_PRICE_DECIMALS = 6;

    /**
     * Where {@link #auctionCollarLowerThresholdPrice()} starts, from the message's start.
     */
    public static final int AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_OFFSET = 28;

    /**
     * The decimal places of {@link #auctionCollarLowerThresholdPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int AUCTION_COLLAR_LOWER_THRESHOLD_PRICE_DECIMALS = 6;

    /**
     * Where {@link #numberOfExtensions()} starts, from the message's start.
     */
    public static final int NUMBER_OF_EXTENSIONS_OFFSET = 36;

    /**
     * Where {@link #shortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 37;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 38;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 39;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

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
     * Represents the price used by the exchange to establish the Auction Collar. Has implied 6 decimal places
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
     * Represents the latest lower threshold price of the Auction Collar. Has implied 6 decimal places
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

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbol=").append(securitySymbol());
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
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
