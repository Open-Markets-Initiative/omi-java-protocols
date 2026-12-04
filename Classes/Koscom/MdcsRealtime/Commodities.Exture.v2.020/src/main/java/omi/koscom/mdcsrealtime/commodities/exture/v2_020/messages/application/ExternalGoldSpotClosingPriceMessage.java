package omi.koscom.mdcsrealtime.commodities.exture.v2_020.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.AskQuoteField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.BidQuoteField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ChangeFromPreviousDayField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ChangeFromPreviousDaySignField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ClosingPriceShortField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.ConversionBasicExchangeRateField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.CurrencyCodeLongField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.DataTypeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.FluctuatingRateField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.HighPriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.JobCodeSymbolField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.LowPriceField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.OpeningPriceShortField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.TradingDateField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.fields.TradingTimeField;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.Field;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.Message;
import omi.koscom.mdcsrealtime.commodities.exture.v2_020.types.PrintOptions;

/**
 * Represents the ExternalGoldSpotClosingPriceMessage message from the Commodities protocol.
 *
 * <p>External Gold Spot (Closing Price) (IFMSRID0036) — Commodities A CMD variant. NESTED-BRANCH NOTE: TR-CODE M200G is shared with the Real-time variant (IFMSRID0035); the Data Type field (field 3) discriminates between Closing Price and Real-time. The loader will need an inner Branch on Data Type once the nested-Branch shape is settled. Real-time variant deferred.</p>
 */
public final class ExternalGoldSpotClosingPriceMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 120;

    /**
     * This message's declared name.
     */
    public static final String NAME = "External Gold Spot Closing Price Message";

    /**
     * 1 : Real-Time 2 : Closing price.
     */
    private final DataTypeField dataType = new DataTypeField();

    /**
     * "GOLDUSDOZ " or "GOLDKRWGR ".
     */
    private final JobCodeSymbolField jobCodeSymbol = new JobCodeSymbolField();

    /**
     * YYYYMMDD.
     */
    private final TradingDateField tradingDate = new TradingDateField();

    /**
     * HHMMSS.
     */
    private final TradingTimeField tradingTime = new TradingTimeField();

    /**
     * 999999V999 ex) : " 1209855".
     */
    private final OpeningPriceShortField openingPriceShort = new OpeningPriceShortField();

    /**
     * 999999V999 ex) : " 1209855".
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * 999999V999 ex) : " 1209855".
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * Average Price of Bid/Ask Quote 999999V999 ex) : " 1209855".
     */
    private final ClosingPriceShortField closingPriceShort = new ClosingPriceShortField();

    /**
     * +' : up ' ' : steady '-' : down.
     */
    private final ChangeFromPreviousDaySignField changeFromPreviousDaySign = new ChangeFromPreviousDaySignField();

    /**
     * 999999V99 ex) : " 1471".
     */
    private final ChangeFromPreviousDayField changeFromPreviousDay = new ChangeFromPreviousDayField();

    /**
     * +999999V99 ex1) +1% = " +100" ex2) : -1% = " -100" ex3) : 0% = " 0".
     */
    private final FluctuatingRateField fluctuatingRate = new FluctuatingRateField();

    /**
     * 999999V999 ex) : " 1209855".
     */
    private final BidQuoteField bidQuote = new BidQuoteField();

    /**
     * 999999V999 ex) : " 1209855".
     */
    private final AskQuoteField askQuote = new AskQuoteField();

    /**
     * Provided only in case of "USDKRW" - GOLDKRWGR.
     */
    private final CurrencyCodeLongField currencyCodeLong = new CurrencyCodeLongField();

    /**
     * Provided only in case of "USDKRW" - GOLDKRWGR ex) : " 1209855".
     */
    private final ConversionBasicExchangeRateField conversionBasicExchangeRate = new ConversionBasicExchangeRateField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(dataType, jobCodeSymbol, tradingDate, tradingTime, openingPriceShort, highPrice, lowPrice, closingPriceShort, changeFromPreviousDaySign, changeFromPreviousDay, fluctuatingRate, bidQuote, askQuote, currencyCodeLong, conversionBasicExchangeRate, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * 1 : Real-Time 2 : Closing price.
     *
     * @return the DataType field
     */
    public DataTypeField dataType() {
        return dataType;
    }

    /**
     * "GOLDUSDOZ " or "GOLDKRWGR ".
     *
     * @return the JobCodeSymbol field
     */
    public JobCodeSymbolField jobCodeSymbol() {
        return jobCodeSymbol;
    }

    /**
     * YYYYMMDD.
     *
     * @return the TradingDate field
     */
    public TradingDateField tradingDate() {
        return tradingDate;
    }

    /**
     * HHMMSS.
     *
     * @return the TradingTime field
     */
    public TradingTimeField tradingTime() {
        return tradingTime;
    }

    /**
     * 999999V999 ex) : " 1209855".
     *
     * @return the OpeningPriceShort field
     */
    public OpeningPriceShortField openingPriceShort() {
        return openingPriceShort;
    }

    /**
     * 999999V999 ex) : " 1209855".
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * 999999V999 ex) : " 1209855".
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * Average Price of Bid/Ask Quote 999999V999 ex) : " 1209855".
     *
     * @return the ClosingPriceShort field
     */
    public ClosingPriceShortField closingPriceShort() {
        return closingPriceShort;
    }

    /**
     * +' : up ' ' : steady '-' : down.
     *
     * @return the ChangeFromPreviousDaySign field
     */
    public ChangeFromPreviousDaySignField changeFromPreviousDaySign() {
        return changeFromPreviousDaySign;
    }

    /**
     * 999999V99 ex) : " 1471".
     *
     * @return the ChangeFromPreviousDay field
     */
    public ChangeFromPreviousDayField changeFromPreviousDay() {
        return changeFromPreviousDay;
    }

    /**
     * +999999V99 ex1) +1% = " +100" ex2) : -1% = " -100" ex3) : 0% = " 0".
     *
     * @return the FluctuatingRate field
     */
    public FluctuatingRateField fluctuatingRate() {
        return fluctuatingRate;
    }

    /**
     * 999999V999 ex) : " 1209855".
     *
     * @return the BidQuote field
     */
    public BidQuoteField bidQuote() {
        return bidQuote;
    }

    /**
     * 999999V999 ex) : " 1209855".
     *
     * @return the AskQuote field
     */
    public AskQuoteField askQuote() {
        return askQuote;
    }

    /**
     * Provided only in case of "USDKRW" - GOLDKRWGR.
     *
     * @return the CurrencyCodeLong field
     */
    public CurrencyCodeLongField currencyCodeLong() {
        return currencyCodeLong;
    }

    /**
     * Provided only in case of "USDKRW" - GOLDKRWGR ex) : " 1209855".
     *
     * @return the ConversionBasicExchangeRate field
     */
    public ConversionBasicExchangeRateField conversionBasicExchangeRate() {
        return conversionBasicExchangeRate;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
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
        if (!dataType.parse(data, cursor)) {
            return false;
        }
        cursor += DataTypeField.BYTE_LENGTH;
        if (!jobCodeSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += JobCodeSymbolField.BYTE_LENGTH;
        if (!tradingDate.parse(data, cursor)) {
            return false;
        }
        cursor += TradingDateField.BYTE_LENGTH;
        if (!tradingTime.parse(data, cursor)) {
            return false;
        }
        cursor += TradingTimeField.BYTE_LENGTH;
        if (!openingPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += OpeningPriceShortField.BYTE_LENGTH;
        if (!highPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceField.BYTE_LENGTH;
        if (!lowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceField.BYTE_LENGTH;
        if (!closingPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += ClosingPriceShortField.BYTE_LENGTH;
        if (!changeFromPreviousDaySign.parse(data, cursor)) {
            return false;
        }
        cursor += ChangeFromPreviousDaySignField.BYTE_LENGTH;
        if (!changeFromPreviousDay.parse(data, cursor)) {
            return false;
        }
        cursor += ChangeFromPreviousDayField.BYTE_LENGTH;
        if (!fluctuatingRate.parse(data, cursor)) {
            return false;
        }
        cursor += FluctuatingRateField.BYTE_LENGTH;
        if (!bidQuote.parse(data, cursor)) {
            return false;
        }
        cursor += BidQuoteField.BYTE_LENGTH;
        if (!askQuote.parse(data, cursor)) {
            return false;
        }
        cursor += AskQuoteField.BYTE_LENGTH;
        if (!currencyCodeLong.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyCodeLongField.BYTE_LENGTH;
        if (!conversionBasicExchangeRate.parse(data, cursor)) {
            return false;
        }
        cursor += ConversionBasicExchangeRateField.BYTE_LENGTH;
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = dataType.encode(data, cursor);
        cursor = jobCodeSymbol.encode(data, cursor);
        cursor = tradingDate.encode(data, cursor);
        cursor = tradingTime.encode(data, cursor);
        cursor = openingPriceShort.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
        cursor = closingPriceShort.encode(data, cursor);
        cursor = changeFromPreviousDaySign.encode(data, cursor);
        cursor = changeFromPreviousDay.encode(data, cursor);
        cursor = fluctuatingRate.encode(data, cursor);
        cursor = bidQuote.encode(data, cursor);
        cursor = askQuote.encode(data, cursor);
        cursor = currencyCodeLong.encode(data, cursor);
        cursor = conversionBasicExchangeRate.encode(data, cursor);
        cursor = endKeyword.encode(data, cursor);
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
            case "DataType" -> Optional.of(dataType);
            case "JobCodeSymbol" -> Optional.of(jobCodeSymbol);
            case "TradingDate" -> Optional.of(tradingDate);
            case "TradingTime" -> Optional.of(tradingTime);
            case "OpeningPriceShort" -> Optional.of(openingPriceShort);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            case "ClosingPriceShort" -> Optional.of(closingPriceShort);
            case "ChangeFromPreviousDaySign" -> Optional.of(changeFromPreviousDaySign);
            case "ChangeFromPreviousDay" -> Optional.of(changeFromPreviousDay);
            case "FluctuatingRate" -> Optional.of(fluctuatingRate);
            case "BidQuote" -> Optional.of(bidQuote);
            case "AskQuote" -> Optional.of(askQuote);
            case "CurrencyCodeLong" -> Optional.of(currencyCodeLong);
            case "ConversionBasicExchangeRate" -> Optional.of(conversionBasicExchangeRate);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExternalGoldSpotClosingPriceMessage message)) {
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
        if (!(other instanceof ExternalGoldSpotClosingPriceMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
