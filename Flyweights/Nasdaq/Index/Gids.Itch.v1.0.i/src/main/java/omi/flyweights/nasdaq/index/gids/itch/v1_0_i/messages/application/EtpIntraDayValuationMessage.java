package omi.flyweights.nasdaq.index.gids.itch.v1_0_i.messages.application;

import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.enums.FinancialProductType;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Codec;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Flyweight;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.flyweights.nasdaq.index.gids.itch.v1_0_i.types.TextView;

/**
 * Represents the EtpIntraDayValuationMessage message from the Gids protocol.
 *
 * <p>
 * Disseminates the Intraday Portfolio Value (IPV) of an ETF or the Intra-Day Indicative Value (IIV) of an ETMF.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EtpIntraDayValuationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Etp Intra Day Valuation Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 34;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #financialProductType()} starts, from the message's start.
     */
    public static final int FINANCIAL_PRODUCT_TYPE_OFFSET = 4;

    /**
     * Where {@link #ipvSymbol()} starts, from the message's start.
     */
    public static final int IPV_SYMBOL_OFFSET = 5;

    /**
     * Where {@link #ipvValue()} starts, from the message's start.
     */
    public static final int IPV_VALUE_OFFSET = 23;

    /**
     * The decimal places of {@link #ipvValue()}: its raw integer is the value times ten to this power.
     */
    public static final int IPV_VALUE_DECIMALS = 11;

    /**
     * Where {@link #currency()} starts, from the message's start.
     */
    public static final int CURRENCY_OFFSET = 31;

    private final TextView ipvSymbolView = new TextView(18, (byte) ' ', false, true);

    private final TextView currencyView = new TextView(3, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EtpIntraDayValuationMessage() {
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
     * Denotes the IPV or IIV symbol for the ETP.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ipvSymbol() {
        return ipvSymbolView.wrap(buffer, offset + IPV_SYMBOL_OFFSET);
    }

    /**
     * The current calculated value for the IPV symbol.
     *
     * @return the raw integer, the value times ten to the power of IPV_VALUE_DECIMALS
     */
    public long ipvValue() {
        return Codec.getLongBE(buffer, offset + IPV_VALUE_OFFSET);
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
        builder.append(", ipvSymbol=").append(ipvSymbol());
        builder.append(", ipvValue=").append(ipvValue());
        builder.append(", currency=").append(currency());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
