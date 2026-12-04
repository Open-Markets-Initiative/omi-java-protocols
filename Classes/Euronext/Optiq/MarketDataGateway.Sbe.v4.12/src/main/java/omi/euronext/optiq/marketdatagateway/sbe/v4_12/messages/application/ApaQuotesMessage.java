package omi.euronext.optiq.marketdatagateway.sbe.v4_12.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.ApaOriginField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.CurrencyField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.EventTimeField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.LeiCodeField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.MdSeqNumOptionalField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.MicField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.MifidInstrumentIdField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.MifidInstrumentIdTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.MifidPriceField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.MifidQuantityField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.QuoteUpdateTypeField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.fields.RebroadcastIndicatorField;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.types.Field;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.types.Message;
import omi.euronext.optiq.marketdatagateway.sbe.v4_12.types.PrintOptions;

/**
 * Represents the ApaQuotesMessage message from the MarketDataGateway protocol.
 *
 * <p>APAQuotesMessage</p>
 */
public final class ApaQuotesMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 105;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Apa Quotes Message";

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
     * mIC
     */
    private final MicField mic = new MicField();

    /**
     * currency
     */
    private final CurrencyField currency = new CurrencyField();

    /**
     * lEICode
     */
    private final LeiCodeField leiCode = new LeiCodeField();

    /**
     * eventTime
     */
    private final EventTimeField eventTime = new EventTimeField();

    /**
     * quoteUpdateType
     */
    private final QuoteUpdateTypeField quoteUpdateType = new QuoteUpdateTypeField();

    /**
     * mifidPrice
     */
    private final MifidPriceField mifidPrice = new MifidPriceField();

    /**
     * mifidQuantity
     */
    private final MifidQuantityField mifidQuantity = new MifidQuantityField();

    /**
     * aPAOrigin
     */
    private final ApaOriginField apaOrigin = new ApaOriginField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(mdSeqNumOptional, rebroadcastIndicator, mifidInstrumentIdType, mifidInstrumentId, mic, currency, leiCode, eventTime, quoteUpdateType, mifidPrice, mifidQuantity, apaOrigin);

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
     * mIC
     *
     * @return the Mic field
     */
    public MicField mic() {
        return mic;
    }

    /**
     * currency
     *
     * @return the Currency field
     */
    public CurrencyField currency() {
        return currency;
    }

    /**
     * lEICode
     *
     * @return the LeiCode field
     */
    public LeiCodeField leiCode() {
        return leiCode;
    }

    /**
     * eventTime
     *
     * @return the EventTime field
     */
    public EventTimeField eventTime() {
        return eventTime;
    }

    /**
     * quoteUpdateType
     *
     * @return the QuoteUpdateType field
     */
    public QuoteUpdateTypeField quoteUpdateType() {
        return quoteUpdateType;
    }

    /**
     * mifidPrice
     *
     * @return the MifidPrice field
     */
    public MifidPriceField mifidPrice() {
        return mifidPrice;
    }

    /**
     * mifidQuantity
     *
     * @return the MifidQuantity field
     */
    public MifidQuantityField mifidQuantity() {
        return mifidQuantity;
    }

    /**
     * aPAOrigin
     *
     * @return the ApaOrigin field
     */
    public ApaOriginField apaOrigin() {
        return apaOrigin;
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
        return Optional.ofNullable(eventTime.value());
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
        if (!mic.parse(data, cursor)) {
            return false;
        }
        cursor += MicField.BYTE_LENGTH;
        if (!currency.parse(data, cursor)) {
            return false;
        }
        cursor += CurrencyField.BYTE_LENGTH;
        if (!leiCode.parse(data, cursor)) {
            return false;
        }
        cursor += LeiCodeField.BYTE_LENGTH;
        if (!eventTime.parse(data, cursor)) {
            return false;
        }
        cursor += EventTimeField.BYTE_LENGTH;
        if (!quoteUpdateType.parse(data, cursor)) {
            return false;
        }
        cursor += QuoteUpdateTypeField.BYTE_LENGTH;
        if (!mifidPrice.parse(data, cursor)) {
            return false;
        }
        cursor += MifidPriceField.BYTE_LENGTH;
        if (!mifidQuantity.parse(data, cursor)) {
            return false;
        }
        cursor += MifidQuantityField.BYTE_LENGTH;
        return apaOrigin.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = mdSeqNumOptional.encode(data, cursor);
        cursor = rebroadcastIndicator.encode(data, cursor);
        cursor = mifidInstrumentIdType.encode(data, cursor);
        cursor = mifidInstrumentId.encode(data, cursor);
        cursor = mic.encode(data, cursor);
        cursor = currency.encode(data, cursor);
        cursor = leiCode.encode(data, cursor);
        cursor = eventTime.encode(data, cursor);
        cursor = quoteUpdateType.encode(data, cursor);
        cursor = mifidPrice.encode(data, cursor);
        cursor = mifidQuantity.encode(data, cursor);
        cursor = apaOrigin.encode(data, cursor);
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
            case "Mic" -> Optional.of(mic);
            case "Currency" -> Optional.of(currency);
            case "LeiCode" -> Optional.of(leiCode);
            case "EventTime" -> Optional.of(eventTime);
            case "QuoteUpdateType" -> Optional.of(quoteUpdateType);
            case "MifidPrice" -> Optional.of(mifidPrice);
            case "MifidQuantity" -> Optional.of(mifidQuantity);
            case "ApaOrigin" -> Optional.of(apaOrigin);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof ApaQuotesMessage message)) {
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
        if (!(other instanceof ApaQuotesMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
