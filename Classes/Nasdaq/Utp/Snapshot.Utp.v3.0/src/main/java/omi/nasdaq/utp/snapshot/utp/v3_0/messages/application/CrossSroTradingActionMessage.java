package omi.nasdaq.utp.snapshot.utp.v3_0.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.ActionTimeField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.MarketCenterOriginatorField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.ParticipantTokenField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.ReasonForTheTradingActionField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.SipTimestampField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.SubMarketCenterIdField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.SymbolField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.TimestampField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.TradingActionCodeField;
import omi.nasdaq.utp.snapshot.utp.v3_0.fields.TradingActionSequenceNumberField;
import omi.nasdaq.utp.snapshot.utp.v3_0.types.Field;
import omi.nasdaq.utp.snapshot.utp.v3_0.types.Message;
import omi.nasdaq.utp.snapshot.utp.v3_0.types.PrintOptions;

/**
 * Represents the CrossSroTradingActionMessage message from the Snapshot protocol.
 *
 * <p>Cross SRO Trading Action message. In Snap-Shot, sent only for NASDAQ-listed issues currently halted, in a Quote Resumption, or in a LULD pause. Absence implies the issue is eligible for normal quoting and trading.</p>
 */
public final class CrossSroTradingActionMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'H';

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 56;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Cross Sro Trading Action Message";

    /**
     * Market Center Originator ID
     */
    private final MarketCenterOriginatorField marketCenterOriginator = new MarketCenterOriginatorField();

    /**
     * Sub-Market Center ID
     */
    private final SubMarketCenterIdField subMarketCenterId = new SubMarketCenterIdField();

    /**
     * SIP Timestamp
     */
    private final SipTimestampField sipTimestamp = new SipTimestampField();

    /**
     * Participant Timestamp
     */
    private final TimestampField timestampField = new TimestampField();

    /**
     * Participant Token
     */
    private final ParticipantTokenField participantToken = new ParticipantTokenField();

    /**
     * Security Identifier
     */
    private final SymbolField symbol = new SymbolField();

    /**
     * Trading Action Code
     */
    private final TradingActionCodeField tradingActionCode = new TradingActionCodeField();

    /**
     * Trading Action Sequence Number (UTP SIP internal use only — data recipients should disregard)
     */
    private final TradingActionSequenceNumberField tradingActionSequenceNumber = new TradingActionSequenceNumberField();

    /**
     * Timestamp of when the action occurred
     */
    private final ActionTimeField actionTime = new ActionTimeField();

    /**
     * Reason for the Trading Action
     */
    private final ReasonForTheTradingActionField reasonForTheTradingAction = new ReasonForTheTradingActionField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(marketCenterOriginator, subMarketCenterId, sipTimestamp, timestampField, participantToken, symbol, tradingActionCode, tradingActionSequenceNumber, actionTime, reasonForTheTradingAction);

    private byte[] buffer;

    private boolean decoded;

    /**
     * Market Center Originator ID
     *
     * @return the MarketCenterOriginator field
     */
    public MarketCenterOriginatorField marketCenterOriginator() {
        return marketCenterOriginator;
    }

    /**
     * Sub-Market Center ID
     *
     * @return the SubMarketCenterId field
     */
    public SubMarketCenterIdField subMarketCenterId() {
        return subMarketCenterId;
    }

    /**
     * SIP Timestamp
     *
     * @return the SipTimestamp field
     */
    public SipTimestampField sipTimestamp() {
        return sipTimestamp;
    }

    /**
     * Participant Timestamp
     *
     * @return the Timestamp field
     */
    public TimestampField timestampField() {
        return timestampField;
    }

    /**
     * Participant Token
     *
     * @return the ParticipantToken field
     */
    public ParticipantTokenField participantToken() {
        return participantToken;
    }

    /**
     * Security Identifier
     *
     * @return the Symbol field
     */
    public SymbolField symbol() {
        return symbol;
    }

    /**
     * Trading Action Code
     *
     * @return the TradingActionCode field
     */
    public TradingActionCodeField tradingActionCode() {
        return tradingActionCode;
    }

    /**
     * Trading Action Sequence Number (UTP SIP internal use only — data recipients should disregard)
     *
     * @return the TradingActionSequenceNumber field
     */
    public TradingActionSequenceNumberField tradingActionSequenceNumber() {
        return tradingActionSequenceNumber;
    }

    /**
     * Timestamp of when the action occurred
     *
     * @return the ActionTime field
     */
    public ActionTimeField actionTime() {
        return actionTime;
    }

    /**
     * Reason for the Trading Action
     *
     * @return the ReasonForTheTradingAction field
     */
    public ReasonForTheTradingActionField reasonForTheTradingAction() {
        return reasonForTheTradingAction;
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
        if (!symbol.parse(data, cursor)) {
            return false;
        }
        cursor += SymbolField.BYTE_LENGTH;
        if (!tradingActionCode.parse(data, cursor)) {
            return false;
        }
        cursor += TradingActionCodeField.BYTE_LENGTH;
        if (!tradingActionSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += TradingActionSequenceNumberField.BYTE_LENGTH;
        if (!actionTime.parse(data, cursor)) {
            return false;
        }
        cursor += ActionTimeField.BYTE_LENGTH;
        return reasonForTheTradingAction.parse(data, cursor);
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
        cursor = symbol.encode(data, cursor);
        cursor = tradingActionCode.encode(data, cursor);
        cursor = tradingActionSequenceNumber.encode(data, cursor);
        cursor = actionTime.encode(data, cursor);
        cursor = reasonForTheTradingAction.encode(data, cursor);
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
            case "Symbol" -> Optional.of(symbol);
            case "TradingActionCode" -> Optional.of(tradingActionCode);
            case "TradingActionSequenceNumber" -> Optional.of(tradingActionSequenceNumber);
            case "ActionTime" -> Optional.of(actionTime);
            case "ReasonForTheTradingAction" -> Optional.of(reasonForTheTradingAction);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof CrossSroTradingActionMessage message)) {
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
        if (!(other instanceof CrossSroTradingActionMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
