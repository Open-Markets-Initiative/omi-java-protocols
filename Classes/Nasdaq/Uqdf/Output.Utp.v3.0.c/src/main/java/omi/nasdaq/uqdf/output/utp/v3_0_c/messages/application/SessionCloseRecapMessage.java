package omi.nasdaq.uqdf.output.utp.v3_0_c.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.MarketCenterOriginatorField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.NationalBestAskMarketCenterField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.NationalBestAskPriceLongField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.NationalBestAskSizeField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.NationalBestBidMarketCenterField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.NationalBestBidPriceLongField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.NationalBestBidSizeField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.NumberOfMarketCenterAttachmentsField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.ParticipantTokenField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.SipTimestampField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.SpecialConditionField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.SubMarketCenterIdField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.SymbolLongField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.TimestampField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.groups.MarketCenterCloseRecapEntry;
import omi.nasdaq.uqdf.output.utp.v3_0_c.groups.MarketCenterCloseRecapList;
import omi.nasdaq.uqdf.output.utp.v3_0_c.types.Field;
import omi.nasdaq.uqdf.output.utp.v3_0_c.types.Message;
import omi.nasdaq.uqdf.output.utp.v3_0_c.types.PrintOptions;

/**
 * Represents the SessionCloseRecapMessage message from the Output protocol.
 *
 * <p>Session Close Recap Message reflecting the National BBO quotation information at the close of the normal market session, with attachments for each UTP participant's most recent quote update</p>
 */
public final class SessionCloseRecapMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'R';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 74;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Session Close Recap Message";

    /**
     * UTP participant or system that originated the message
     */
    private final MarketCenterOriginatorField marketCenterOriginator = new MarketCenterOriginatorField();

    /**
     * Used for reporting trades originated by FINRA ADF or a FINRA TRF
     */
    private final SubMarketCenterIdField subMarketCenterId = new SubMarketCenterIdField();

    /**
     * Time the outbound message is produced by the SIP, nanoseconds since Epoch
     */
    private final SipTimestampField sipTimestamp = new SipTimestampField();

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Participant Token. Intended for UTP SIP internal use only
     */
    private final ParticipantTokenField participantToken = new ParticipantTokenField();

    /**
     * Security symbol
     */
    private final SymbolLongField symbolLong = new SymbolLongField();

    /**
     * National Best Bid Market Center
     */
    private final NationalBestBidMarketCenterField nationalBestBidMarketCenter = new NationalBestBidMarketCenterField();

    /**
     * National Best Bid Price
     */
    private final NationalBestBidPriceLongField nationalBestBidPriceLong = new NationalBestBidPriceLongField();

    /**
     * National Best Bid Size
     */
    private final NationalBestBidSizeField nationalBestBidSize = new NationalBestBidSizeField();

    /**
     * National Best Ask Market Center
     */
    private final NationalBestAskMarketCenterField nationalBestAskMarketCenter = new NationalBestAskMarketCenterField();

    /**
     * National Best Ask Price
     */
    private final NationalBestAskPriceLongField nationalBestAskPriceLong = new NationalBestAskPriceLongField();

    /**
     * National Best Ask Size
     */
    private final NationalBestAskSizeField nationalBestAskSize = new NationalBestAskSizeField();

    /**
     * Special Condition
     */
    private final SpecialConditionField specialCondition = new SpecialConditionField();

    /**
     * Number of Market Center Attachments
     */
    private final NumberOfMarketCenterAttachmentsField numberOfMarketCenterAttachments = new NumberOfMarketCenterAttachmentsField();

    /**
     * Market Center Close Recap attachment following the Session Close Recap Message. Reflects each UTP participant's most recent BBO quote at the market close. Repeats Number of Market Center Attachments times.
     */
    private final MarketCenterCloseRecapList marketCenterCloseRecap = new MarketCenterCloseRecapList();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketCenterOriginator, subMarketCenterId, sipTimestamp, timestampField, participantToken, symbolLong, nationalBestBidMarketCenter, nationalBestBidPriceLong, nationalBestBidSize, nationalBestAskMarketCenter, nationalBestAskPriceLong, nationalBestAskSize, specialCondition, numberOfMarketCenterAttachments);

    private byte[] buffer;

    private boolean decoded;

    /**
     * UTP participant or system that originated the message
     *
     * @return the MarketCenterOriginator field
     */
    public MarketCenterOriginatorField marketCenterOriginator() {
        return marketCenterOriginator;
    }

    /**
     * Used for reporting trades originated by FINRA ADF or a FINRA TRF
     *
     * @return the SubMarketCenterId field
     */
    public SubMarketCenterIdField subMarketCenterId() {
        return subMarketCenterId;
    }

    /**
     * Time the outbound message is produced by the SIP, nanoseconds since Epoch
     *
     * @return the SipTimestamp field
     */
    public SipTimestampField sipTimestamp() {
        return sipTimestamp;
    }

    /**
     * Participant-provided timestamp, nanoseconds since Epoch
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Participant Token. Intended for UTP SIP internal use only
     *
     * @return the ParticipantToken field
     */
    public ParticipantTokenField participantToken() {
        return participantToken;
    }

    /**
     * Security symbol
     *
     * @return the SymbolLong field
     */
    public SymbolLongField symbolLong() {
        return symbolLong;
    }

    /**
     * National Best Bid Market Center
     *
     * @return the NationalBestBidMarketCenter field
     */
    public NationalBestBidMarketCenterField nationalBestBidMarketCenter() {
        return nationalBestBidMarketCenter;
    }

    /**
     * National Best Bid Price
     *
     * @return the NationalBestBidPriceLong field
     */
    public NationalBestBidPriceLongField nationalBestBidPriceLong() {
        return nationalBestBidPriceLong;
    }

    /**
     * National Best Bid Size
     *
     * @return the NationalBestBidSize field
     */
    public NationalBestBidSizeField nationalBestBidSize() {
        return nationalBestBidSize;
    }

    /**
     * National Best Ask Market Center
     *
     * @return the NationalBestAskMarketCenter field
     */
    public NationalBestAskMarketCenterField nationalBestAskMarketCenter() {
        return nationalBestAskMarketCenter;
    }

    /**
     * National Best Ask Price
     *
     * @return the NationalBestAskPriceLong field
     */
    public NationalBestAskPriceLongField nationalBestAskPriceLong() {
        return nationalBestAskPriceLong;
    }

    /**
     * National Best Ask Size
     *
     * @return the NationalBestAskSize field
     */
    public NationalBestAskSizeField nationalBestAskSize() {
        return nationalBestAskSize;
    }

    /**
     * Special Condition
     *
     * @return the SpecialCondition field
     */
    public SpecialConditionField specialCondition() {
        return specialCondition;
    }

    /**
     * Number of Market Center Attachments
     *
     * @return the NumberOfMarketCenterAttachments field
     */
    public NumberOfMarketCenterAttachmentsField numberOfMarketCenterAttachments() {
        return numberOfMarketCenterAttachments;
    }

    /**
     * Market Center Close Recap attachment following the Session Close Recap Message. Reflects each UTP participant's most recent BBO quote at the market close. Repeats Number of Market Center Attachments times.
     *
     * <p>Encode writes this list's size to the NumberOfMarketCenterAttachments field.</p>
     *
     * @return the MarketCenterCloseRecap entries
     */
    public MarketCenterCloseRecapList marketCenterCloseRecap() {
        return marketCenterCloseRecap;
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + marketCenterCloseRecap.byteLength();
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
        return Optional.ofNullable(sipTimestamp.value());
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
        if (!marketCenterOriginator.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCenterOriginatorField.BYTE_LENGTH;
        if (!subMarketCenterId.parse(data, cursor)) {
            return false;
        }
        cursor += SubMarketCenterIdField.BYTE_LENGTH;
        if (!sipTimestamp.parse(data, cursor)) {
            return false;
        }
        cursor += SipTimestampField.BYTE_LENGTH;
        if (!timestampField.parse(data, cursor)) {
            return false;
        }
        cursor += TimestampField.BYTE_LENGTH;
        if (!participantToken.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantTokenField.BYTE_LENGTH;
        if (!symbolLong.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolLongField.BYTE_LENGTH;
        if (!nationalBestBidMarketCenter.parse(data, cursor)) {
            return false;
        }
        cursor += NationalBestBidMarketCenterField.BYTE_LENGTH;
        if (!nationalBestBidPriceLong.parse(data, cursor)) {
            return false;
        }
        cursor += NationalBestBidPriceLongField.BYTE_LENGTH;
        if (!nationalBestBidSize.parse(data, cursor)) {
            return false;
        }
        cursor += NationalBestBidSizeField.BYTE_LENGTH;
        if (!nationalBestAskMarketCenter.parse(data, cursor)) {
            return false;
        }
        cursor += NationalBestAskMarketCenterField.BYTE_LENGTH;
        if (!nationalBestAskPriceLong.parse(data, cursor)) {
            return false;
        }
        cursor += NationalBestAskPriceLongField.BYTE_LENGTH;
        if (!nationalBestAskSize.parse(data, cursor)) {
            return false;
        }
        cursor += NationalBestAskSizeField.BYTE_LENGTH;
        if (!specialCondition.parse(data, cursor)) {
            return false;
        }
        cursor += SpecialConditionField.BYTE_LENGTH;
        if (!numberOfMarketCenterAttachments.parse(data, cursor)) {
            return false;
        }
        cursor += NumberOfMarketCenterAttachmentsField.BYTE_LENGTH;
        if (!marketCenterCloseRecap.parse(data, cursor, end, numberOfMarketCenterAttachments.value())) {
            return false;
        }
        cursor += marketCenterCloseRecap.byteLength();

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (marketCenterCloseRecap.size() > 65535) {
            throw new IllegalStateException("marketCenterCloseRecap holds " + marketCenterCloseRecap.size() + " entries, more than its count field can state");
        }
        numberOfMarketCenterAttachments.value(marketCenterCloseRecap.size());
        int cursor = offset;
        cursor = marketCenterOriginator.encode(data, cursor);
        cursor = subMarketCenterId.encode(data, cursor);
        cursor = sipTimestamp.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = participantToken.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = nationalBestBidMarketCenter.encode(data, cursor);
        cursor = nationalBestBidPriceLong.encode(data, cursor);
        cursor = nationalBestBidSize.encode(data, cursor);
        cursor = nationalBestAskMarketCenter.encode(data, cursor);
        cursor = nationalBestAskPriceLong.encode(data, cursor);
        cursor = nationalBestAskSize.encode(data, cursor);
        cursor = specialCondition.encode(data, cursor);
        cursor = numberOfMarketCenterAttachments.encode(data, cursor);
        cursor = marketCenterCloseRecap.encode(data, cursor);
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
        marketCenterCloseRecap.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfMarketCenterAttachments && !field.isRecognized()) {
                return false;
            }
        }
        return marketCenterCloseRecap.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != numberOfMarketCenterAttachments && !field.isValid()) {
                return false;
            }
        }
        if (!marketCenterCloseRecap.isValid()) {
            return false;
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
        if (!marketCenterOriginator.isDecoded()) {
            return Optional.of(marketCenterOriginator);
        }
        if (!subMarketCenterId.isDecoded()) {
            return Optional.of(subMarketCenterId);
        }
        if (!sipTimestamp.isDecoded()) {
            return Optional.of(sipTimestamp);
        }
        if (!timestampField.isDecoded()) {
            return Optional.of(timestampField);
        }
        if (!participantToken.isDecoded()) {
            return Optional.of(participantToken);
        }
        if (!symbolLong.isDecoded()) {
            return Optional.of(symbolLong);
        }
        if (!nationalBestBidMarketCenter.isDecoded()) {
            return Optional.of(nationalBestBidMarketCenter);
        }
        if (!nationalBestBidPriceLong.isDecoded()) {
            return Optional.of(nationalBestBidPriceLong);
        }
        if (!nationalBestBidSize.isDecoded()) {
            return Optional.of(nationalBestBidSize);
        }
        if (!nationalBestAskMarketCenter.isDecoded()) {
            return Optional.of(nationalBestAskMarketCenter);
        }
        if (!nationalBestAskPriceLong.isDecoded()) {
            return Optional.of(nationalBestAskPriceLong);
        }
        if (!nationalBestAskSize.isDecoded()) {
            return Optional.of(nationalBestAskSize);
        }
        if (!specialCondition.isDecoded()) {
            return Optional.of(specialCondition);
        }
        if (!numberOfMarketCenterAttachments.isDecoded()) {
            return Optional.of(numberOfMarketCenterAttachments);
        }
        if (!marketCenterCloseRecap.isDecoded()) {
            return Optional.of(marketCenterCloseRecap.failedEntry().flatMap(MarketCenterCloseRecapEntry::failedAt).orElse(numberOfMarketCenterAttachments));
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
            case "MarketCenterOriginator" -> Optional.of(marketCenterOriginator);
            case "SubMarketCenterId" -> Optional.of(subMarketCenterId);
            case "SipTimestamp" -> Optional.of(sipTimestamp);
            case "Timestamp" -> Optional.of(timestampField);
            case "ParticipantToken" -> Optional.of(participantToken);
            case "SymbolLong" -> Optional.of(symbolLong);
            case "NationalBestBidMarketCenter" -> Optional.of(nationalBestBidMarketCenter);
            case "NationalBestBidPriceLong" -> Optional.of(nationalBestBidPriceLong);
            case "NationalBestBidSize" -> Optional.of(nationalBestBidSize);
            case "NationalBestAskMarketCenter" -> Optional.of(nationalBestAskMarketCenter);
            case "NationalBestAskPriceLong" -> Optional.of(nationalBestAskPriceLong);
            case "NationalBestAskSize" -> Optional.of(nationalBestAskSize);
            case "SpecialCondition" -> Optional.of(specialCondition);
            case "NumberOfMarketCenterAttachments" -> Optional.of(numberOfMarketCenterAttachments);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SessionCloseRecapMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(marketCenterCloseRecap.diffFields(message.marketCenterCloseRecap));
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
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
            builder.append(", ");
            marketCenterCloseRecap.toFormattedString(builder, options);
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
        marketCenterCloseRecap.toFormattedString(builder, nested);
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
        if (!(other instanceof SessionCloseRecapMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && marketCenterCloseRecap.equals(message.marketCenterCloseRecap);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, marketCenterCloseRecap);
    }
}
