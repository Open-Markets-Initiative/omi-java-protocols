package omi.jse.itac.marketdata.mitch.v4_07.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.jse.itac.marketdata.mitch.v4_07.fields.DeltaField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.GammaField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.HighPriceField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.InstrumentIdField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.LowPriceField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.NanosecondField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.NotionalDeltaExposureField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.NotionalExposureField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.NumberOfTradesField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.OpenInterestField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.RhoField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.SubBookField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.TheoreticalPriceField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.ThetaField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.TurnoverField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.VegaField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.VolatilityField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.VolumeField;
import omi.jse.itac.marketdata.mitch.v4_07.fields.VwapField;
import omi.jse.itac.marketdata.mitch.v4_07.types.Field;
import omi.jse.itac.marketdata.mitch.v4_07.types.Message;
import omi.jse.itac.marketdata.mitch.v4_07.types.PrintOptions;

/**
 * Represents the ExtendedStatisticsMessage message from the MarketData protocol.
 *
 * <p>Disseminates the intraday statistics of an instrument. Values that are not set or have been withdrawn are negative, except Volume and Number of Trades which are zero.</p>
 */
public final class ExtendedStatisticsMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 137;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Extended Statistics Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 48, 8 };

    /**
     * Nanoseconds since the last Time message.
     */
    private final NanosecondField nanosecond = new NanosecondField();

    /**
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     */
    private final InstrumentIdField instrumentId = new InstrumentIdField();

    /**
     * High price of the instrument.
     */
    private final HighPriceField highPrice = new HighPriceField();

    /**
     * Low price of the instrument.
     */
    private final LowPriceField lowPrice = new LowPriceField();

    /**
     * Volume weighted average price of the instrument.
     */
    private final VwapField vwap = new VwapField();

    /**
     * Volume of the instrument.
     */
    private final VolumeField volume = new VolumeField();

    /**
     * Turnover of the instrument, carrying four implied decimal places rather than eight.
     */
    private final TurnoverField turnover = new TurnoverField();

    /**
     * Number of trades for this instrument.
     */
    private final NumberOfTradesField numberOfTrades = new NumberOfTradesField();

    /**
     * Order book to be cleared.
     */
    private final SubBookField subBook = new SubBookField();

    /**
     * Notional exposure, carrying four implied decimal places rather than eight.
     */
    private final NotionalExposureField notionalExposure = new NotionalExposureField();

    /**
     * Notional exposure updated by the delta of the option based on trade executions, carrying four implied decimal places rather than eight.
     */
    private final NotionalDeltaExposureField notionalDeltaExposure = new NotionalDeltaExposureField();

    /**
     * Open interest of the specified instrument.
     */
    private final OpenInterestField openInterest = new OpenInterestField();

    /**
     * Theoretical price of the options trade.
     */
    private final TheoreticalPriceField theoreticalPrice = new TheoreticalPriceField();

    /**
     * Delta value of the options trade.
     */
    private final DeltaField delta = new DeltaField();

    /**
     * Gamma value of the options trade.
     */
    private final GammaField gamma = new GammaField();

    /**
     * Vega value of the options trade.
     */
    private final VegaField vega = new VegaField();

    /**
     * Theta value of the options trade.
     */
    private final ThetaField theta = new ThetaField();

    /**
     * Rho value of the options trade.
     */
    private final RhoField rho = new RhoField();

    /**
     * Converted volatility of the executed price of the options instrument. Blank for equity instruments.
     */
    private final VolatilityField volatility = new VolatilityField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanosecond, instrumentId, highPrice, lowPrice, vwap, volume, turnover, numberOfTrades, subBook, notionalExposure, notionalDeltaExposure, openInterest, theoreticalPrice, delta, gamma, vega, theta, rho, volatility);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Nanoseconds since the last Time message.
     *
     * @return the Nanosecond field
     */
    public NanosecondField nanosecond() {
        return nanosecond;
    }

    /**
     * Instrument the request relates to. Contains only spaces if it does not relate to an instrument and the Segment field is populated.
     *
     * @return the InstrumentId field
     */
    public InstrumentIdField instrumentId() {
        return instrumentId;
    }

    /**
     * High price of the instrument.
     *
     * @return the HighPrice field
     */
    public HighPriceField highPrice() {
        return highPrice;
    }

    /**
     * Low price of the instrument.
     *
     * @return the LowPrice field
     */
    public LowPriceField lowPrice() {
        return lowPrice;
    }

    /**
     * Volume weighted average price of the instrument.
     *
     * @return the Vwap field
     */
    public VwapField vwap() {
        return vwap;
    }

    /**
     * Volume of the instrument.
     *
     * @return the Volume field
     */
    public VolumeField volume() {
        return volume;
    }

    /**
     * Turnover of the instrument, carrying four implied decimal places rather than eight.
     *
     * @return the Turnover field
     */
    public TurnoverField turnover() {
        return turnover;
    }

    /**
     * Number of trades for this instrument.
     *
     * @return the NumberOfTrades field
     */
    public NumberOfTradesField numberOfTrades() {
        return numberOfTrades;
    }

    /**
     * Order book to be cleared.
     *
     * @return the SubBook field
     */
    public SubBookField subBook() {
        return subBook;
    }

    /**
     * Notional exposure, carrying four implied decimal places rather than eight.
     *
     * @return the NotionalExposure field
     */
    public NotionalExposureField notionalExposure() {
        return notionalExposure;
    }

    /**
     * Notional exposure updated by the delta of the option based on trade executions, carrying four implied decimal places rather than eight.
     *
     * @return the NotionalDeltaExposure field
     */
    public NotionalDeltaExposureField notionalDeltaExposure() {
        return notionalDeltaExposure;
    }

    /**
     * Open interest of the specified instrument.
     *
     * @return the OpenInterest field
     */
    public OpenInterestField openInterest() {
        return openInterest;
    }

    /**
     * Theoretical price of the options trade.
     *
     * @return the TheoreticalPrice field
     */
    public TheoreticalPriceField theoreticalPrice() {
        return theoreticalPrice;
    }

    /**
     * Delta value of the options trade.
     *
     * @return the Delta field
     */
    public DeltaField delta() {
        return delta;
    }

    /**
     * Gamma value of the options trade.
     *
     * @return the Gamma field
     */
    public GammaField gamma() {
        return gamma;
    }

    /**
     * Vega value of the options trade.
     *
     * @return the Vega field
     */
    public VegaField vega() {
        return vega;
    }

    /**
     * Theta value of the options trade.
     *
     * @return the Theta field
     */
    public ThetaField theta() {
        return theta;
    }

    /**
     * Rho value of the options trade.
     *
     * @return the Rho field
     */
    public RhoField rho() {
        return rho;
    }

    /**
     * Converted volatility of the executed price of the options instrument. Blank for equity instruments.
     *
     * @return the Volatility field
     */
    public VolatilityField volatility() {
        return volatility;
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
        return PADDING.clone();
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
        if (!nanosecond.parse(data, cursor)) {
            return false;
        }
        cursor += NanosecondField.BYTE_LENGTH;
        if (!instrumentId.parse(data, cursor)) {
            return false;
        }
        cursor += InstrumentIdField.BYTE_LENGTH;
        if (!highPrice.parse(data, cursor)) {
            return false;
        }
        cursor += HighPriceField.BYTE_LENGTH;
        if (!lowPrice.parse(data, cursor)) {
            return false;
        }
        cursor += LowPriceField.BYTE_LENGTH;
        if (!vwap.parse(data, cursor)) {
            return false;
        }
        cursor += VwapField.BYTE_LENGTH;
        if (!volume.parse(data, cursor)) {
            return false;
        }
        cursor += VolumeField.BYTE_LENGTH;
        if (!turnover.parse(data, cursor)) {
            return false;
        }
        cursor += TurnoverField.BYTE_LENGTH;
        if (!numberOfTrades.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfTradesField.BYTE_LENGTH;
        cursor += 8; // padding
        if (!subBook.parse(data, cursor)) {
            return false;
        }
        cursor += SubBookField.BYTE_LENGTH;
        if (!notionalExposure.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalExposureField.BYTE_LENGTH;
        if (!notionalDeltaExposure.parse(data, cursor)) {
            return false;
        }
        cursor += NotionalDeltaExposureField.BYTE_LENGTH;
        if (!openInterest.parse(data, cursor)) {
            return false;
        }
        cursor += OpenInterestField.BYTE_LENGTH;
        if (!theoreticalPrice.parse(data, cursor)) {
            return false;
        }
        cursor += TheoreticalPriceField.BYTE_LENGTH;
        if (!delta.parse(data, cursor)) {
            return false;
        }
        cursor += DeltaField.BYTE_LENGTH;
        if (!gamma.parse(data, cursor)) {
            return false;
        }
        cursor += GammaField.BYTE_LENGTH;
        if (!vega.parse(data, cursor)) {
            return false;
        }
        cursor += VegaField.BYTE_LENGTH;
        if (!theta.parse(data, cursor)) {
            return false;
        }
        cursor += ThetaField.BYTE_LENGTH;
        if (!rho.parse(data, cursor)) {
            return false;
        }
        cursor += RhoField.BYTE_LENGTH;
        return volatility.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = nanosecond.encode(data, cursor);
        cursor = instrumentId.encode(data, cursor);
        cursor = highPrice.encode(data, cursor);
        cursor = lowPrice.encode(data, cursor);
        cursor = vwap.encode(data, cursor);
        cursor = volume.encode(data, cursor);
        cursor = turnover.encode(data, cursor);
        cursor = numberOfTrades.encode(data, cursor);
        if (buffer != null && buffer.length >= 56) {
            System.arraycopy(buffer, 48, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = subBook.encode(data, cursor);
        cursor = notionalExposure.encode(data, cursor);
        cursor = notionalDeltaExposure.encode(data, cursor);
        cursor = openInterest.encode(data, cursor);
        cursor = theoreticalPrice.encode(data, cursor);
        cursor = delta.encode(data, cursor);
        cursor = gamma.encode(data, cursor);
        cursor = vega.encode(data, cursor);
        cursor = theta.encode(data, cursor);
        cursor = rho.encode(data, cursor);
        cursor = volatility.encode(data, cursor);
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
            case "Nanosecond" -> Optional.of(nanosecond);
            case "InstrumentId" -> Optional.of(instrumentId);
            case "HighPrice" -> Optional.of(highPrice);
            case "LowPrice" -> Optional.of(lowPrice);
            case "Vwap" -> Optional.of(vwap);
            case "Volume" -> Optional.of(volume);
            case "Turnover" -> Optional.of(turnover);
            case "NumberOfTrades" -> Optional.of(numberOfTrades);
            case "SubBook" -> Optional.of(subBook);
            case "NotionalExposure" -> Optional.of(notionalExposure);
            case "NotionalDeltaExposure" -> Optional.of(notionalDeltaExposure);
            case "OpenInterest" -> Optional.of(openInterest);
            case "TheoreticalPrice" -> Optional.of(theoreticalPrice);
            case "Delta" -> Optional.of(delta);
            case "Gamma" -> Optional.of(gamma);
            case "Vega" -> Optional.of(vega);
            case "Theta" -> Optional.of(theta);
            case "Rho" -> Optional.of(rho);
            case "Volatility" -> Optional.of(volatility);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ExtendedStatisticsMessage message)) {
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
        if (!(other instanceof ExtendedStatisticsMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
