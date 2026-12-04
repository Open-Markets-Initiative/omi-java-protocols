package omi.nasdaq.uqdf.output.utp.v3_0_c.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.CollarDownPriceField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.CollarExtensionIndicatorField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.CollarReferencePriceField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.CollarUpPriceField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.MarketCenterOriginatorField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.ParticipantTokenField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.SipTimestampField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.SubMarketCenterIdField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.SymbolLongField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.TimestampField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.fields.TradingActionSequenceNumberField;
import omi.nasdaq.uqdf.output.utp.v3_0_c.types.Field;
import omi.nasdaq.uqdf.output.utp.v3_0_c.types.Message;
import omi.nasdaq.uqdf.output.utp.v3_0_c.types.PrintOptions;

/**
 * Represents the AuctionCollarMessage message from the Output protocol.
 *
 * <p>Auction Collar Message published by primary markets using an automated reopening to communicate auction collars after a LULD Trading Pause</p>
 */
public final class AuctionCollarMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'E';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 66;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Auction Collar Message";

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
     * Trading Action Sequence Number (UTP SIP internal use only)
     */
    private final TradingActionSequenceNumberField tradingActionSequenceNumber = new TradingActionSequenceNumberField();

    /**
     * Reference price used to set collar
     */
    private final CollarReferencePriceField collarReferencePrice = new CollarReferencePriceField();

    /**
     * Collar Up Price
     */
    private final CollarUpPriceField collarUpPrice = new CollarUpPriceField();

    /**
     * Collar Down Price
     */
    private final CollarDownPriceField collarDownPrice = new CollarDownPriceField();

    /**
     * Collar Extension Indicator (0-255). Resets to 0 on each new pause event
     */
    private final CollarExtensionIndicatorField collarExtensionIndicator = new CollarExtensionIndicatorField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketCenterOriginator, subMarketCenterId, sipTimestamp, timestampField, participantToken, symbolLong, tradingActionSequenceNumber, collarReferencePrice, collarUpPrice, collarDownPrice, collarExtensionIndicator);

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
     * Trading Action Sequence Number (UTP SIP internal use only)
     *
     * @return the TradingActionSequenceNumber field
     */
    public TradingActionSequenceNumberField tradingActionSequenceNumber() {
        return tradingActionSequenceNumber;
    }

    /**
     * Reference price used to set collar
     *
     * @return the CollarReferencePrice field
     */
    public CollarReferencePriceField collarReferencePrice() {
        return collarReferencePrice;
    }

    /**
     * Collar Up Price
     *
     * @return the CollarUpPrice field
     */
    public CollarUpPriceField collarUpPrice() {
        return collarUpPrice;
    }

    /**
     * Collar Down Price
     *
     * @return the CollarDownPrice field
     */
    public CollarDownPriceField collarDownPrice() {
        return collarDownPrice;
    }

    /**
     * Collar Extension Indicator (0-255). Resets to 0 on each new pause event
     *
     * @return the CollarExtensionIndicator field
     */
    public CollarExtensionIndicatorField collarExtensionIndicator() {
        return collarExtensionIndicator;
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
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
        if (!tradingActionSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradingActionSequenceNumberField.BYTE_LENGTH;
        if (!collarReferencePrice.parse(data, cursor)) {
            return false;
        }
        cursor += CollarReferencePriceField.BYTE_LENGTH;
        if (!collarUpPrice.parse(data, cursor)) {
            return false;
        }
        cursor += CollarUpPriceField.BYTE_LENGTH;
        if (!collarDownPrice.parse(data, cursor)) {
            return false;
        }
        cursor += CollarDownPriceField.BYTE_LENGTH;
        return collarExtensionIndicator.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = marketCenterOriginator.encode(data, cursor);
        cursor = subMarketCenterId.encode(data, cursor);
        cursor = sipTimestamp.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = participantToken.encode(data, cursor);
        cursor = symbolLong.encode(data, cursor);
        cursor = tradingActionSequenceNumber.encode(data, cursor);
        cursor = collarReferencePrice.encode(data, cursor);
        cursor = collarUpPrice.encode(data, cursor);
        cursor = collarDownPrice.encode(data, cursor);
        cursor = collarExtensionIndicator.encode(data, cursor);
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
            case "MarketCenterOriginator" -> Optional.of(marketCenterOriginator);
            case "SubMarketCenterId" -> Optional.of(subMarketCenterId);
            case "SipTimestamp" -> Optional.of(sipTimestamp);
            case "Timestamp" -> Optional.of(timestampField);
            case "ParticipantToken" -> Optional.of(participantToken);
            case "SymbolLong" -> Optional.of(symbolLong);
            case "TradingActionSequenceNumber" -> Optional.of(tradingActionSequenceNumber);
            case "CollarReferencePrice" -> Optional.of(collarReferencePrice);
            case "CollarUpPrice" -> Optional.of(collarUpPrice);
            case "CollarDownPrice" -> Optional.of(collarDownPrice);
            case "CollarExtensionIndicator" -> Optional.of(collarExtensionIndicator);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof AuctionCollarMessage message)) {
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
        if (!(other instanceof AuctionCollarMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
