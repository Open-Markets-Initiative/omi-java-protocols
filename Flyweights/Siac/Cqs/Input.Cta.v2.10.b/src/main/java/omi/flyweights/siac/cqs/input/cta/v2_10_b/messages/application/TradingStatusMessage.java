package omi.flyweights.siac.cqs.input.cta.v2_10_b.messages.application;

import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.HaltReason;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.InstrumentType;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.SecurityStatus;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.enums.ShortSaleRestrictionIndicator;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Codec;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Flyweight;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.Message;
import omi.flyweights.siac.cqs.input.cta.v2_10_b.types.TextView;

/**
 * Represents the TradingStatusMessage message from the Input protocol.
 *
 * <p>
 * Allows a Participant that is the listing exchange to notify CQS of Trading Halts, Resumes, Indications, Imbalances, Short Sale Restriction Indicators and LULD Reference Prices. Bidirectional. Supported on both CQS and CTS input lines for redundancy.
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
    public static final int BYTE_LENGTH = 51;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 11;

    /**
     * Where {@link #lastPriceOpeningReopeningLuldReferencePrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OPENING_REOPENING_LULD_REFERENCE_PRICE_OFFSET = 12;

    /**
     * The decimal places of {@link #lastPriceOpeningReopeningLuldReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_OPENING_REOPENING_LULD_REFERENCE_PRICE_DECIMALS = 6;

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
     * Where {@link #tradingStatusId()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_ID_OFFSET = 47;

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
     * Left justified, space-filled. Root symbol may be 1 to 6 characters with remaining characters available for possible suffixes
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
     * Last price for a security; when Security Status is set to LULD Reference Price, contains the Opening (Reopening) LULD Reference Price reported by the listing exchange. Implied 6 decimal places. Optional set to zero
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_OPENING_REOPENING_LULD_REFERENCE_PRICE_DECIMALS
     */
    public long lastPriceOpeningReopeningLuldReferencePrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OPENING_REOPENING_LULD_REFERENCE_PRICE_OFFSET);
    }

    /**
     * High Indication Price for trading range or, when paired with LULD Trading Pause, the Upper Limit Price Band. Implied 6 decimal places. Optional set to zero
     *
     * @return the raw integer, the value times ten to the power of HIGH_INDICATION_PRICE_UPPER_LIMIT_PRICE_BAND_DECIMALS
     */
    public long highIndicationPriceUpperLimitPriceBand() {
        return Codec.getLongBE(buffer, offset + HIGH_INDICATION_PRICE_UPPER_LIMIT_PRICE_BAND_OFFSET);
    }

    /**
     * Low Indication Price for trading range or, when paired with LULD Trading Pause, the Lower Limit Price Band. Implied 6 decimal places. Optional set to zero
     *
     * @return the raw integer, the value times ten to the power of LOW_INDICATION_PRICE_LOWER_LIMIT_PRICE_BAND_DECIMALS
     */
    public long lowIndicationPriceLowerLimitPriceBand() {
        return Codec.getLongBE(buffer, offset + LOW_INDICATION_PRICE_LOWER_LIMIT_PRICE_BAND_OFFSET);
    }

    /**
     * Reported imbalance of buy orders without matching sell orders for the security for a Participant. Optional set to zero
     *
     * @return the value
     */
    public long buyVolume() {
        return Codec.getIntBE(buffer, offset + BUY_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reported imbalance of sell orders without matching buy orders for the security for a Participant
     *
     * @return the value
     */
    public long sellVolume() {
        return Codec.getIntBE(buffer, offset + SELL_VOLUME_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trading action on the Trading Status (Category T Type S) message
     *
     * @return the value, or null when the protocol declares none for {@link #securityStatusRaw()}
     */
    public SecurityStatus securityStatus() {
        return SecurityStatus.get(securityStatusRaw());
    }

    /**
     * Trading action on the Trading Status (Category T Type S) message
     *
     * @return the value as it was sent
     */
    public char securityStatusRaw() {
        return (char) (buffer.getByte(offset + SECURITY_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Reason for a Trading Halt
     *
     * @return the value, or null when the protocol declares none for {@link #haltReasonRaw()}
     */
    public HaltReason haltReason() {
        return HaltReason.get(haltReasonRaw());
    }

    /**
     * Reason for a Trading Halt
     *
     * @return the value as it was sent
     */
    public char haltReasonRaw() {
        return (char) (buffer.getByte(offset + HALT_REASON_OFFSET) & 0xFF);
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
     * Unique identifier for each Trading Status Message; used to eliminate duplicate Trading Status messages received over CQS and CTS input lines
     *
     * @return the value
     */
    public long tradingStatusId() {
        return Codec.getIntBE(buffer, offset + TRADING_STATUS_ID_OFFSET) & 0xFFFFFFFFL;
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
        builder.append(", lastPriceOpeningReopeningLuldReferencePrice=").append(Long.toUnsignedString(lastPriceOpeningReopeningLuldReferencePrice()));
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
        builder.append(", tradingStatusId=").append(tradingStatusId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
