package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.NominalCurrency;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.ProductIdentificationType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.TradingCurrency;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.TextView;

/**
 * Represents the ExternalUnderlying message from the SnapshotFullDepth protocol.
 *
 * <p>
 * The message contains a list of underlyings not traded in WATS. It concerns underlyings for derivatives and structured products
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class ExternalUnderlying extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "External Underlying";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 113;

    /**
     * Where {@link #externalUnderlyingId()} starts, from the message's start.
     */
    public static final int EXTERNAL_UNDERLYING_ID_OFFSET = 0;

    /**
     * Where {@link #productIdentification()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_OFFSET = 4;

    /**
     * Where {@link #productIdentificationType()} starts, from the message's start.
     */
    public static final int PRODUCT_IDENTIFICATION_TYPE_OFFSET = 34;

    /**
     * Where {@link #productCode()} starts, from the message's start.
     */
    public static final int PRODUCT_CODE_OFFSET = 35;

    /**
     * Where {@link #productName()} starts, from the message's start.
     */
    public static final int PRODUCT_NAME_OFFSET = 55;

    /**
     * Where {@link #mic()} starts, from the message's start.
     */
    public static final int MIC_OFFSET = 105;

    /**
     * Where {@link #nominalCurrency()} starts, from the message's start.
     */
    public static final int NOMINAL_CURRENCY_OFFSET = 109;

    /**
     * Where {@link #tradingCurrency()} starts, from the message's start.
     */
    public static final int TRADING_CURRENCY_OFFSET = 111;

    private final TextView productIdentificationView = new TextView(30, (byte) ' ', false, true);

    private final TextView productCodeView = new TextView(20, (byte) ' ', false, true);

    private final TextView productNameView = new TextView(50, (byte) ' ', false, true);

    private final TextView micView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public ExternalUnderlying() {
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
     * External underlying ID
     *
     * @return the value
     */
    public long externalUnderlyingId() {
        return Codec.getIntLE(buffer, offset + EXTERNAL_UNDERLYING_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Product identification
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productIdentification() {
        return productIdentificationView.wrap(buffer, offset + PRODUCT_IDENTIFICATION_OFFSET);
    }

    /**
     * Product identification type
     *
     * @return the value, or null when the protocol declares none for {@link #productIdentificationTypeRaw()}
     */
    public ProductIdentificationType productIdentificationType() {
        return ProductIdentificationType.get(productIdentificationTypeRaw());
    }

    /**
     * Product identification type
     *
     * @return the value as it was sent
     */
    public short productIdentificationTypeRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_IDENTIFICATION_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Product code
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productCode() {
        return productCodeView.wrap(buffer, offset + PRODUCT_CODE_OFFSET);
    }

    /**
     * Product name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView productName() {
        return productNameView.wrap(buffer, offset + PRODUCT_NAME_OFFSET);
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mic() {
        return micView.wrap(buffer, offset + MIC_OFFSET);
    }

    /**
     * Market structure's Market Identifier Code (MIC) as specified in ISO 10383
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long micRaw() {
        return (Codec.getIntBE(buffer, offset + MIC_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Nominal currency
     *
     * @return the value, or null when the protocol declares none for {@link #nominalCurrencyRaw()}
     */
    public NominalCurrency nominalCurrency() {
        return NominalCurrency.get(nominalCurrencyRaw());
    }

    /**
     * Nominal currency
     *
     * @return the value as it was sent
     */
    public int nominalCurrencyRaw() {
        return Codec.getShortLE(buffer, offset + NOMINAL_CURRENCY_OFFSET) & 0xFFFF;
    }

    /**
     * Trading currency
     *
     * @return the value, or null when the protocol declares none for {@link #tradingCurrencyRaw()}
     */
    public TradingCurrency tradingCurrency() {
        return TradingCurrency.get(tradingCurrencyRaw());
    }

    /**
     * Trading currency
     *
     * @return the value as it was sent
     */
    public int tradingCurrencyRaw() {
        return Codec.getShortLE(buffer, offset + TRADING_CURRENCY_OFFSET) & 0xFFFF;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("externalUnderlyingId=").append(externalUnderlyingId());
        builder.append(", productIdentification=").append(productIdentification());
        ProductIdentificationType productIdentificationType = productIdentificationType();
        if (productIdentificationType == null) {
            builder.append(", productIdentificationType=").append(productIdentificationTypeRaw());
        }
        else {
            builder.append(", productIdentificationType=").append(productIdentificationType.name());
        }
        builder.append(", productCode=").append(productCode());
        builder.append(", productName=").append(productName());
        builder.append(", mic=").append(mic());
        NominalCurrency nominalCurrency = nominalCurrency();
        if (nominalCurrency == null) {
            builder.append(", nominalCurrency=").append(nominalCurrencyRaw());
        }
        else {
            builder.append(", nominalCurrency=").append(nominalCurrency.name());
        }
        TradingCurrency tradingCurrency = tradingCurrency();
        if (tradingCurrency == null) {
            builder.append(", tradingCurrency=").append(tradingCurrencyRaw());
        }
        else {
            builder.append(", tradingCurrency=").append(tradingCurrency.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
