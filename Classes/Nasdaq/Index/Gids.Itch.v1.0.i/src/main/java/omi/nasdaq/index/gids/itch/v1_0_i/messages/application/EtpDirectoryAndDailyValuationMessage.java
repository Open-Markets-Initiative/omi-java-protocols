package omi.nasdaq.index.gids.itch.v1_0_i.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.CouponField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.CurrencyField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.EcsField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.EcuField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.EffectiveDateField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.EstimatedCashPerCuSymbolField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.EstimatedCashPerShareSymbolField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.EtpIpvSymbolField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.EtpNameLengthField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.EtpTradingSymbolField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.FinancialProductTypeField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.FrequencyField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.IndustryMicField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.MaturityDateField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NanosecondsField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NavField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.NavSymbolField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.ScheduleField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.StateField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.TotalCashPerCuField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.TotalCashPerCuSymbolField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.TsoOutstandingField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.TsoSymbolField;
import omi.nasdaq.index.gids.itch.v1_0_i.fields.YieldField;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Field;
import omi.nasdaq.index.gids.itch.v1_0_i.types.Message;
import omi.nasdaq.index.gids.itch.v1_0_i.types.PrintOptions;
import omi.nasdaq.index.gids.itch.v1_0_i.types.SizedField;

/**
 * Represents the EtpDirectoryAndDailyValuationMessage message from the Gids protocol.
 *
 * <p>Provides the symbols and values of the prior day's closing ETP valuations, disseminated as part of the pre-opening processes.</p>
 */
public final class EtpDirectoryAndDailyValuationMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'D';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 212;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Etp Directory And Daily Valuation Message";

    /**
     * Reflects nanosecond portion of timestamp.
     */
    private final NanosecondsField nanoseconds = new NanosecondsField();

    /**
     * The financial product code associated with the instrument ID. Refer to Appendix A for allowable values.
     */
    private final FinancialProductTypeField financialProductType = new FinancialProductTypeField();

    /**
     * The ISO 10383 Market Identification Code (MIC) of the component security's primary listing market.
     */
    private final IndustryMicField industryMic = new IndustryMicField();

    /**
     * Denotes the ETP instrument trading symbol as assigned by the listing market.
     */
    private final EtpTradingSymbolField etpTradingSymbol = new EtpTradingSymbolField();

    /**
     * Symbol identifying the Intraday Portfolio Value (IPV) to be disseminated in the ETP IPV Value message.
     */
    private final EtpIpvSymbolField etpIpvSymbol = new EtpIpvSymbolField();

    /**
     * Populated only for session-related event messages, otherwise space filled. Refer to Appendix A.
     */
    private final ScheduleField schedule = new ScheduleField();

    /**
     * Denotes the Index frequency code associated with the Instrument ID.
     */
    private final FrequencyField frequency = new FrequencyField();

    /**
     * Denotes the current Index state associated with the Instrument ID.
     */
    private final StateField state = new StateField();

    /**
     * Symbol identifying the Net Asset Value per Creation Unit
     */
    private final NavSymbolField navSymbol = new NavSymbolField();

    /**
     * Net Asset Value per Creation Unit
     */
    private final NavField nav = new NavField();

    /**
     * Symbol identifying the Estimated Cash Per Creation Unit
     */
    private final EstimatedCashPerCuSymbolField estimatedCashPerCuSymbol = new EstimatedCashPerCuSymbolField();

    /**
     * Estimated Cash Per Creation Unit.
     */
    private final EcuField ecu = new EcuField();

    /**
     * Symbol identifying the Total Cash Amount Per Creation Unit
     */
    private final TotalCashPerCuSymbolField totalCashPerCuSymbol = new TotalCashPerCuSymbolField();

    /**
     * The Estimated T-1 Cash Amount Per Creation Unit.
     */
    private final TotalCashPerCuField totalCashPerCu = new TotalCashPerCuField();

    /**
     * Symbol identifying the Estimated Cash Per Share - Net Accrued Dividend.
     */
    private final EstimatedCashPerShareSymbolField estimatedCashPerShareSymbol = new EstimatedCashPerShareSymbolField();

    /**
     * Estimated Cash Per Share.
     */
    private final EcsField ecs = new EcsField();

    /**
     * Symbol identifying the Total Shares Outstanding
     */
    private final TsoSymbolField tsoSymbol = new TsoSymbolField();

    /**
     * Total Shares Outstanding
     */
    private final TsoOutstandingField tsoOutstanding = new TsoOutstandingField();

    /**
     * Effective Date to which the information should be applied
     */
    private final EffectiveDateField effectiveDate = new EffectiveDateField();

    /**
     * Denotes the yield for the instrument value calculated as the weighted average.
     */
    private final YieldField yield = new YieldField();

    /**
     * Denotes the index coupon value calculated as the weighted average.
     */
    private final CouponField coupon = new CouponField();

    /**
     * For ETN products this will represent when the ETN reaches maturity. Populated for ETN products only.
     */
    private final MaturityDateField maturityDate = new MaturityDateField();

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * Length of the following Name
     */
    private final EtpNameLengthField etpNameLength = new EtpNameLengthField();

    /**
     * ETP Instrument Name
     */
    private final SizedField etpName = new SizedField("EtpName", true);

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(nanoseconds, financialProductType, industryMic, etpTradingSymbol, etpIpvSymbol, schedule, frequency, state, navSymbol, nav, estimatedCashPerCuSymbol, ecu, totalCashPerCuSymbol, totalCashPerCu, estimatedCashPerShareSymbol, ecs, tsoSymbol, tsoOutstanding, effectiveDate, yield, coupon, maturityDate, currency, etpNameLength, etpName);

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
     * The ISO 10383 Market Identification Code (MIC) of the component security's primary listing market.
     *
     * @return the IndustryMic field
     */
    public IndustryMicField industryMic() {
        return industryMic;
    }

    /**
     * Denotes the ETP instrument trading symbol as assigned by the listing market.
     *
     * @return the EtpTradingSymbol field
     */
    public EtpTradingSymbolField etpTradingSymbol() {
        return etpTradingSymbol;
    }

    /**
     * Symbol identifying the Intraday Portfolio Value (IPV) to be disseminated in the ETP IPV Value message.
     *
     * @return the EtpIpvSymbol field
     */
    public EtpIpvSymbolField etpIpvSymbol() {
        return etpIpvSymbol;
    }

    /**
     * Populated only for session-related event messages, otherwise space filled. Refer to Appendix A.
     *
     * @return the Schedule field
     */
    public ScheduleField schedule() {
        return schedule;
    }

    /**
     * Denotes the Index frequency code associated with the Instrument ID.
     *
     * @return the Frequency field
     */
    public FrequencyField frequency() {
        return frequency;
    }

    /**
     * Denotes the current Index state associated with the Instrument ID.
     *
     * @return the State field
     */
    public StateField state() {
        return state;
    }

    /**
     * Symbol identifying the Net Asset Value per Creation Unit
     *
     * @return the NavSymbol field
     */
    public NavSymbolField navSymbol() {
        return navSymbol;
    }

    /**
     * Net Asset Value per Creation Unit
     *
     * @return the Nav field
     */
    public NavField nav() {
        return nav;
    }

    /**
     * Symbol identifying the Estimated Cash Per Creation Unit
     *
     * @return the EstimatedCashPerCuSymbol field
     */
    public EstimatedCashPerCuSymbolField estimatedCashPerCuSymbol() {
        return estimatedCashPerCuSymbol;
    }

    /**
     * Estimated Cash Per Creation Unit.
     *
     * @return the Ecu field
     */
    public EcuField ecu() {
        return ecu;
    }

    /**
     * Symbol identifying the Total Cash Amount Per Creation Unit
     *
     * @return the TotalCashPerCuSymbol field
     */
    public TotalCashPerCuSymbolField totalCashPerCuSymbol() {
        return totalCashPerCuSymbol;
    }

    /**
     * The Estimated T-1 Cash Amount Per Creation Unit.
     *
     * @return the TotalCashPerCu field
     */
    public TotalCashPerCuField totalCashPerCu() {
        return totalCashPerCu;
    }

    /**
     * Symbol identifying the Estimated Cash Per Share - Net Accrued Dividend.
     *
     * @return the EstimatedCashPerShareSymbol field
     */
    public EstimatedCashPerShareSymbolField estimatedCashPerShareSymbol() {
        return estimatedCashPerShareSymbol;
    }

    /**
     * Estimated Cash Per Share.
     *
     * @return the Ecs field
     */
    public EcsField ecs() {
        return ecs;
    }

    /**
     * Symbol identifying the Total Shares Outstanding
     *
     * @return the TsoSymbol field
     */
    public TsoSymbolField tsoSymbol() {
        return tsoSymbol;
    }

    /**
     * Total Shares Outstanding
     *
     * @return the TsoOutstanding field
     */
    public TsoOutstandingField tsoOutstanding() {
        return tsoOutstanding;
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
     * Denotes the index coupon value calculated as the weighted average.
     *
     * @return the Coupon field
     */
    public CouponField coupon() {
        return coupon;
    }

    /**
     * For ETN products this will represent when the ETN reaches maturity. Populated for ETN products only.
     *
     * @return the MaturityDate field
     */
    public MaturityDateField maturityDate() {
        return maturityDate;
    }

    /**
     * The ISO 4217 Currency Code for the Instrument ID.
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
    }

    /**
     * Length of the following Name
     *
     * @return the EtpNameLength field
     */
    public EtpNameLengthField etpNameLength() {
        return etpNameLength;
    }

    /**
     * ETP Instrument Name
     *
     * @return the EtpName field
     */
    public SizedField etpName() {
        return etpName;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + etpName.byteLength();
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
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

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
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
        if (!industryMic.parse(data, cursor)) {
            return false;
        }
        cursor += IndustryMicField.BYTE_LENGTH;
        if (!etpTradingSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += EtpTradingSymbolField.BYTE_LENGTH;
        if (!etpIpvSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += EtpIpvSymbolField.BYTE_LENGTH;
        if (!schedule.parse(data, cursor)) {
            return false;
        }
        cursor += ScheduleField.BYTE_LENGTH;
        if (!frequency.parse(data, cursor)) {
            return false;
        }
        cursor += FrequencyField.BYTE_LENGTH;
        if (!state.parse(data, cursor)) {
            return false;
        }
        cursor += StateField.BYTE_LENGTH;
        if (!navSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += NavSymbolField.BYTE_LENGTH;
        if (!nav.parse(data, cursor)) {
            return false;
        }
        cursor += NavField.BYTE_LENGTH;
        if (!estimatedCashPerCuSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += EstimatedCashPerCuSymbolField.BYTE_LENGTH;
        if (!ecu.parse(data, cursor)) {
            return false;
        }
        cursor += EcuField.BYTE_LENGTH;
        if (!totalCashPerCuSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += TotalCashPerCuSymbolField.BYTE_LENGTH;
        if (!totalCashPerCu.parse(data, cursor)) {
            return false;
        }
        cursor += TotalCashPerCuField.BYTE_LENGTH;
        if (!estimatedCashPerShareSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += EstimatedCashPerShareSymbolField.BYTE_LENGTH;
        if (!ecs.parse(data, cursor)) {
            return false;
        }
        cursor += EcsField.BYTE_LENGTH;
        if (!tsoSymbol.parse(data, cursor)) {
            return false;
        }
        cursor += TsoSymbolField.BYTE_LENGTH;
        if (!tsoOutstanding.parse(data, cursor)) {
            return false;
        }
        cursor += TsoOutstandingField.BYTE_LENGTH;
        if (!effectiveDate.parse(data, cursor)) {
            return false;
        }
        cursor += EffectiveDateField.BYTE_LENGTH;
        if (!yield.parse(data, cursor)) {
            return false;
        }
        cursor += YieldField.BYTE_LENGTH;
        if (!coupon.parse(data, cursor)) {
            return false;
        }
        cursor += CouponField.BYTE_LENGTH;
        if (!maturityDate.parse(data, cursor)) {
            return false;
        }
        cursor += MaturityDateField.BYTE_LENGTH;
        if (!currency.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyField.BYTE_LENGTH;
        if (!etpNameLength.parse(data, cursor)) {
            return false;
        }
        cursor += EtpNameLengthField.BYTE_LENGTH;
        if (!etpName.parse(data, cursor, etpNameLength.value(), end)) {
            return false;
        }
        cursor += etpName.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (etpName.byteLength() > 32767) {
            throw new IllegalStateException("etpName holds " + etpName.byteLength() + " bytes, more than its length field can state");
        }
        etpNameLength.value((short) (etpName.byteLength()));
        int cursor = offset;
        cursor = nanoseconds.encode(data, cursor);
        cursor = financialProductType.encode(data, cursor);
        cursor = industryMic.encode(data, cursor);
        cursor = etpTradingSymbol.encode(data, cursor);
        cursor = etpIpvSymbol.encode(data, cursor);
        cursor = schedule.encode(data, cursor);
        cursor = frequency.encode(data, cursor);
        cursor = state.encode(data, cursor);
        cursor = navSymbol.encode(data, cursor);
        cursor = nav.encode(data, cursor);
        cursor = estimatedCashPerCuSymbol.encode(data, cursor);
        cursor = ecu.encode(data, cursor);
        cursor = totalCashPerCuSymbol.encode(data, cursor);
        cursor = totalCashPerCu.encode(data, cursor);
        cursor = estimatedCashPerShareSymbol.encode(data, cursor);
        cursor = ecs.encode(data, cursor);
        cursor = tsoSymbol.encode(data, cursor);
        cursor = tsoOutstanding.encode(data, cursor);
        cursor = effectiveDate.encode(data, cursor);
        cursor = yield.encode(data, cursor);
        cursor = coupon.encode(data, cursor);
        cursor = maturityDate.encode(data, cursor);
        cursor = currency.encode(data, cursor);
        cursor = etpNameLength.encode(data, cursor);
        cursor = etpName.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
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
            if (field != etpNameLength && !field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (field != etpNameLength && !field.isValid()) {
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
            case "IndustryMic" -> Optional.of(industryMic);
            case "EtpTradingSymbol" -> Optional.of(etpTradingSymbol);
            case "EtpIpvSymbol" -> Optional.of(etpIpvSymbol);
            case "Schedule" -> Optional.of(schedule);
            case "Frequency" -> Optional.of(frequency);
            case "State" -> Optional.of(state);
            case "NavSymbol" -> Optional.of(navSymbol);
            case "Nav" -> Optional.of(nav);
            case "EstimatedCashPerCuSymbol" -> Optional.of(estimatedCashPerCuSymbol);
            case "Ecu" -> Optional.of(ecu);
            case "TotalCashPerCuSymbol" -> Optional.of(totalCashPerCuSymbol);
            case "TotalCashPerCu" -> Optional.of(totalCashPerCu);
            case "EstimatedCashPerShareSymbol" -> Optional.of(estimatedCashPerShareSymbol);
            case "Ecs" -> Optional.of(ecs);
            case "TsoSymbol" -> Optional.of(tsoSymbol);
            case "TsoOutstanding" -> Optional.of(tsoOutstanding);
            case "EffectiveDate" -> Optional.of(effectiveDate);
            case "Yield" -> Optional.of(yield);
            case "Coupon" -> Optional.of(coupon);
            case "MaturityDate" -> Optional.of(maturityDate);
            case "Currency" -> Optional.of(currency);
            case "EtpNameLength" -> Optional.of(etpNameLength);
            case "EtpName" -> Optional.of(etpName);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof EtpDirectoryAndDailyValuationMessage message)) {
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
        if (!(other instanceof EtpDirectoryAndDailyValuationMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
