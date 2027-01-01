package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application;

import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.FinancialProductType;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Codec;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Flyweight;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.TextView;

/**
 * Represents the EtpSummaryMessage message from the Gids protocol.
 *
 * <p>
 * Relays the summary of the current trading day's IPV activity for an ETF or the IIV activity for an ETMF.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EtpSummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Etp Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 73;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #financialProductType()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_TYPE_OFFSET = 4;

    /**
     * Where {@link #summaryType()} starts, from the message's start.
     */
    public static final int SUMMARY_TYPE_OFFSET = 5;

    /**
     * Where {@link #ipvOrIivSymbol()} starts, from the message's start.
     */
    public static final int IPV_OR_IIV_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #sodValue()} starts, from the message's start.
     */
    public static final int SOD_VALUE_OFFSET = 26;

    /**
     * The decimal places of {@link #sodValue()}: its raw integer is the value times ten to this power.
     */
    public static final int SOD_VALUE_DECIMALS = 11;

    /**
     * Where {@link #high()} starts, from the message's start.
     */
    public static final int HIGH_OFFSET = 34;

    /**
     * The decimal places of {@link #high()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_DECIMALS = 11;

    /**
     * Where {@link #low()} starts, from the message's start.
     */
    public static final int LOW_OFFSET = 42;

    /**
     * The decimal places of {@link #low()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_DECIMALS = 11;

    /**
     * Where {@link #eodValue()} starts, from the message's start.
     */
    public static final int EOD_VALUE_OFFSET = 50;

    /**
     * The decimal places of {@link #eodValue()}: its raw integer is the value times ten to this power.
     */
    public static final int EOD_VALUE_DECIMALS = 11;

    /**
     * Where {@link #netChange()} starts, from the message's start.
     */
    public static final int NET_CHANGE_OFFSET = 58;

    /**
     * The decimal places of {@link #netChange()}: its raw integer is the value times ten to this power.
     */
    public static final int NET_CHANGE_DECIMALS = 11;

    /**
     * Where {@link #effectiveDate()} starts, from the message's start.
     */
    public static final int EFFECTIVE_DATE_OFFSET = 66;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 70;

    private final TextView summaryTypeView = new TextView(3, (byte) ' ', false, true);

    private final TextView ipvOrIivSymbolView = new TextView(18, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EtpSummaryMessage() {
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
     * Reflects nanosecond portion of timestamp.
     *
     * @return the value
     */
    public int nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET);
    }

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the value, or null when the protocol declares none for {@link #financialProductTypeRaw()}
     */
    public FinancialProductType financialProductType() {
        return FinancialProductType.get(financialProductTypeRaw());
    }

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the value as it was sent
     */
    public char financialProductTypeRaw() {
        return (char) (buffer.getByte(offset + FINANCIAL_PRODUCT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Summary type
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView summaryType() {
        return summaryTypeView.wrap(buffer, offset + SUMMARY_TYPE_OFFSET);
    }

    /**
     * Summary type
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long summaryTypeRaw() {
        return Codec.getUnsigned3BE(buffer, offset + SUMMARY_TYPE_OFFSET);
    }

    /**
     * Denotes the instrument identifier for the ETP in the directory message.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ipvOrIivSymbol() {
        return ipvOrIivSymbolView.wrap(buffer, offset + IPV_OR_IIV_SYMBOL_OFFSET);
    }

    /**
     * Start of Day Value (prior day's closing price adjusted for corporate actions)
     *
     * @return the raw integer, the value times ten to the power of SOD_VALUE_DECIMALS
     */
    public long sodValue() {
        return Codec.getLongBE(buffer, offset + SOD_VALUE_OFFSET);
    }

    /**
     * calculated high value
     *
     * @return the raw integer, the value times ten to the power of HIGH_DECIMALS
     */
    public long high() {
        return Codec.getLongBE(buffer, offset + HIGH_OFFSET);
    }

    /**
     * calculated low value
     *
     * @return the raw integer, the value times ten to the power of LOW_DECIMALS
     */
    public long low() {
        return Codec.getLongBE(buffer, offset + LOW_OFFSET);
    }

    /**
     * end of day value
     *
     * @return the raw integer, the value times ten to the power of EOD_VALUE_DECIMALS
     */
    public long eodValue() {
        return Codec.getLongBE(buffer, offset + EOD_VALUE_OFFSET);
    }

    /**
     * net change (signed, to indicate direction)
     *
     * @return the raw integer, the value times ten to the power of NET_CHANGE_DECIMALS
     */
    public long netChange() {
        return Codec.getLongBE(buffer, offset + NET_CHANGE_OFFSET);
    }

    /**
     * Effective Date to which the information should be applied
     *
     * @return the value
     */
    public long effectiveDate() {
        return Codec.getIntBE(buffer, offset + EFFECTIVE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView currency() {
        return currencyView.wrap(buffer, offset + CURRENCY_OFFSET);
    }

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long currencyRaw() {
        return Codec.getUnsigned3BE(buffer, offset + CURRENCY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        FinancialProductType financialProductType = financialProductType();
        if (financialProductType == null) {
            builder.append(", financialProductType=").append(financialProductTypeRaw());
        }
        else {
            builder.append(", financialProductType=").append(financialProductType.name());
        }
        builder.append(", summaryType=").append(summaryType());
        builder.append(", ipvOrIivSymbol=").append(ipvOrIivSymbol());
        builder.append(", sodValue=").append(sodValue());
        builder.append(", high=").append(high());
        builder.append(", low=").append(low());
        builder.append(", eodValue=").append(eodValue());
        builder.append(", netChange=").append(netChange());
        builder.append(", effectiveDate=").append(effectiveDate());
        builder.append(", currency=").append(currency());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
