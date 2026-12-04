package omi.euronext.optiq.marketdatagateway.sbe.v6_64.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.CfiOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.ExerStyleField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.ExpiryDateField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.FullInstrumentNameField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MaturityDateOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MdSeqNumOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MifidInstrumentIdField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.MifidInstrumentIdTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.NotionalCurrencyField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.OptionTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.PriceMultiplierDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.PriceMultiplierField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.SecondNotionalCurrencyField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.SettlementMethodField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.StrikePriceDecimalsField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.StrikePriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.UnderlyingIndexNameField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.UnderlyingIndexTermField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.fields.UnderlyingIsinCodeField;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.types.Field;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.types.Message;
import omi.euronext.optiq.marketdatagateway.sbe.v6_64.types.PrintOptions;

/**
 * Represents the ApaStandingDataMessage message from the MarketDataGateway protocol.
 *
 * <p>APAStandingDataMessage</p>
 */
public final class ApaStandingDataMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 217;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Apa Standing Data Message";

    /**
     * mDSeqNum
     */
    private final MdSeqNumOptionalField mdSeqNumOptional = new MdSeqNumOptionalField();

    /**
     * rebroadcastIndicator
     */
    private final RebroadcastIndicatorField rebroadcastIndicator = new RebroadcastIndicatorField();

    /**
     * mifidInstrumentIdType
     */
    private final MifidInstrumentIdTypeField mifidInstrumentIdType = new MifidInstrumentIdTypeField();

    /**
     * mifidInstrumentID
     */
    private final MifidInstrumentIdField mifidInstrumentId = new MifidInstrumentIdField();

    /**
     * fullInstrumentName
     */
    private final FullInstrumentNameField fullInstrumentName = new FullInstrumentNameField();

    /**
     * cFI
     */
    private final CfiOptionalField cfiOptional = new CfiOptionalField();

    /**
     * notionalCurrency
     */
    private final NotionalCurrencyField notionalCurrency = new NotionalCurrencyField();

    /**
     * secondNotionalCurrency
     */
    private final SecondNotionalCurrencyField secondNotionalCurrency = new SecondNotionalCurrencyField();

    /**
     * priceMultiplier
     */
    private final PriceMultiplierField priceMultiplier = new PriceMultiplierField();

    /**
     * priceMultiplierDecimals
     */
    private final PriceMultiplierDecimalsField priceMultiplierDecimals = new PriceMultiplierDecimalsField();

    /**
     * underlyingISINCode
     */
    private final UnderlyingIsinCodeField underlyingIsinCode = new UnderlyingIsinCodeField();

    /**
     * underlyingIndexName
     */
    private final UnderlyingIndexNameField underlyingIndexName = new UnderlyingIndexNameField();

    /**
     * underlyingIndexTerm
     */
    private final UnderlyingIndexTermField underlyingIndexTerm = new UnderlyingIndexTermField();

    /**
     * optionType
     */
    private final OptionTypeField optionType = new OptionTypeField();

    /**
     * strikePrice
     */
    private final StrikePriceField strikePrice = new StrikePriceField();

    /**
     * strikePriceDecimals
     */
    private final StrikePriceDecimalsField strikePriceDecimals = new StrikePriceDecimalsField();

    /**
     * exerStyle
     */
    private final ExerStyleField exerStyle = new ExerStyleField();

    /**
     * maturityDate
     */
    private final MaturityDateOptionalField maturityDateOptional = new MaturityDateOptionalField();

    /**
     * expiryDate
     */
    private final ExpiryDateField expiryDate = new ExpiryDateField();

    /**
     * settlementMethod
     */
    private final SettlementMethodField settlementMethod = new SettlementMethodField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNumOptional, rebroadcastIndicator, mifidInstrumentIdType, mifidInstrumentId, fullInstrumentName, cfiOptional, notionalCurrency, secondNotionalCurrency, priceMultiplier, priceMultiplierDecimals, underlyingIsinCode, underlyingIndexName, underlyingIndexTerm, optionType, strikePrice, strikePriceDecimals, exerStyle, maturityDateOptional, expiryDate, settlementMethod);

    private byte[] buffer;

    private boolean decoded;

    /**
     * mDSeqNum
     *
     * @return the MdSeqNumOptional field
     */
    public MdSeqNumOptionalField mdSeqNumOptional() {
        return mdSeqNumOptional;
    }

    /**
     * rebroadcastIndicator
     *
     * @return the RebroadcastIndicator field
     */
    public RebroadcastIndicatorField rebroadcastIndicator() {
        return rebroadcastIndicator;
    }

    /**
     * mifidInstrumentIdType
     *
     * @return the MifidInstrumentIdType field
     */
    public MifidInstrumentIdTypeField mifidInstrumentIdType() {
        return mifidInstrumentIdType;
    }

    /**
     * mifidInstrumentID
     *
     * @return the MifidInstrumentId field
     */
    public MifidInstrumentIdField mifidInstrumentId() {
        return mifidInstrumentId;
    }

    /**
     * fullInstrumentName
     *
     * @return the FullInstrumentName field
     */
    public FullInstrumentNameField fullInstrumentName() {
        return fullInstrumentName;
    }

    /**
     * cFI
     *
     * @return the CfiOptional field
     */
    public CfiOptionalField cfiOptional() {
        return cfiOptional;
    }

    /**
     * notionalCurrency
     *
     * @return the NotionalCurrency field
     */
    public NotionalCurrencyField notionalCurrency() {
        return notionalCurrency;
    }

    /**
     * secondNotionalCurrency
     *
     * @return the SecondNotionalCurrency field
     */
    public SecondNotionalCurrencyField secondNotionalCurrency() {
        return secondNotionalCurrency;
    }

    /**
     * priceMultiplier
     *
     * @return the PriceMultiplier field
     */
    public PriceMultiplierField priceMultiplier() {
        return priceMultiplier;
    }

    /**
     * priceMultiplierDecimals
     *
     * @return the PriceMultiplierDecimals field
     */
    public PriceMultiplierDecimalsField priceMultiplierDecimals() {
        return priceMultiplierDecimals;
    }

    /**
     * underlyingISINCode
     *
     * @return the UnderlyingIsinCode field
     */
    public UnderlyingIsinCodeField underlyingIsinCode() {
        return underlyingIsinCode;
    }

    /**
     * underlyingIndexName
     *
     * @return the UnderlyingIndexName field
     */
    public UnderlyingIndexNameField underlyingIndexName() {
        return underlyingIndexName;
    }

    /**
     * underlyingIndexTerm
     *
     * @return the UnderlyingIndexTerm field
     */
    public UnderlyingIndexTermField underlyingIndexTerm() {
        return underlyingIndexTerm;
    }

    /**
     * optionType
     *
     * @return the OptionType field
     */
    public OptionTypeField optionType() {
        return optionType;
    }

    /**
     * strikePrice
     *
     * @return the StrikePrice field
     */
    public StrikePriceField strikePrice() {
        return strikePrice;
    }

    /**
     * strikePriceDecimals
     *
     * @return the StrikePriceDecimals field
     */
    public StrikePriceDecimalsField strikePriceDecimals() {
        return strikePriceDecimals;
    }

    /**
     * exerStyle
     *
     * @return the ExerStyle field
     */
    public ExerStyleField exerStyle() {
        return exerStyle;
    }

    /**
     * maturityDate
     *
     * @return the MaturityDateOptional field
     */
    public MaturityDateOptionalField maturityDateOptional() {
        return maturityDateOptional;
    }

    /**
     * expiryDate
     *
     * @return the ExpiryDate field
     */
    public ExpiryDateField expiryDate() {
        return expiryDate;
    }

    /**
     * settlementMethod
     *
     * @return the SettlementMethod field
     */
    public SettlementMethodField settlementMethod() {
        return settlementMethod;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!mdSeqNumOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MdSeqNumOptionalField.BYTE_LENGTH;
        if (!rebroadcastIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += RebroadcastIndicatorField.BYTE_LENGTH;
        if (!mifidInstrumentIdType.parse(data, cursor)) {
            return false;
        }
        cursor += MifidInstrumentIdTypeField.BYTE_LENGTH;
        if (!mifidInstrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += MifidInstrumentIdField.BYTE_LENGTH;
        if (!fullInstrumentName.parse(data, cursor)) {
            return false;
        }
        cursor += FullInstrumentNameField.BYTE_LENGTH;
        if (!cfiOptional.parse(data, cursor)) {
            return false;
        }
        cursor += CfiOptionalField.BYTE_LENGTH;
        if (!notionalCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalCurrencyField.BYTE_LENGTH;
        if (!secondNotionalCurrency.parse(data, cursor)) {
            return false;
        }
        cursor += SecondNotionalCurrencyField.BYTE_LENGTH;
        if (!priceMultiplier.parse(data, cursor)) {
            return false;
        }
        cursor += PriceMultiplierField.BYTE_LENGTH;
        if (!priceMultiplierDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += PriceMultiplierDecimalsField.BYTE_LENGTH;
        if (!underlyingIsinCode.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIsinCodeField.BYTE_LENGTH;
        if (!underlyingIndexName.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIndexNameField.BYTE_LENGTH;
        if (!underlyingIndexTerm.parse(data, cursor)) {
            return false;
        }
        cursor += UnderlyingIndexTermField.BYTE_LENGTH;
        if (!optionType.parse(data, cursor)) {
            return false;
        }
        cursor += OptionTypeField.BYTE_LENGTH;
        if (!strikePrice.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceField.BYTE_LENGTH;
        if (!strikePriceDecimals.parse(data, cursor)) {
            return false;
        }
        cursor += StrikePriceDecimalsField.BYTE_LENGTH;
        if (!exerStyle.parse(data, cursor)) {
            return false;
        }
        cursor += ExerStyleField.BYTE_LENGTH;
        if (!maturityDateOptional.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateOptionalField.BYTE_LENGTH;
        if (!expiryDate.parse(data, cursor)) {
            return false;
        }
        cursor += ExpiryDateField.BYTE_LENGTH;
        return settlementMethod.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = mdSeqNumOptional.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = mifidInstrumentIdType.encode(data, cursor);
        cursor = mifidInstrumentId.encode(data, cursor);
        cursor = fullInstrumentName.encode(data, cursor);
        cursor = cfiOptional.encode(data, cursor);
        cursor = notionalCurrency.encode(data, cursor);
        cursor = secondNotionalCurrency.encode(data, cursor);
        cursor = priceMultiplier.encode(data, cursor);
        cursor = priceMultiplierDecimals.encode(data, cursor);
        cursor = underlyingIsinCode.encode(data, cursor);
        cursor = underlyingIndexName.encode(data, cursor);
        cursor = underlyingIndexTerm.encode(data, cursor);
        cursor = optionType.encode(data, cursor);
        cursor = strikePrice.encode(data, cursor);
        cursor = strikePriceDecimals.encode(data, cursor);
        cursor = exerStyle.encode(data, cursor);
        cursor = maturityDateOptional.encode(data, cursor);
        cursor = expiryDate.encode(data, cursor);
        cursor = settlementMethod.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "MdSeqNumOptional" -> Optional.of(mdSeqNumOptional);
            case "RebroadcastIndicator" -> Optional.of(rebroadcastIndicator);
            case "MifidInstrumentIdType" -> Optional.of(mifidInstrumentIdType);
            case "MifidInstrumentId" -> Optional.of(mifidInstrumentId);
            case "FullInstrumentName" -> Optional.of(fullInstrumentName);
            case "CfiOptional" -> Optional.of(cfiOptional);
            case "NotionalCurrency" -> Optional.of(notionalCurrency);
            case "SecondNotionalCurrency" -> Optional.of(secondNotionalCurrency);
            case "PriceMultiplier" -> Optional.of(priceMultiplier);
            case "PriceMultiplierDecimals" -> Optional.of(priceMultiplierDecimals);
            case "UnderlyingIsinCode" -> Optional.of(underlyingIsinCode);
            case "UnderlyingIndexName" -> Optional.of(underlyingIndexName);
            case "UnderlyingIndexTerm" -> Optional.of(underlyingIndexTerm);
            case "OptionType" -> Optional.of(optionType);
            case "StrikePrice" -> Optional.of(strikePrice);
            case "StrikePriceDecimals" -> Optional.of(strikePriceDecimals);
            case "ExerStyle" -> Optional.of(exerStyle);
            case "MaturityDateOptional" -> Optional.of(maturityDateOptional);
            case "ExpiryDate" -> Optional.of(expiryDate);
            case "SettlementMethod" -> Optional.of(settlementMethod);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ApaStandingDataMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApaStandingDataMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
