package omi.nasdaq.index.gids.itch.v1_0_i.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.BrandField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.CouponField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.CurrencyField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.DurationField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.EffectiveDateField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.EodValueField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.FinancialProductTypeField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.HighField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.InstrumentIdField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.LowField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NanosecondsField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NetChangeField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.SeriesField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.SodValueField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.SummaryTypeField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.YieldField;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Field;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.nasdaq.index.gids.itch.v1_0_i.types.PrintOptions;

/**
 * Represents the FixedIncomeSummaryMessage message from the Gids protocol.
 *
 * <p>Relays the summary of the current trading day's activity for a fixed income index.</p>
 */
public final class FixedIncomeSummaryMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'B';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 102;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Fixed Income Summary Message";

    /**
     * Reflects nanosecond portion of timestamp.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     */
    private final FinancialProductTypeField financialProductType = new FinancialProductTypeField();

    /**
     * The Index brand name for the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final BrandField brand = new BrandField();

    /**
     * The Index series identifier for the Instrument ID. Refer to Appendix A for allowable values.
     */
    private final SeriesField series = new SeriesField();

    /**
     * The instrument identifier for the Index.
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * Summary type
     */
    private final SummaryTypeField summaryType = new SummaryTypeField();

    /**
     * Start of Day Value (prior day's closing price adjusted for corporate actions)
     */
    private final SodValueField sodValue = new SodValueField();

    /**
     * calculated high value
     */
    private final HighField high = new HighField();

    /**
     * calculated low value
     */
    private final LowField low = new LowField();

    /**
     * end of day value
     */
    private final EodValueField eodValue = new EodValueField();

    /**
     * net change (signed, to indicate direction)
     */
    private final NetChangeField netChange = new NetChangeField();

    /**
     * Effective Date to which the information should be applied
     */
    private final EffectiveDateField effectiveDate = new EffectiveDateField();

    /**
     * Denotes the yield for the instrument value calculated as the weighted average.
     */
    private final YieldField yield = new YieldField();

    /**
     * Denotes the Instrument duration value calculated as the weighted average according to Macaulay's duration
     */
    private final DurationField duration = new DurationField();

    /**
     * Denotes the index coupon value calculated as the weighted average.
     */
    private final CouponField coupon = new CouponField();

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, financialProductType, brand, series, instrumentId, summaryType, sodValue, high, low, eodValue, netChange, effectiveDate, yield, duration, coupon, currency);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Reflects nanosecond portion of timestamp.
     *
     * @return the Nanoseconds field
     */
    public NanosecondsField nanoseconds() {
        return nanoseconds;
    }

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the FinancialProductType field
     */
    public FinancialProductTypeField financialProductType() {
        return financialProductType;
    }

    /**
     * The Index brand name for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the Brand field
     */
    public BrandField brand() {
        return brand;
    }

    /**
     * The Index series identifier for the Instrument ID. Refer to Appendix A for allowable values.
     *
     * @return the Series field
     */
    public SeriesField series() {
        return series;
    }

    /**
     * The instrument identifier for the Index.
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * Summary type
     *
     * @return the SummaryType field
     */
    public SummaryTypeField summaryType() {
        return summaryType;
    }

    /**
     * Start of Day Value (prior day's closing price adjusted for corporate actions)
     *
     * @return the SodValue field
     */
    public SodValueField sodValue() {
        return sodValue;
    }

    /**
     * calculated high value
     *
     * @return the High field
     */
    public HighField high() {
        return high;
    }

    /**
     * calculated low value
     *
     * @return the Low field
     */
    public LowField low() {
        return low;
    }

    /**
     * end of day value
     *
     * @return the EodValue field
     */
    public EodValueField eodValue() {
        return eodValue;
    }

    /**
     * net change (signed, to indicate direction)
     *
     * @return the NetChange field
     */
    public NetChangeField netChange() {
        return netChange;
    }

    /**
     * Effective Date to which the information should be applied
     *
     * @return the EffectiveDate field
     */
    public EffectiveDateField effectiveDate() {
        return effectiveDate;
    }

    /**
     * Denotes the yield for the instrument value calculated as the weighted average.
     *
     * @return the Yield field
     */
    public YieldField yield() {
        return yield;
    }

    /**
     * Denotes the Instrument duration value calculated as the weighted average according to Macaulay's duration
     *
     * @return the Duration field
     */
    public DurationField duration() {
        return duration;
    }

    /**
     * Denotes the index coupon value calculated as the weighted average.
     *
     * @return the Coupon field
     */
    public CouponField coupon() {
        return coupon;
    }

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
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
        if (!nanoseconds.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondsField.BYTE_LENGTH;
        if (!financialProductType.parse(data, cursor)) {
            return false;
        }
        cursor += FinancialProductTypeField.BYTE_LENGTH;
        if (!brand.parse(data, cursor)) {
            return false;
        }
        cursor += BrandField.BYTE_LENGTH;
        if (!series.parse(data, cursor)) {
            return false;
        }
        cursor += SeriesField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!summaryType.parse(data, cursor)) {
            return false;
        }
        cursor += SummaryTypeField.BYTE_LENGTH;
        if (!sodValue.parse(data, cursor)) {
            return false;
        }
        cursor += SodValueField.BYTE_LENGTH;
        if (!high.parse(data, cursor)) {
            return false;
        }
        cursor += HighField.BYTE_LENGTH;
        if (!low.parse(data, cursor)) {
            return false;
        }
        cursor += LowField.BYTE_LENGTH;
        if (!eodValue.parse(data, cursor)) {
            return false;
        }
        cursor += EodValueField.BYTE_LENGTH;
        if (!netChange.parse(data, cursor)) {
            return false;
        }
        cursor += NetChangeField.BYTE_LENGTH;
        if (!effectiveDate.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveDateField.BYTE_LENGTH;
        if (!yield.parse(data, cursor)) {
            return false;
        }
        cursor += YieldField.BYTE_LENGTH;
        if (!duration.parse(data, cursor)) {
            return false;
        }
        cursor += DurationField.BYTE_LENGTH;
        if (!coupon.parse(data, cursor)) {
            return false;
        }
        cursor += CouponField.BYTE_LENGTH;
        return currency.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = financialProductType.encode(data, cursor);
        cursor = brand.encode(data, cursor);
        cursor = series.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = summaryType.encode(data, cursor);
        cursor = sodValue.encode(data, cursor);
        cursor = high.encode(data, cursor);
        cursor = low.encode(data, cursor);
        cursor = eodValue.encode(data, cursor);
        cursor = netChange.encode(data, cursor);
        cursor = effectiveDate.encode(data, cursor);
        cursor = yield.encode(data, cursor);
        cursor = duration.encode(data, cursor);
        cursor = coupon.encode(data, cursor);
        cursor = currency.encode(data, cursor);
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
            case "Nanoseconds" -> Optional.of(nanoseconds);
            case "FinancialProductType" -> Optional.of(financialProductType);
            case "Brand" -> Optional.of(brand);
            case "Series" -> Optional.of(series);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "SummaryType" -> Optional.of(summaryType);
            case "SodValue" -> Optional.of(sodValue);
            case "High" -> Optional.of(high);
            case "Low" -> Optional.of(low);
            case "EodValue" -> Optional.of(eodValue);
            case "NetChange" -> Optional.of(netChange);
            case "EffectiveDate" -> Optional.of(effectiveDate);
            case "Yield" -> Optional.of(yield);
            case "Duration" -> Optional.of(duration);
            case "Coupon" -> Optional.of(coupon);
            case "Currency" -> Optional.of(currency);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof FixedIncomeSummaryMessage message)) {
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
        if (!(other instanceof FixedIncomeSummaryMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
