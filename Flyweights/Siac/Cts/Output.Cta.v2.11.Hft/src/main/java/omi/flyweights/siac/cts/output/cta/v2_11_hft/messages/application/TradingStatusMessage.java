package omi.flyweights.siac.cts.output.cta.v2_11_hft.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.FinancialStatusIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.HaltReason;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.LimitUpLimitDownLuldIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.PrimaryListingMarketParticipantId;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.SecurityStatus;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.ShortSaleRestrictionIndicator;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.TextView;

/**
 * Represents the TradingStatusMessage message from the Output protocol.
 *
 * <p>
 * Transmitted when a Participant in a CTA eligible security, Local Issue or a Bond elects to notify CTS of a Trading Halt, a Trading Resume, a Price Indication or a Market Imbalance
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 50;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 11;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #highIndicationPriceUpperLimitPriceBand()} starts, from the message's start.
     */
    public static final int HIGH_INDICATION_PRICE_UPPER_LIMIT_PRICE_BAND_OFFSET = 20;

    /**
     * The decimal places of {@link #highIndicationPriceUpperLimitPriceBand()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_INDICATION_PRICE_UPPER_LIMIT_PRICE_BAND_DECIMALS = 6;

    /**
     * Where {@link #lowIndicationPriceLowerLimitPriceBand()} starts, from the message's start.
     */
    public static final int LOW_INDICATION_PRICE_LOWER_LIMIT_PRICE_BAND_OFFSET = 28;

    /**
     * The decimal places of {@link #lowIndicationPriceLowerLimitPriceBand()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_INDICATION_PRICE_LOWER_LIMIT_PRICE_BAND_DECIMALS = 6;

    /**
     * Where {@link #buyVolume()} starts, from the message's start.
     */
    public static final int BUY_VOLUME_OFFSET = 36;

    /**
     * Where {@link #sellVolume()} starts, from the message's start.
     */
    public static final int SELL_VOLUME_OFFSET = 40;

    /**
     * Where {@link #securityStatus()} starts, from the message's start.
     */
    public static final int SECURITY_STATUS_OFFSET = 44;

    /**
     * Where {@link #haltReason()} starts, from the message's start.
     */
    public static final int HALT_REASON_OFFSET = 45;

    /**
     * Where {@link #shortSaleRestrictionIndicator()} starts, from the message's start.
     */
    public static final int SHORT_SALE_RESTRICTION_INDICATOR_OFFSET = 46;

    /**
     * Where {@link #primaryListingMarketParticipantId()} starts, from the message's start.
     */
    public static final int PRIMARY_LISTING_MARKET_PARTICIPANT_ID_OFFSET = 47;

    /**
     * Where {@link #financialStatusIndicator()} starts, from the message's start.
     */
    public static final int FINANCIAL_STATUS_INDICATOR_OFFSET = 48;

    /**
     * Where {@link #limitUpLimitDownLuldIndicator()} starts, from the message's start.
     */
    public static final int LIMIT_UP_LIMIT_DOWN_LULD_INDICATOR_OFFSET = 49;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusMessage() {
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
     * Represents the last price for that security either on a Consolidated or an individual Participant basis at the time it is disseminated. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Represents an approximation of what the high end Offer price of a security's trading range may be, or the upper price band value for a security. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of HIGH_INDICATION_PRICE_UPPER_LIMIT_PRICE_BAND_DECIMALS
     */
    public long highIndicationPriceUpperLimitPriceBand() {
        return Codec.getLongBE(buffer, offset + HIGH_INDICATION_PRICE_UPPER_LIMIT_PRICE_BAND_OFFSET);
    }

    /**
     * Represents an approximation of what the low end Bid price of a security's trading range may be, or the lower price band value for a security. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of LOW_INDICATION_PRICE_LOWER_LIMIT_PRICE_BAND_DECIMALS
     */
    public long lowIndicationPriceLowerLimitPriceBand() {
        return Codec.getLongBE(buffer, offset + LOW_INDICATION_PRICE_LOWER_LIMIT_PRICE_BAND_OFFSET);
    }

    /**
     * Represents the reported imbalance of buy orders without matching sell orders for the security for a Participant
     *
     * @return the value
     */
    public long buyVolume() {
        return Codec.getIntBE(buffer, offset + BUY_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Represents the reported imbalance of sell orders without matching buy orders for the security for a Participant
     *
     * @return the value
     */
    public long sellVolume() {
        return Codec.getIntBE(buffer, offset + SELL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the trading status applicable to the transaction
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * Identifies the trading status applicable to the transaction
     *
     * @return the value as it was sent
     */
    public char securityStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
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

    /**
     * Identifies the Limit Up-Limit Down action related to a security
     *
     * @return the value, or null when the protocol declares none for {@link #limitUpLimitDownLuldIndicatorRaw()}
     */
    public LimitUpLimitDownLuldIndicator limitUpLimitDownLuldIndicator() {
        return LimitUpLimitDownLuldIndicator.get(limitUpLimitDownLuldIndicatorRaw());
    }

    /**
     * Identifies the Limit Up-Limit Down action related to a security
     *
     * @return the value as it was sent
     */
    public char limitUpLimitDownLuldIndicatorRaw() {
        return (char) (buffer.getByte(offset + LIMIT_UP_LIMIT_DOWN_LULD_INDICATOR_OFFSET) & 0xFF);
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
        builder.append(", lastPrice=").append(Long.toUnsignedString(lastPrice()));
        builder.append(", highIndicationPriceUpperLimitPriceBand=").append(Long.toUnsignedString(highIndicationPriceUpperLimitPriceBand()));
        builder.append(", lowIndicationPriceLowerLimitPriceBand=").append(Long.toUnsignedString(lowIndicationPriceLowerLimitPriceBand()));
        builder.append(", buyVolume=").append(buyVolume());
        builder.append(", sellVolume=").append(sellVolume());
        SecurityStatus securityStatus = securityStatus();
        if (securityStatus == null) {
            builder.append(", securityStatus=").append(securityStatusRaw());
        }
        else {
            builder.append(", securityStatus=").append(securityStatus.name());
        }
        HaltReason haltReason = haltReason();
        if (haltReason == null) {
            builder.append(", haltReason=").append(haltReasonRaw());
        }
        else {
            builder.append(", haltReason=").append(haltReason.name());
        }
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
        LimitUpLimitDownLuldIndicator limitUpLimitDownLuldIndicator = limitUpLimitDownLuldIndicator();
        if (limitUpLimitDownLuldIndicator == null) {
            builder.append(", limitUpLimitDownLuldIndicator=").append(limitUpLimitDownLuldIndicatorRaw());
        }
        else {
            builder.append(", limitUpLimitDownLuldIndicator=").append(limitUpLimitDownLuldIndicator.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
