package omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.messages.application;

import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.enums.FxRateCategory;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Codec;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Flyweight;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.Message;
import omi.flyweights.lme.lmeselect.referencepricessnapshot.lmesource.v4_18.types.TextView;

/**
 * Represents the ReferenceFxRateMessage message from the ReferencePricesSnapshot protocol.
 *
 * <p>
 * Exchange FX rates are published for the Cash prompt. Daily and Monthly Moving Average Exchange FX rates are published each day, with the Monthly Average Exchange FX rate published on the last business day of the month. MonthlyMovingAverage and MonthlyAverage are published only for the Exchange category.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ReferenceFxRateMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Reference Fx Rate Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 25;

    /**
     * Where {@link #fxRateCategory()} starts, from the message's start.
     */
    public static final int FX_RATE_CATEGORY_OFFSET = 0;

    /**
     * Where {@link #fxRateType()} starts, from the message's start.
     */
    public static final int FX_RATE_TYPE_OFFSET = 1;

    /**
     * Where {@link #businessDate()} starts, from the message's start.
     */
    public static final int BUSINESS_DATE_OFFSET = 3;

    /**
     * Where {@link #maturityDate()} starts, from the message's start.
     */
    public static final int MATURITY_DATE_OFFSET = 7;

    /**
     * Where {@link #baseCurrencyCode()} starts, from the message's start.
     */
    public static final int BASE_CURRENCY_CODE_OFFSET = 11;

    /**
     * Where {@link #targetCurrencyCode()} starts, from the message's start.
     */
    public static final int TARGET_CURRENCY_CODE_OFFSET = 14;

    /**
     * Where {@link #conversionRate()} starts, from the message's start.
     */
    public static final int CONVERSION_RATE_OFFSET = 17;

    /**
     * The decimal places of {@link #conversionRate()}: its raw integer is the value times ten to this power.
     */
    public static final int CONVERSION_RATE_DECIMALS = 6;

    private final TextView fxRateTypeView = new TextView(2, (byte) ' ', false, true);

    private final TextView baseCurrencyCodeView = new TextView(3, (byte) ' ', false, true);

    private final TextView targetCurrencyCodeView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ReferenceFxRateMessage() {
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
     * FX rate category. The specification names this field Category; it is qualified here because the Reference Price message gives a Category of its own carrying a different set of values.
     *
     * @return the value, or null when the protocol declares none for {@link #fxRateCategoryRaw()}
     */
    public FxRateCategory fxRateCategory() {
        return FxRateCategory.get(fxRateCategoryRaw());
    }

    /**
     * FX rate category. The specification names this field Category; it is qualified here because the Reference Price message gives a Category of its own carrying a different set of values.
     *
     * @return the value as it was sent
     */
    public char fxRateCategoryRaw() {
        return (char) (buffer.getByte(offset + FX_RATE_CATEGORY_OFFSET) & 0xFF);
    }

    /**
     * FX rate type. The specification names this field Type; it is qualified here because the Open Interest and Warrant Band messages give a Type of their own carrying different sets of values.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fxRateType() {
        return fxRateTypeView.wrap(buffer, offset + FX_RATE_TYPE_OFFSET);
    }

    /**
     * FX rate type. The specification names this field Type; it is qualified here because the Open Interest and Warrant Band messages give a Type of their own carrying different sets of values.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long fxRateTypeRaw() {
        return (Codec.getShortBE(buffer, offset + FX_RATE_TYPE_OFFSET) & 0xFFFFL);
    }

    /**
     * The business date on which the price was established, as YYYYMMDD.
     *
     * @return the value
     */
    public long businessDate() {
        return Codec.getIntLE(buffer, offset + BUSINESS_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The business date to which the rate applies, as YYYYMMDD.
     *
     * @return the value
     */
    public long maturityDate() {
        return Codec.getIntLE(buffer, offset + MATURITY_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The currency code according to ISO 4217.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView baseCurrencyCode() {
        return baseCurrencyCodeView.wrap(buffer, offset + BASE_CURRENCY_CODE_OFFSET);
    }

    /**
     * The currency code according to ISO 4217.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long baseCurrencyCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + BASE_CURRENCY_CODE_OFFSET);
    }

    /**
     * The currency code according to ISO 4217.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView targetCurrencyCode() {
        return targetCurrencyCodeView.wrap(buffer, offset + TARGET_CURRENCY_CODE_OFFSET);
    }

    /**
     * The currency code according to ISO 4217.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long targetCurrencyCodeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + TARGET_CURRENCY_CODE_OFFSET);
    }

    /**
     * The conversion rate between base and target currencies, in implicit six decimal place format.
     *
     * @return the raw integer, the value times ten to the power of CONVERSION_RATE_DECIMALS
     */
    public long conversionRate() {
        return Codec.getLongLE(buffer, offset + CONVERSION_RATE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        FxRateCategory fxRateCategory = fxRateCategory();
        if (fxRateCategory == null) {
            builder.append("fxRateCategory=").append(fxRateCategoryRaw());
        }
        else {
            builder.append("fxRateCategory=").append(fxRateCategory.name());
        }
        builder.append(", fxRateType=").append(fxRateType());
        builder.append(", businessDate=").append(businessDate());
        builder.append(", maturityDate=").append(maturityDate());
        builder.append(", baseCurrencyCode=").append(baseCurrencyCode());
        builder.append(", targetCurrencyCode=").append(targetCurrencyCode());
        builder.append(", conversionRate=").append(conversionRate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
